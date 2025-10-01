package com.webtech.controller;

import com.webtech.entity.About;
import com.webtech.entity.Contact;
import com.webtech.repo.AboutRepository;
import com.webtech.repo.ContactRepository;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api")
@CrossOrigin(origins = "http://localhost:3000")
public class MainController {

    private final ContactRepository contactRepo;
    private final AboutRepository aboutRepo;

    public MainController(ContactRepository contactRepo, AboutRepository aboutRepo) {
        this.contactRepo = contactRepo;
        this.aboutRepo = aboutRepo;
    }

    // Save contact form
    @PostMapping("/savewcontact")
    public Contact saveContact(@RequestBody Contact contact) {
        return contactRepo.save(contact);
    }

    // Get all contacts
/*    @GetMapping("/contact")
    public List<Contact> getContacts() {
        return contactRepo.findAll();
    }*/

    // Get about us message
    @GetMapping("/about")
    public String getAbout() {
        return aboutRepo.findAll()
                .stream()
                .map(About::getContent)
                .findFirst()
                .orElse("About us content not available");
    }

    // Update About Us content (admin use)
    @PostMapping("/save-about-content")
    public About updateAbout(@RequestBody About about) {
        return aboutRepo.save(about);
    }

    // List all messages (admin)
    @GetMapping("/contact")
    public List<Contact> getAllContacts() {
        return contactRepo.findAll();
    }
}

