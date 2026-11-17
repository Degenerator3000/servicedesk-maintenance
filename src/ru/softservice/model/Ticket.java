package ru.softservice.model;

public abstract class Ticket implements Assignable, SlaTrackable {
    private final int id;
    private final String description;
    private final String skill;
    private final int createdAt;
    private Priority priority = Priority.P4;
    private Status status = Status.NEW;
    private Employee assignee;

    protected Ticket(int id, String description, String skill, int createdAt) {
        this.id = id;
        this.description = description;
        this.skill = skill;
        this.createdAt = createdAt;
    }

    public abstract String getType();
    public abstract boolean needsCodeChange();

    public int getId() { return id; }
    public String getDescription() { return description; }
    public String getSkill() { return skill; }
    public Status getStatus() { return status; }
    public void setStatus(Status status) { this.status = status; }
    public void setPriority(Priority priority) { this.priority = priority; }

    @Override public Priority getPriority() { return priority; }
    @Override public int getCreatedAt() { return createdAt; }
    @Override public Employee getAssignee() { return assignee; }

    @Override
    public void assign(Employee employee) {
        this.assignee = employee;
        this.status = Status.IN_PROGRESS;
    }
}