package com.contact.serviceImplementation;

import com.contact.service.GoogleSheetsService;
import org.springframework.stereotype.Service;

import com.contact.entity.Contact;
import com.contact.repository.ContactRepository;
import com.contact.service.ContactService;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class ContactServiceImpl implements ContactService {

	private final ContactRepository contactrepo;

	private final GoogleSheetsService googlesheetservice;
	@Override
	public Contact saveContact(Contact contact) {

//		if (contactrepo.existsByEmailID(contact.getEmailID())) {
//			throw new RuntimeException("Email already exists");
//		}
		Contact savedContact = contactrepo.save(contact);

		googlesheetservice.addContact(savedContact);
		return savedContact;
	}

}
