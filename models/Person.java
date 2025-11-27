package models;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.io.Serializable;

public class Person implements Serializable {
    protected String id;
    protected String fullName;
    protected LocalDate dateOfBirth;
    protected String email;
    protected String phoneNumber;

    public Person(String id, String fullName, LocalDate dateOfBirth,
                  String email, String phoneNumber) {
        this.id = id;
        this.fullName = fullName;
        this.dateOfBirth = dateOfBirth;
        this.email = email;
        this.phoneNumber = phoneNumber;
    }

    // Getters and setters
    public String getId() { return id; }
    public void setId(String id) { this.id = id; }

    public String getFullName() { return fullName; }
    public void setFullName(String fullName) { this.fullName = fullName; }

    public LocalDate getDateOfBirth() { return dateOfBirth; }
    public void setDateOfBirth(LocalDate dateOfBirth) { this.dateOfBirth = dateOfBirth; }

    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }

    public String getPhoneNumber() { return phoneNumber; }
    public void setPhoneNumber(String phoneNumber) { this.phoneNumber = phoneNumber; }

    @Override
    public String toString() {
        return String.format("%s,%s,%s,%s,%s",
                id, fullName, dateOfBirth.format(DateTimeFormatter.ISO_LOCAL_DATE),
                email, phoneNumber);
    }
}