package ru.softservice.model;

public class Consultation extends Ticket {
    public Consultation(int id, String description, String skill, int createdAt) {
        super(id, description, skill, createdAt);
    }
    @Override public String getType() { return "консультация"; }
    @Override public boolean needsCodeChange() { return false; }
}
