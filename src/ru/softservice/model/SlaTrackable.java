package ru.softservice.model;

public interface SlaTrackable {
    Priority getPriority();
    int getCreatedAt();

    default int deadline() {
        return getCreatedAt() + getPriority().solveHours();
    }
}