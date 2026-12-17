package com.redforms.vishwaj.utility;

import android.content.Context;
import android.content.Intent;
import android.widget.EditText;
import android.widget.Toast;

import com.redforms.vishwaj.BuildConfig;
import com.redforms.vishwaj.R;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class Validator {
    public static boolean nameValidator(EditText mEditName) {
        if (mEditName.getText().toString().isEmpty()) {
            mEditName.setError("Enter name");
            return false;
        } else {
            mEditName.setError(null);
        }
        return true;
    }


    public static boolean emailValidator(EditText mEditEmail) {
        if (!android.util.Patterns.EMAIL_ADDRESS.matcher(mEditEmail.getText().toString()).matches()) {
            mEditEmail.setError("Enter valid email id");
            return false;
        } else {
            mEditEmail.setError(null);
        }
        return true;
    }


    public static boolean phoneValidator(EditText mEditPhone) {
        if (!isValidPhone(mEditPhone.getText().toString())) {
            Toast.makeText(mEditPhone.getContext(), "Enter valid phone number", Toast.LENGTH_SHORT).show();
            return false;
        }
        return true;

    }


    public static boolean passwordValidator(EditText mEditPassword) {

        if (mEditPassword.getText().toString().length() < 3) {
            Toast.makeText(mEditPassword.getContext(), "Enter password greater than 3 character", Toast.LENGTH_SHORT).show();
            return false;
        }
        return true;
    }

    public static boolean conformPassword(EditText mEditPassword, EditText mConformPassword) {
        if (!mConformPassword.getText().toString().equals(mEditPassword.getText().toString())) {
            mConformPassword.setError("Password did't match");
            return false;
        } else {
            mConformPassword.setError(null);
        }
        return true;
    }

    public static boolean isValidPhone(String phone) {
        Pattern pattern = Pattern.compile(StaticContent.PHONE_PATTERN);
        Matcher matcher = pattern.matcher(phone);
        return matcher.matches();
    }

    public static String convertDate(String d_date) {
        if (d_date.equalsIgnoreCase("")) {
            return "";
        }

        long timeInMilliseconds = 0;
        SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
        try {

            Date mDate = sdf.parse(d_date);
            timeInMilliseconds = mDate.getTime();
            System.out.println("Date in milli :: " + timeInMilliseconds);
        } catch (ParseException e) {
            e.printStackTrace();
        }


        String result = "now";
        SimpleDateFormat formatter = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");

        String todayDate = formatter.format(new Date());
        Calendar calendar = Calendar.getInstance();

        long dayagolong = timeInMilliseconds;
        calendar.setTimeInMillis(dayagolong);
        String agoformater = formatter.format(calendar.getTime());

        Date CurrentDate = null;
        Date CreateDate = null;

        try {
            CurrentDate = formatter.parse(todayDate);
            CreateDate = formatter.parse(agoformater);

            long different = Math.abs(CurrentDate.getTime() - CreateDate.getTime());

            long secondsInMilli = 1000;
            long minutesInMilli = secondsInMilli * 60;
            long hoursInMilli = minutesInMilli * 60;
            long daysInMilli = hoursInMilli * 24;

            long elapsedDays = different / daysInMilli;
            different = different % daysInMilli;

            long elapsedHours = different / hoursInMilli;
            different = different % hoursInMilli;

            long elapsedMinutes = different / minutesInMilli;
            different = different % minutesInMilli;

            long elapsedSeconds = different / secondsInMilli;

            different = different % secondsInMilli;
            if (elapsedDays == 0) {
                if (elapsedHours == 0) {
                    if (elapsedMinutes == 0) {
                        if (elapsedSeconds < 0) {
                            return "0" + " s";
                        } else {
                            if (elapsedDays > 0 && elapsedSeconds < 59) {
                                return "now";
                            }
                        }
                    } else {
                        return String.valueOf(elapsedMinutes) + "mins ago";
                    }
                } else {
                    return String.valueOf(elapsedHours) + "hr ago";
                }

            } else {
                if (elapsedDays <= 29) {
                    return String.valueOf(elapsedDays).concat(elapsedDays > 1 ? "days ago" : "day ago");

                } else if (elapsedDays > 29 && elapsedDays <= 58) {
                    return "1month ago";
                }
                if (elapsedDays > 58 && elapsedDays <= 87) {
                    return "2months ago";
                }
                if (elapsedDays > 87 && elapsedDays <= 116) {
                    return "3months ago";
                }
                if (elapsedDays > 116 && elapsedDays <= 145) {
                    return "4months ago";
                }
                if (elapsedDays > 145 && elapsedDays <= 174) {
                    return "5months ago";
                }
                if (elapsedDays > 174 && elapsedDays <= 203) {
                    return "6months ago";
                }
                if (elapsedDays > 203 && elapsedDays <= 232) {
                    return "7months ago";
                }
                if (elapsedDays > 232 && elapsedDays <= 261) {
                    return "8months ago";
                }
                if (elapsedDays > 261 && elapsedDays <= 290) {
                    return "9months ago";
                }
                if (elapsedDays > 290 && elapsedDays <= 319) {
                    return "10months ago";
                }
                if (elapsedDays > 319 && elapsedDays <= 348) {
                    return "11months ago";
                }
                if (elapsedDays > 348 && elapsedDays <= 360) {
                    return "12months ago";
                }

                if (elapsedDays > 360 && elapsedDays <= 720) {
                    return "1 year ago";
                }
            }

        } catch (ParseException e) {
            e.printStackTrace();
        }
        return result;
    }

    public static String getAddedDate(int mDay) {
        SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
        Calendar c = Calendar.getInstance();
        c.setTime(new Date());
        c.add(Calendar.DATE, mDay);  // number of days to add, can also use Calendar.DAY_OF_MONTH in place of Calendar.DATE
        SimpleDateFormat sdf1 = new SimpleDateFormat("dd-MMM-yyyy");
        String output = sdf1.format(c.getTime());
        return output;
    }

    public static  String  getValidatedDate(){
        SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
        Calendar c = Calendar.getInstance();
        c.setTime(new Date());
        SimpleDateFormat sdf1 = new SimpleDateFormat("dd-MMM-yyyy");
        String output = sdf1.format(c.getTime());
        return output;
    }

    public static void shareAppLink(Context mContext) {
        try {
            Intent shareIntent = new Intent(Intent.ACTION_SEND);
            shareIntent.setType("text/plain");
            shareIntent.putExtra(Intent.EXTRA_SUBJECT, mContext.getResources().getString(R.string.app_name));
            String shareMessage = "\nShare content here\n\n";
            shareMessage = shareMessage + "https://play.google.com/store/apps/details?id=" + BuildConfig.APPLICATION_ID + "\n\n";
            shareIntent.putExtra(Intent.EXTRA_TEXT, shareMessage);
            mContext.startActivity(Intent.createChooser(shareIntent, "choose one"));
        } catch (Exception e) {
            //e.toString();
        }
    }

    public static void shareDynamicLink(Context mContext, String mLink) {
        try {
            Intent shareIntent = new Intent(Intent.ACTION_SEND);
            shareIntent.setType("text/plain");
            shareIntent.putExtra(Intent.EXTRA_SUBJECT, mContext.getResources().getString(R.string.app_name));
            shareIntent.putExtra(Intent.EXTRA_TEXT, mLink);
            mContext.startActivity(Intent.createChooser(shareIntent, "choose one"));
        } catch (Exception e) {
            //e.toString();
        }
    }

    public static void privacyPolicy(Context mContext) {
       /* try {
            Intent browserIntent = new Intent(Intent.ACTION_VIEW, Uri.parse(ServerConstants.ServerUrl.PRIVACY_POLICY_WEB_URL));
            mContext.startActivity(browserIntent);
        } catch (Exception e) {
            //e.toString();
        }*/
    }
}
