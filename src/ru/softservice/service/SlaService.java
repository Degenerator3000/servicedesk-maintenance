package ru.softservice.service;

import java.util.ArrayList;
import java.util.List;

import ru.softservice.model.Ticket;

public class SlaService {
    public List<String> check(List<? extends Ticket> tickets, int now) {
        List<String> report = new ArrayList<>();
        for (Ticket t : tickets) {
            int left = t.deadline() - now;
            String state;
            if (left < 0) state = "просрочен";
            else if (left <= 2) state = "риск";
            else state = "в срок";
            report.add(t.getId() + " " + t.getPriority() + " " + left + " " + state);
        }
        return report;
    }
}