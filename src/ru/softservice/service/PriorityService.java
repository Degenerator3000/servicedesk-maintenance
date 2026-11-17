package ru.softservice.service;

import java.util.Map;

import ru.softservice.model.Priority;

public class PriorityService {
    private static final Map<String, Priority> MATRIX = Map.of(
        "high|high", Priority.P1,
        "high|medium", Priority.P2,
        "high|low", Priority.P3,
        "medium|high", Priority.P2,
        "medium|medium", Priority.P3,
        "medium|low", Priority.P4,
        "low|high", Priority.P3,
        "low|medium", Priority.P4,
        "low|low", Priority.P4
    );

    public Priority calc(String impact, String urgency) {
        return MATRIX.getOrDefault(impact + "|" + urgency, Priority.P4);
    }
}