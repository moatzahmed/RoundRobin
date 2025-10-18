package com.example.roundrobinschedule;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;
import java.lang.Process;

public class GanttChartGenerator {
    private static String arrayToString(int[] array) {
        StringBuilder sb = new StringBuilder();
        for (int i : array) {
            sb.append(i).append(" ");
        }
        sb.append("\n");
        return sb.toString();
    }

    public static String generateGanttChart(int numProcesses, int[] arrivalTimes, int[] burstTimes, int timeQuantum , int MN) {
        try {
            String[] command = { "python", "src/ganttChart.py" };

            ProcessBuilder processBuilder = new ProcessBuilder(command);
            Process process = processBuilder.start();

            OutputStreamWriter writer = new OutputStreamWriter(process.getOutputStream());

            writer.write(numProcesses + "\n");
            writer.write(arrayToString(arrivalTimes));
            writer.write(arrayToString(burstTimes));
            writer.write(timeQuantum + "\n");
            writer.write(MN + "\n");
            writer.flush();

            BufferedReader reader = new BufferedReader(new InputStreamReader(process.getInputStream()));

            String line;
            String imagePath = null;
            while ((line = reader.readLine()) != null) {
                imagePath = line;
            }

            process.waitFor();

            return imagePath;
        } catch (IOException | InterruptedException e) {
            e.printStackTrace();
            return null;
        }
    }
}