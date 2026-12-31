package com.redforms.vishwaj.activity.support;

import android.content.Intent;
import android.os.Bundle;
import android.text.InputFilter;
import android.text.InputType;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;

import com.google.android.material.dialog.MaterialAlertDialogBuilder;
import com.redforms.vishwaj.ServerCall;
import com.redforms.vishwaj.databinding.ActivitySupportBinding;
import com.redforms.vishwaj.utility.AppController;
import com.redforms.vishwaj.utility.StaticContent;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.schedulers.Schedulers;

/** The customer's support tickets, and a button to open a new one. */
public class SupportActivity extends AppCompatActivity {
    private ActivitySupportBinding binding;
    private final ServerCall serverCall = new ServerCall();
    private final CompositeDisposable disposables = new CompositeDisposable();
    private final List<TicketModel.Row> tickets = new ArrayList<>();
    private ArrayAdapter<TicketModel.Row> adapter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        binding = ActivitySupportBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());
        getSupportActionBar().hide();

        adapter = new ArrayAdapter<TicketModel.Row>(this, android.R.layout.simple_list_item_2, android.R.id.text1, tickets) {
            @Override
            public View getView(int position, View convertView, ViewGroup parent) {
                View view = super.getView(position, convertView, parent);
                TicketModel.Row ticket = tickets.get(position);
                ((TextView) view.findViewById(android.R.id.text1)).setText(ticket.subject);
                ((TextView) view.findViewById(android.R.id.text2)).setText(ticket.status + "  •  " + ticket.date);
                return view;
            }
        };
        binding.list.setAdapter(adapter);
        binding.list.setEmptyView(binding.textEmpty);
        binding.list.setOnItemClickListener((parent, view, position, id) ->
                startActivity(new Intent(this, TicketActivity.class)
                        .putExtra(TicketActivity.ID, tickets.get(position).ticketId)
                        .putExtra(TicketActivity.SUBJECT, tickets.get(position).subject)));
        binding.imageBack.setOnClickListener(v -> finish());
        binding.buttonNew.setOnClickListener(v -> newTicket());
    }

    @Override
    protected void onResume() {
        super.onResume();
        load();
    }

    private HashMap<String, String> map() {
        HashMap<String, String> map = new HashMap<>();
        map.put("username", AppController.sharedStogae().getStringData(StaticContent.UserDetail.USER_NAME));
        return map;
    }

    private void load() {
        disposables.add(serverCall.ticketList(map())
                .subscribeOn(Schedulers.io())
                .observeOn(AndroidSchedulers.mainThread())
                .subscribe(result -> {
                    tickets.clear();
                    if (result.rows != null) {
                        tickets.addAll(result.rows);
                    } else {
                        Toast.makeText(this, result.message, Toast.LENGTH_LONG).show();
                    }
                    adapter.notifyDataSetChanged();
                }, error -> Toast.makeText(this, "Could not reach the server", Toast.LENGTH_LONG).show()));
    }

    private void newTicket() {
        EditText subject = new EditText(this);
        subject.setHint("Subject");
        subject.setFilters(new InputFilter[]{new InputFilter.LengthFilter(150)});
        EditText message = new EditText(this);
        message.setHint("Your problem (write the order ID if it is about an order)");
        message.setInputType(InputType.TYPE_CLASS_TEXT | InputType.TYPE_TEXT_FLAG_MULTI_LINE | InputType.TYPE_TEXT_FLAG_CAP_SENTENCES);
        message.setFilters(new InputFilter[]{new InputFilter.LengthFilter(2000)});
        LinearLayout form = new LinearLayout(this);
        form.setOrientation(LinearLayout.VERTICAL);
        int pad = (int) (20 * getResources().getDisplayMetrics().density);
        form.setPadding(pad, 0, pad, 0);
        form.addView(subject);
        form.addView(message);

        AlertDialog dialog = new MaterialAlertDialogBuilder(this)
                .setTitle("New ticket")
                .setView(form)
                .setPositiveButton("Send", null)
                .setNegativeButton("Cancel", null)
                .show();
        // set after show() so that the dialog stays open, with the typed text, until the ticket is saved
        View send = dialog.getButton(AlertDialog.BUTTON_POSITIVE);
        send.setOnClickListener(v -> {
            String title = subject.getText().toString().trim();
            String text = message.getText().toString().trim();
            if (title.isEmpty() || text.isEmpty()) {
                Toast.makeText(this, "Please write the subject and the message", Toast.LENGTH_SHORT).show();
                return;
            }
            send.setEnabled(false);
            HashMap<String, String> map = map();
            map.put("subject", title);
            map.put("message", text);
            disposables.add(serverCall.ticketCreate(map)
                    .subscribeOn(Schedulers.io())
                    .observeOn(AndroidSchedulers.mainThread())
                    .subscribe(result -> {
                        Toast.makeText(this, result.getMessage(), Toast.LENGTH_LONG).show();
                        if ("200".equals(result.getResponseCode())) {
                            dialog.dismiss();
                            load();
                        } else {
                            send.setEnabled(true);
                        }
                    }, error -> {
                        send.setEnabled(true);
                        Toast.makeText(this, "Could not reach the server", Toast.LENGTH_LONG).show();
                    }));
        });
    }

    @Override
    protected void onDestroy() {
        disposables.clear();
        super.onDestroy();
    }
}
