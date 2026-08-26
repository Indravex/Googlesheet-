package com.contact;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import com.contact.entity.Contact;
import com.contact.service.ContactService;

@SpringBootTest
@AutoConfigureMockMvc
class ContactControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockBean
    private ContactService contactService;

    @Test
    void createContact_shouldReturnCreated() throws Exception {

        Contact contact = new Contact(
                1L,
                "Kshitija",
                "Awad",
                "kshitija@gmail.com",
                "9876543210",
                "Need more information",
                "Pune",
                "ABC Company"
        );

        when(contactService.saveContact(any(Contact.class)))
                .thenReturn(contact);

        mockMvc.perform(post("/api/contact")
                .contentType(MediaType.APPLICATION_JSON)
                .content("""
                    {
                        "firstName": "Kshitija",
                        "lastName": "Awad",
                        "emailID": "kshitija@gmail.com",
                        "phoneNumber": "9876543210",
                        "message": "Need more information",
                        "address": "Pune",
                        "companyName": "ABC Company"
                    }
                    """))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.emailID")
                        .value("kshitija@gmail.com"));
    }
}