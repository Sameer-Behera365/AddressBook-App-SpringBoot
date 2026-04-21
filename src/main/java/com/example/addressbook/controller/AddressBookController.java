package com.example.addressbook.controller;

import com.example.addressbook.model.AddressBook;
import com.example.addressbook.service.AddressBookService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/addressbook")
public class AddressBookController {

    @Autowired
    private AddressBookService addressBookService;

    @GetMapping
    public ResponseEntity<List<AddressBook>> getAllContacts() {
        return ResponseEntity.ok(addressBookService.getAllContacts());
    }

    @GetMapping("/{id}")
    public ResponseEntity<AddressBook> getContactById(@PathVariable long id) {
        AddressBook ab = addressBookService.getContactById(id);
        if (ab != null) {
            return ResponseEntity.ok(ab);
        }
        return ResponseEntity.notFound().build();
    }

    @PostMapping
    public ResponseEntity<AddressBook> addContact(@RequestBody AddressBook addressBook) {
        return ResponseEntity.ok(addressBookService.addContact(addressBook));
    }

    @PutMapping("/{id}")
    public ResponseEntity<AddressBook> updateContact(@PathVariable long id,
                                                      @RequestBody AddressBook updatedContact) {
        AddressBook ab = addressBookService.updateContact(id, updatedContact);
        if (ab != null) {
            return ResponseEntity.ok(ab);
        }
        return ResponseEntity.notFound().build();
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteContact(@PathVariable long id) {
        boolean removed = addressBookService.deleteContact(id);
        if (removed) {
            return ResponseEntity.ok("Contact with ID " + id + " deleted successfully.");
        }
        return ResponseEntity.notFound().build();
    }
}
