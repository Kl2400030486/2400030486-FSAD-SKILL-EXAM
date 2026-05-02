package RestfulJPA.Model;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "students")
public class Student {

    @Id
    private int id;   // MANUAL ID (you send it from Postman)

    private String name;
    private double cgpa;
    private boolean dropout;

    // Default constructor (MANDATORY)
    public Student() {
    }

    // Getters & Setters
    public int getId() {
        return id;
    }
    public void setId(int id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }
    public void setName(String name) {
        this.name = name;
    }

    public double getCgpa() {
        return cgpa;
    }
    public void setCgpa(double cgpa) {
        this.cgpa = cgpa;
    }

    public boolean isDropout() {
        return dropout;
    }
    public void setDropout(boolean dropout) {
        this.dropout = dropout;
    }
}