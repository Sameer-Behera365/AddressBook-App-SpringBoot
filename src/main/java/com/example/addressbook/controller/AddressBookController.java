package com.example.addressbook.controller;

import com.example.addressbook.model.AddressBook;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;

@RestController
@RequestMapping("/addressbook")
public class AddressBookController {

    private final List<AddressBook> addressBookList = new ArrayList<>();
    private long idCounter = 1;

    @GetMapping
    public ResponseEntity<List<AddressBook>> getAllContacts() {
        return ResponseEntity.ok(addressBookList);
    }

    @GetMapping("/{id}")
    public ResponseEntity<AddressBook> getContactById(@PathVariable long id) {
        return addressBookList.stream()
                .filter(ab -> ab.getId() == id)
                .findFirst()
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    public ResponseEntity<AddressBook> addContact(@RequestBody AddressBook addressBook) {
        addressBook.setId(idCounter++);
        addressBookList.add(addressBook);
        return ResponseEntity.ok(addressBook);
    }

    @PutMapping("/{id}")
    public ResponseEntity<AddressBook> updateContact(@PathVariable long id,
                                                      @RequestBody AddressBook updatedContact) {
        for (AddressBook ab : addressBookList) {
            if (ab.getId() == id) {
                ab.setName(updatedContact.getName());
                ab.setCity(updatedContact.getCity());
                return ResponseEntity.ok(ab);
            }
        }
        return ResponseEntity.notFound().build();
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteContact(@PathVariable long id) {
        boolean removed = addressBookList.removeIf(ab -> ab.getId() == id);
        if (removed) {
            return ResponseEntity.ok("Contact with ID " + id + " deleted successfully.");
        }
        return ResponseEntity.notFound().build();
    }
}
