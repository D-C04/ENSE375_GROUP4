package com.example;

public record TaskResponse(int taskId, String taskName, String startDate,
                           String endDate, String timeOfDay) {}
