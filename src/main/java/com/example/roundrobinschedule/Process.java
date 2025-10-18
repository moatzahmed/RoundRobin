package com.example.roundrobinschedule;

class Process {
    int id;
    int arrivalTime;
    int burstTime;
    int remainingTime;
    int completionTime;
    int turnAroundTime;
    int waitingTime;
    int responseTime; // Added to store the response time
    boolean isResponseTimeRecorded = false; // Flag to ensure response time is recorded only once
}
