package com.example.minicrm;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/contacts")
@CrossOrigin(origins = "*")
public class ContactController {

    private final ContactService contactService;

    public ContactController(ContactService contactService) {
        this.contactService = contactService;
    }

    @GetMapping
    public List<Contact> getAllContacts() {
        return contactService.getAllContacts();
    }

    @PostMapping
    public ResponseEntity<Contact> addContact(@RequestBody Contact contact) {
        Contact savedContact = contactService.addContact(contact);
        return ResponseEntity.status(HttpStatus.CREATED).body(savedContact);
    }

    @DeleteMapping("/{contactId}")
    public ResponseEntity<String> deleteContact(@PathVariable long contactId) {
        boolean deleted = contactService.deleteContact(contactId);

        if (!deleted) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body("Contact not found");
        }

        return ResponseEntity.noContent().build();
    }

    @PostMapping("/{contactId}/tasks")
    public ResponseEntity<?> addTask(@PathVariable long contactId, @RequestBody FollowUpTask task) {
        return contactService.addTask(contactId, task)
                .<ResponseEntity<?>>map(savedTask -> ResponseEntity.status(HttpStatus.CREATED).body(savedTask))
                .orElseGet(() -> ResponseEntity.status(HttpStatus.NOT_FOUND).body("Contact not found"));
    }

    @PatchMapping("/{contactId}/tasks/{taskId}/done")
    public ResponseEntity<?> markTaskAsDone(@PathVariable long contactId, @PathVariable long taskId) {
        return contactService.markTaskAsDone(contactId, taskId)
                .<ResponseEntity<?>>map(ResponseEntity::ok)
                .orElseGet(() -> ResponseEntity.status(HttpStatus.NOT_FOUND).body("Contact or task not found"));
    }
}
