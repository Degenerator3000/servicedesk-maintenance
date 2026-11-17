package ru.softservice.service;

import java.util.List;

import ru.softservice.model.Employee;
import ru.softservice.model.Ticket;

public class AssigneeService {
    public Employee choose(Ticket ticket, List<Employee> staff) {
        Employee best = null;
        int bestScore = -1;
        for (Employee e : staff) {
            if (!e.hasSkill(ticket.getSkill())) continue;
            int score = e.score();
            if (score > bestScore) {
                best = e;
                bestScore = score;
            }
        }
        return best;
    }
}