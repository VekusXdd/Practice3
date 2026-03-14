package org.example;

public class Person {
    private String personName;
    private int personAge;

    public Person(String personName, int personAge) {
        this.personName = personName;
        this.personAge = personAge;
    }

    public String getPersonName() {
        return personName;
    }

    public int getPersonAge() {
        return personAge;
    }

    @Override
    public String toString() {
        return personName + ", " + personAge;
    }
}
