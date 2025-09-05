package com.shubhgupta.practise.threadfiles;

import static com.shubhgupta.practise.service.PracUtils.lineChange;
import static com.shubhgupta.practise.service.PracUtils.localPrint;

public class CountRunnable implements Runnable {
    public void run() {
            lineChange();
            localPrint("From CountRunnable");
        for (int i = 1; i <= 10; i++) {
            localPrint(i);
        }
    }
}
