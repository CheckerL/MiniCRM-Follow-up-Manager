package com.example.minicrm;

import java.util.ArrayList;
import java.util.List;

public class Contact {

    private long id;
    private String name;
    private String company;
    private String email;
    private String note;
    private List<FollowUpTask> tasks = new ArrayList<>();

    public Contact() {
    }

    public Contact(long id, String name, String company, String email, String note) {
        this.id = id;
        this.name = name;
        this.company = company;
        this.email = email;
        this.note = note;
        this.tasks = new ArrayList<>();
    }

    public long getId() {
        return id;
    }

    public void setId(long id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getCompany() {
        return company;
    }

    public void setCompany(String company) {
        this.company = company;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getNote() {
        return note;
    }

    public void setNote(String note) {
        this.note = note;
    }

    public List<FollowUpTask> getTasks() {
        return tasks;
    }

    public void setTasks(List<FollowUpTask> tasks) {
        this.tasks = tasks;
    }
}
