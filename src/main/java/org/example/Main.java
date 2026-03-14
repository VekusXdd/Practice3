package org.example;

import java.util.*;

public class Main {
    static void main() {
        Employee emp1 = new Employee("Алиса", 123);
        Employee emp2 = new Employee("Алиса", 123);

        Map<Employee, String> roles = new HashMap<>();
        roles.put(emp1, "Работник");

        String role = roles.get(emp2);
        System.out.println(role);

        List<Person> attendees = new ArrayList<>();
        attendees.add(new Person("Иван", 21));
        attendees.add(new Person("Мария", 35));
        attendees.add(new Person("Пётр", 18));
        attendees.add(new Person("Анна", 28));

        Collections.sort(attendees, new Comparator<Person>() {
            @Override
            public int compare(Person p1, Person p2) {
                return Integer.compare(p1.getPersonAge(), p2.getPersonAge());
            }
        });

        System.out.println(attendees);
    }
}
