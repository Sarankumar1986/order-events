package com.saran.order_events;

import java.util.Date;

public class DateTest {

    public static void main(String[] args) {
        Date now = new Date();
        System.out.println("date:" + now);

        String input = "12/16/2022";
        String[] parts = input.split("/");

        int month = Integer.parseInt(parts[0]);   // 12
        int day   = Integer.parseInt(parts[1]);   // 16
        int year  = Integer.parseInt(parts[2]);   // 2022
        byte x = 127;
        char y = 'A';
        char z = 'ஆ';

        System.out.println("Month: " + month + ", Day: " + day + ", Year: " + year);
    }
}

