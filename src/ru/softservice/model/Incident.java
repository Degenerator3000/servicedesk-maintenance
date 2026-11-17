package ru.softservice.model;

public class Incident extends Ticket {
    public Incident(int id, String description, String skill, int createdAt) {
        super(id, description, skill, createdAt);
    }
    @Override public String getType() { return "инцидент"; }
    @Override public boolean needsCodeChange() { return true; }
}