package com.contact.controller;

import com.contact.dto.ApiResponse;
import com.contact.repository.ContactRepository;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.contact.entity.Contact;
import com.contact.service.ContactService;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/contact")
@RequiredArgsConstructor
public class ContactController {
	
	private final ContactService contactService;

	private final ContactRepository contactrepo;
	
	@PostMapping()
	public ResponseEntity<ApiResponse> createContact(@Valid @RequestBody Contact contact){

		if(contactrepo.existsByEmailID(contact.getEmailID())){
			ApiResponse response = new ApiResponse("Email already exists !!");

			return ResponseEntity.status(HttpStatus.CONFLICT).body(response);
		}
		Contact savedContact = contactService.saveContact(contact);

		ApiResponse response = new ApiResponse("Conact details svaed successfully !!");
		
		return ResponseEntity.status(HttpStatus.CREATED).body(response);

	}

}
