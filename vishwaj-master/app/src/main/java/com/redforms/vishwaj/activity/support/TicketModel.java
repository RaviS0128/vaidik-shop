package com.redforms.vishwaj.activity.support;

import com.google.gson.annotations.SerializedName;

import java.util.List;

/** Reply of ticketlist (ticketId, subject, status, date) and ticketdetail (fromAdmin, message, date). */
public class TicketModel {

    @SerializedName("responseCode")
    public String responseCode;

    @SerializedName("message")
    public String message;

    @SerializedName("responseData")
    public List<Row> rows;

    public static class Row {
        @SerializedName("ticketId")
        public int ticketId;
        @SerializedName("subject")
        public String subject;
        @SerializedName("status")
        public String status;
        @SerializedName("fromAdmin")
        public boolean fromAdmin;
        @SerializedName("message")
        public String message;
        @SerializedName("date")
        public String date;
    }
}
