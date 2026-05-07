package com.example.minicrm;

import jakarta.annotation.PostConstruct;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
public class ContactService {

    private final List<Contact> contacts = new ArrayList<>();
    private long nextContactId = 1;
    private long nextTaskId = 1;

    @PostConstruct
    public void addExampleData() {
        Contact anna = addContact(new Contact(0, "Anna Becker", "Muster GmbH", "anna.becker@example.com", "Interessiert an CRM-Prozessen."));
        addTask(anna.getId(), new FollowUpTask(0, "Demo-Termin vereinbaren", LocalDate.now().plusDays(2), "OPEN"));

        Contact max = addContact(new Contact(0, "Max Schneider", "Tech Solutions AG", "max.schneider@example.com", "Nach Angebot im Mai fragen."));
        addTask(max.getId(), new FollowUpTask(0, "Angebot nachfassen", LocalDate.now().plusDays(5), "OPEN"));
    }

    public List<Contact> getAllContacts() {
        return contacts;
    }

    public Contact addContact(Contact contact) {
        contact.setId(nextContactId);
        nextContactId++;

        if (contact.getTasks() == null) {
            contact.setTasks(new ArrayList<>());
        }

        contacts.add(contact);
        return contact;
    }

    public boolean deleteContact(long contactId) {
        return contacts.removeIf(contact -> contact.getId() == contactId);
    }

    public Optional<Contact> findContactById(long contactId) {
        return contacts.stream()
                .filter(contact -> contact.getId() == contactId)
                .findFirst();
    }

    public Optional<FollowUpTask> addTask(long contactId, FollowUpTask task) {
        Optional<Contact> contactOptional = findContactById(contactId);

        if (contactOptional.isEmpty()) {
            return Optional.empty();
        }

        task.setId(nextTaskId);
        nextTaskId++;

        if (task.getStatus() == null || task.getStatus().isBlank()) {
            task.setStatus("OPEN");
        }

        contactOptional.get().getTasks().add(task);
        return Optional.of(task);
    }

    public Optional<FollowUpTask> markTaskAsDone(long contactId, long taskId) {
        Optional<Contact> contactOptional = findContactById(contactId);

        if (contactOptional.isEmpty()) {
            return Optional.empty();
        }

        return contactOptional.get().getTasks().stream()
                .filter(task -> task.getId() == taskId)
                .findFirst()
                .map(task -> {
                    task.setStatus("DONE");
                    return task;
                });
    }
}
