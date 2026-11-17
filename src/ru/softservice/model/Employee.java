package ru.softservice.model;

import java.util.Set;

public class Employee {
    private final String name;
    private final Set<String> skills;
    private final int load;

    public Employee(String name, Set<String> skills, int load) {
        this.name = name;
        this.skills = skills;
        this.load = load;
    }

    public String getName() { return name; }
    public int getLoad() { return load; }
    public boolean hasSkill(String skill) { return skills.contains(skill); }
    public int score() { return 10 - load; }
}