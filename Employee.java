package models;

// Наследуемся от Person, который уже реализует интерфейс Payment/Payable
public class Employee extends Person {
    private String position;
    private double salary;

    // Конструктор по умолчанию
    public Employee() {
        super();
    }

    // Конструктор со всеми параметрами
    public Employee(String name, String surname, String position, double salary) {
        super(name, surname); // Передаем имя и фамилию в конструктор Person
        this.position = position;
        this.salary = salary;
    }

    // Реализация метода интерфейса
    @Override
    public double getPaymentAmount() {
        return salary;
    }

    // Переопределение toString для красивого вывода в Main
    @Override
    public String toString() {
        return "Employee: " + super.toString() + " (" + position + ")";
    }

    // Геттеры и сеттеры
    public String getPosition() {
        return position;
    }

    public void setPosition(String position) {
        this.position = position;
    }

    public double getSalary() {
        return salary;
    }

    public void setSalary(double salary) {
        this.salary = salary;
    }
}