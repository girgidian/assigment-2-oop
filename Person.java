package models;

// Изменяем implements на Payment
public abstract class Person implements Payment, Comparable<Person> {
    protected int id;
    protected String name;
    protected String surname;
    private static int counter = 1;

    public Person() {
        this.id = counter++;
    }

    public Person(String name, String surname) {
        this();
        this.name = name;
        this.surname = surname;
    }

    @Override
    public abstract double getPaymentAmount(); // Этот метод должен остаться

    @Override
    public int compareTo(Person other) {
        return Integer.compare(this.id, other.id);
    }

    @Override
    public String toString() {
        return id + ". " + name + " " + surname;
    }
}