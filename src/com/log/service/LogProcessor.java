package com.log.service;

import java.util.List;

public class LogProcessor extends Thread {

    private List<String> logs;
    private int info = 0;
    private int error = 0;
    private int warning = 0;

    public LogProcessor(List<String> logs) {
        this.logs = logs;
    }

    public void run() {
        for (String line : logs) {
            if (line.contains("INFO")) info++;
            else if (line.contains("ERROR")) error++;
            else if (line.contains("WARNING")) warning++;
        }
    }

    public int getInfo() { return info; }
    public int getError() { return error; }
    public int getWarning() { return warning; }
}