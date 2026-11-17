package ru.softservice;

import java.util.List;
import java.util.Set;

import ru.softservice.model.*;
import ru.softservice.service.*;

public class Main {
    public static void main(String[] args) {
        List<Employee> staff = List.of(
            new Employee("Иванов", Set.of("python", "sql"), 3),
            new Employee("Петров", Set.of("java", "sql"), 1),
            new Employee("Сидоров", Set.of("java", "android"), 5)
        );

        Ticket ticket = new Incident(101, "Не выгружается отчёт", "java", 0);
        ticket.setPriority(new PriorityService().calc("high", "medium"));
        Employee assignee = new AssigneeService().choose(ticket, staff);
        ticket.assign(assignee);

        System.out.println("Заявка " + ticket.getId() + " (" + ticket.getType()
                + ") приоритет " + ticket.getPriority());
        System.out.println("Исполнитель: " + (assignee == null ? "не найден" : assignee.getName()));

        Ticket change = new ChangeRequest(102, "Экспорт в XML", "java", 2);
        change.setPriority(Priority.P1);
        Ticket consult = new Consultation(103, "Как настроить фильтр", "sql", 10);
        consult.setPriority(Priority.P3);

        for (String row : new SlaService().check(List.of(ticket, change, consult), 7)) {
            System.out.println(row);
        }
    }
}