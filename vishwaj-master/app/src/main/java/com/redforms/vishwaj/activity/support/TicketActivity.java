package com.redforms.vishwaj.activity.support;

import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.redforms.vishwaj.ServerCall;
import com.redforms.vishwaj.databinding.ActivityTicketBinding;
import com.redforms.vishwaj.utility.AppController;
import com.redforms.vishwaj.utility.StaticContent;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.schedulers.Schedulers;

/** Messages of one ticket, with a reply box. */
public class TicketActivity extends AppCompatActivity {
    public static final String ID = "ticketId";
    public static final String SUBJECT = "subject";

    private ActivityTicketBinding binding;
    private final ServerCall serverCall = new ServerCall();
    private final CompositeDisposable disposables = new CompositeDisposable();
    private final List<TicketModel.Row> messages = new ArrayList<>();
    private ArrayAdapter<TicketModel.Row> adapter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        binding = ActivityTicketBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());
        getSupportActionBar().hide();
        binding.textTitle.setText(getIntent().getStringExtra(SUBJECT));

        adapter = new ArrayAdapter<TicketModel.Row>(this, android.R.layout.simple_list_item_2, android.R.id.text1, messages) {
            @Override
            public View getView(int position, View convertView, ViewGroup parent) {
                View view = super.getView(position, convertView, parent);
                TicketModel.Row row = messages.get(position);
                ((TextView) view.findViewById(android.R.id.text1)).setText(row.message);
                ((TextView) view.findViewById(android.R.id.text2)).setText((row.fromAdmin ? "Vaidik Shop" : "You") + "  •  " + row.date);
                return view;
            }
        };
        binding.list.setAdapter(adapter);
        binding.imageBack.setOnClickListener(v -> finish());
        binding.buttonSend.setOnClickListener(v -> send());
        load();
    }

    private HashMap<String, String> map() {
        HashMap<String, String> map = new HashMap<>();
        map.put("username", AppController.sharedStogae().getStringData(StaticContent.UserDetail.USER_NAME));
        map.put("ticketId", String.valueOf(getIntent().getIntExtra(ID, 0)));
        return map;
    }

    private void load() {
        disposables.add(serverCall.ticketDetail(map())
                .subscribeOn(Schedulers.io())
                .observeOn(AndroidSchedulers.mainThread())
                .subscribe(result -> {
                    messages.clear();
                    if (result.rows != null) {
                        messages.addAll(result.rows);
                    } else {
                        Toast.makeText(this, result.message, Toast.LENGTH_LONG).show();
                    }
                    adapter.notifyDataSetChanged();
                    binding.list.setSelection(messages.size() - 1);
                }, error -> Toast.makeText(this, "Could not reach the server", Toast.LENGTH_LONG).show()));
    }

    private void send() {
        String text = binding.editMessage.getText().toString().trim();
        if (text.isEmpty()) {
            return;
        }
        binding.buttonSend.setEnabled(false);
        HashMap<String, String> map = map();
        map.put("message", text);
        disposables.add(serverCall.ticketReply(map)
                .subscribeOn(Schedulers.io())
                .observeOn(AndroidSchedulers.mainThread())
                .subscribe(result -> {
                    binding.buttonSend.setEnabled(true);
                    if ("200".equals(result.getResponseCode())) {
                        binding.editMessage.setText("");
                        load();
                    } else {
                        Toast.makeText(this, result.getMessage(), Toast.LENGTH_LONG).show();
                    }
                }, error -> {
                    binding.buttonSend.setEnabled(true);
                    Toast.makeText(this, "Could not reach the server", Toast.LENGTH_LONG).show();
                }));
    }

    @Override
    protected void onDestroy() {
        disposables.clear();
        super.onDestroy();
    }
}
