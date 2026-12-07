package com.example.task02;

public class Task02Main {
    public static void main(String[] args) {
        TimeSpan t1 = new TimeSpan(0, 90, 0);
        System.out.println(t1.getMinutes());

        t1.subtract(new TimeSpan(0, 30, 0));
        System.out.println(t1);

        TimeSpan t = new TimeSpan(0, 0, -1);
    }
}
