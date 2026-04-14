package com.log.app;

import com.log.service.LogProcessor;
import java.io.*;
import java.util.*;

public class LogAnalyzerApp {

    public static void main(String[] args) throws Exception {

        List<String> logs = new ArrayList<>();

        BufferedReader br = new BufferedReader(new FileReader("log.txt"));
        String line;

        while ((line = br.readLine()) != null) {
            logs.add(line);
        }
        br.close();

        int mid = logs.size() / 2;

        List<String> part1 = logs.subList(0, mid);
        List<String> part2 = logs.subList(mid, logs.size());

        LogProcessor t1 = new LogProcessor(part1);
        LogProcessor t2 = new LogProcessor(part2);

        t1.start();
        t2.start();

        t1.join();
        t2.join();

        int totalInfo = t1.getInfo() + t2.getInfo();
        int totalError = t1.getError() + t2.getError();
        int totalWarning = t1.getWarning() + t2.getWarning();

        System.out.println("INFO Count: " + totalInfo);
        System.out.println("ERROR Count: " + totalError);
        System.out.println("WARNING Count: " + totalWarning);
    }
}