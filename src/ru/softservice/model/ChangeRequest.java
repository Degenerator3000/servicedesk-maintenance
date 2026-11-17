package ru.softservice.model;

public class ChangeRequest extends Ticket {
    public ChangeRequest(int id, String description, String skill, int createdAt) {
        super(id, description, skill, createdAt);
    }
    @Override public String getType() { return "запрос на изменение"; }
    @Override public boolean needsCodeChange() { return true; }
}