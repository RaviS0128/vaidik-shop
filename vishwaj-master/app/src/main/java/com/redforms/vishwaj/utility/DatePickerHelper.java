package com.redforms.vishwaj.utility;

import android.app.DatePickerDialog;
import android.content.Context;
import android.util.Log;

import com.redforms.vishwaj.R;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.Locale;

public class DatePickerHelper {
    private Context mContext;
    private Calendar myCalendar;
    private StringDateInterafce stringDateInterafce;

    public DatePickerHelper(Context mContext, StringDateInterafce stringDateInterafce) {
        this.mContext = mContext;
        this.stringDateInterafce = stringDateInterafce;

    }

    public void getDateFromDatePicker(Locale local, String mTitle) {
        Locale.setDefault(local);
        myCalendar = Calendar.getInstance();

        DatePickerDialog.OnDateSetListener date = (view, year, monthOfYear, dayOfMonth) -> {
            // TODO Auto-generated method stub
            myCalendar.set(Calendar.YEAR, year);
            myCalendar.set(Calendar.MONTH, monthOfYear);
            myCalendar.set(Calendar.DAY_OF_MONTH, dayOfMonth);
            String date1 = String.valueOf(dayOfMonth), month = String.valueOf(monthOfYear);
            SimpleDateFormat sdf = new SimpleDateFormat("dd-MM-yyyy");
            myCalendar.set(year, monthOfYear, dayOfMonth);
            String dateString = sdf.format(myCalendar.getTime());
            stringDateInterafce.getDate(dateString, date1, month, String.valueOf(year));
        };

        DatePickerDialog datePickerDialog = new DatePickerDialog(mContext, R.style.DatePickerTheam, date, myCalendar
                .get(Calendar.YEAR), myCalendar.get(Calendar.MONTH),
                myCalendar.get(Calendar.DAY_OF_MONTH));
        int cal = 24 * 60 * 60 * 1000;
        datePickerDialog.getDatePicker().setMinDate(System.currentTimeMillis() + cal);
        //     datePickerDialog.getDatePicker().setMaxDate(System.currentTimeMillis() + mTenDays);
        datePickerDialog.setTitle(mTitle);
        datePickerDialog.show();
    }


    public interface StringDateInterafce {
        void getDate(String showDate, String mDay, String mMonth, String mYear);
    }

    public String getCurrentDate(String mFormate) {
        Date c = Calendar.getInstance().getTime();
        SimpleDateFormat df = new SimpleDateFormat(mFormate, Locale.UK);
        String formattedDate = df.format(c);
        return formattedDate;
    }

    public String formatDate(String dateString, String currentFormat, String requiredFormat) {
        String result = "";

        SimpleDateFormat formatterOld = new SimpleDateFormat(currentFormat, Locale.getDefault());
        SimpleDateFormat formatterNew = new SimpleDateFormat(requiredFormat, Locale.getDefault());
        Date date = null;
        try {
            date = formatterOld.parse(dateString);
        } catch (ParseException e) {
            e.printStackTrace();
        }
        if (date != null) {
            result = formatterNew.format(date);
        }
        return result;
    }

    public int getAlternateDays(String createdDateString, String expireDateString) {
        int mTotalDate = getCountOfDays(createdDateString, expireDateString);
        if (mTotalDate == 0) {
            mTotalDate = 1;
        }
        int ans = 0;
        for (int i = 0; i < mTotalDate; i++) {
            if (i % 2 != 0) {
                ans++;
            }
        }
        return ans + 1;
    }

    public int getCountOfDays(String createdDateString, String expireDateString) {
        SimpleDateFormat dateFormat = new SimpleDateFormat("dd-MMM-yyyy", Locale.getDefault());

        Date createdConvertedDate = null, expireCovertedDate = null, todayWithZeroTime = null;
        try {
            createdConvertedDate = dateFormat.parse(createdDateString);
            expireCovertedDate = dateFormat.parse(expireDateString);

            Date today = new Date();

            todayWithZeroTime = dateFormat.parse(dateFormat.format(today));
        } catch (ParseException e) {
            e.printStackTrace();
        }

        int cYear = 0, cMonth = 0, cDay = 0;

        if (createdConvertedDate.after(todayWithZeroTime)) {
            Calendar cCal = Calendar.getInstance();
            cCal.setTime(createdConvertedDate);
            cYear = cCal.get(Calendar.YEAR);
            cMonth = cCal.get(Calendar.MONTH);
            cDay = cCal.get(Calendar.DAY_OF_MONTH);

        } else {
            Calendar cCal = Calendar.getInstance();
            cCal.setTime(todayWithZeroTime);
            cYear = cCal.get(Calendar.YEAR);
            cMonth = cCal.get(Calendar.MONTH);
            cDay = cCal.get(Calendar.DAY_OF_MONTH);
        }


    /*Calendar todayCal = Calendar.getInstance();
    int todayYear = todayCal.get(Calendar.YEAR);
    int today = todayCal.get(Calendar.MONTH);
    int todayDay = todayCal.get(Calendar.DAY_OF_MONTH);
    */

        Calendar eCal = Calendar.getInstance();
        eCal.setTime(expireCovertedDate);

        int eYear = eCal.get(Calendar.YEAR);
        int eMonth = eCal.get(Calendar.MONTH);
        int eDay = eCal.get(Calendar.DAY_OF_MONTH);

        Calendar date1 = Calendar.getInstance();
        Calendar date2 = Calendar.getInstance();

        date1.clear();
        date1.set(cYear, cMonth, cDay);
        date2.clear();
        date2.set(eYear, eMonth, eDay);

        long diff = date2.getTimeInMillis() - date1.getTimeInMillis();

        float dayCount = (float) diff / (24 * 60 * 60 * 1000);

        return (int) dayCount + 1;
    }

    public static int getDaysCount
            (String createdDateString, String expireDateString, int mDay) {
        SimpleDateFormat dateFormat = new SimpleDateFormat("dd-MMM-yyyy", Locale.getDefault());

        Date startDate = null, endDate = null, todayWithZeroTime = null;
        try {
            startDate = dateFormat.parse(createdDateString);
            Calendar cS = Calendar.getInstance();
            cS.setTime(startDate);
            cS.add(Calendar.DATE, -1);
            startDate = cS.getTime();


            endDate = dateFormat.parse(expireDateString);

            Date today = new Date();

            todayWithZeroTime = dateFormat.parse(dateFormat.format(today));
        } catch (ParseException e) {
            e.printStackTrace();
        }
        Calendar startCal = Calendar.getInstance();
        startCal.setTime(startDate);

        Calendar endCal = Calendar.getInstance();
        endCal.setTime(endDate);

        int workDays = 0;

        //Return 0 if start and end are the same
        if (startCal.getTimeInMillis() == endCal.getTimeInMillis()) {
            return 0;
        }

        if (startCal.getTimeInMillis() > endCal.getTimeInMillis()) {
            startCal.setTime(endDate);
            endCal.setTime(startDate);
        }

        do {
            //excluding start date
            startCal.add(Calendar.DAY_OF_MONTH, 1);
            int data = startCal.get(Calendar.DAY_OF_WEEK);
            Log.i("days", String.valueOf(data));
            if (data == mDay) {
                workDays++;
            }
        } while (startCal.getTimeInMillis() < endCal.getTimeInMillis()); //excluding end date

        return workDays;
    }


    public static long getMillisecond(String dateString) {
        Date testDate = null;
        if (dateString != null) {
            SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ss");

            try {
                testDate = sdf.parse(dateString);
            } catch (ParseException e) {
                // TODO Auto-generated catch block
                e.printStackTrace();
            }


        }
        return testDate.getTime();
    }
}
