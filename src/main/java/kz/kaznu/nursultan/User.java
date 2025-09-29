package kz.kaznu.nursultan;

public class User {

    private String secondName;
    private String firstName;
    private String surname;
    private int birthYear;
    private String email;

    public String getSecondName() {
        return secondName;
    }

    public void setSecondName(String secondName) {
        this.secondName = secondName;
    }

    public String getFirstName() {
        return firstName;
    }

    public void setFirstName(String firstName) {
        this.firstName = firstName;
    }

    public String getSurname() {
        return surname = surname;
    }

    public void setSurname(String surname) {
        this.surname = surname;
    }

    public int getBirthYear() {
        return birthYear = birthYear;
    }

    public void setBirthYear(int birthYear) {
        this.birthYear = birthYear;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public User(String secondName, String firstName, String surname, int birthYear, String email) {
        this.secondName = secondName;
        this.firstName = firstName;
        this.surname = surname;
        this.birthYear = birthYear;
        this.email = email;
    }

    public void info() {
        System.out.println("ФИО: " + secondName + " " + firstName + " " + surname);
        System.out.println("Год рождения: " + birthYear);
        System.out.println("Email: " + email);
        System.out.println();
    }

}
