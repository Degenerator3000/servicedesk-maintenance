PRIORITY_MATRIX = {
    ("high", "high"): "P1",
    ("high", "medium"): "P2",
    ("high", "low"): "P3",
    ("medium", "high"): "P2",
    ("medium", "medium"): "P3",
    ("medium", "low"): "P4",
    ("low", "high"): "P3",
    ("low", "medium"): "P4",
    ("low", "low"): "P4",
}

SLA_HOURS = {"P1": (1, 4), "P2": (4, 8), "P3": (8, 24), "P4": (24, 72)}

EMPLOYEES = [
    {"name": "Иванов", "skills": ["python", "sql"], "load": 3},
    {"name": "Петров", "skills": ["java", "sql"], "load": 1},
    {"name": "Сидоров", "skills": ["python", "java"], "load": 5},
]


def calc_priority(impact, urgency):
    return PRIORITY_MATRIX.get((impact, urgency), "P4")


def choose_assignee(ticket, employees):
    best = None
    best_score = -1
    for emp in employees:
        if ticket["skill"] not in emp["skills"]:
            continue
        score = 10 - emp["load"]
        if score > best_score:
            best = emp
            best_score = score
    return best


def check_sla(tickets, now):
    result = []
    for t in tickets:
        react_h, solve_h = SLA_HOURS[t["priority"]]
        deadline = t["created"] + solve_h
        left = deadline - now
        if left < 0:
            state = "просрочен"
        elif left <= 2:
            state = "риск"
        else:
            state = "в срок"
        result.append((t["id"], t["priority"], left, state))
    return result


def main():
    ticket = {"id": 101, "skill": "python", "impact": "high", "urgency": "medium"}
    ticket["priority"] = calc_priority(ticket["impact"], ticket["urgency"])
    emp = choose_assignee(ticket, EMPLOYEES)
    print("Заявка", ticket["id"], "приоритет", ticket["priority"])
    print("Исполнитель:", emp["name"] if emp else "не найден")

    tickets = [
        {"id": 101, "priority": "P2", "created": 0},
        {"id": 102, "priority": "P1", "created": 2},
        {"id": 103, "priority": "P3", "created": 10},
    ]
    for row in check_sla(tickets, now=7):
        print(row)


if __name__ == "__main__":
    main()