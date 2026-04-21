package com.example.addressbook.service;

import com.example.addressbook.model.AddressBook;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class AddressBookService {

    private final List<AddressBook> addressBookList = new ArrayList<>();
    private long idCounter = 1;

    public List<AddressBook> getAllContacts() {
        return addressBookList;
    }

    public AddressBook getContactById(long id) {
        return addressBookList.stream()
                .filter(ab -> ab.getId() == id)
                .findFirst()
                .orElse(null);
    }

    public AddressBook addContact(AddressBook addressBook) {
        addressBook.setId(idCounter++);
        addressBookList.add(addressBook);
        return addressBook;
    }

    public AddressBook updateContact(long id, AddressBook updatedContact) {
        for (AddressBook ab : addressBookList) {
            if (ab.getId() == id) {
                ab.setName(updatedContact.getName());
                ab.setCity(updatedContact.getCity());
                return ab;
            }
        }
        return null;
    }

    public boolean deleteContact(long id) {
        return addressBookList.removeIf(ab -> ab.getId() == id);
    }
}
