package ru.softservice.model;

public enum Priority {
    P1(1, 4), P2(4, 8), P3(8, 24), P4(24, 72);

    private final int reactHours;
    private final int solveHours;

    Priority(int reactHours, int solveHours) {
        this.reactHours = reactHours;
        this.solveHours = solveHours;
    }

    public int reactHours() { return reactHours; }
    public int solveHours() { return solveHours; }
}