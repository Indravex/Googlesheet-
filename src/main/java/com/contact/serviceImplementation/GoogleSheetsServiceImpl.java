package com.contact.serviceImplementation;
import java.io.IOException;
import java.io.InputStream;
import java.util.Collections;
import java.util.List;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.core.io.ClassPathResource;
import org.springframework.stereotype.Service;

import com.contact.entity.Contact;
import com.contact.service.GoogleSheetsService;
import com.google.api.client.googleapis.javanet.GoogleNetHttpTransport;
import com.google.api.client.http.HttpRequestInitializer;
import com.google.api.client.json.gson.GsonFactory;
import com.google.api.services.sheets.v4.Sheets;
import com.google.api.services.sheets.v4.SheetsScopes;
import com.google.api.services.sheets.v4.model.ValueRange;
import com.google.auth.http.HttpCredentialsAdapter;
import com.google.auth.oauth2.GoogleCredentials;

@Service
public class GoogleSheetsServiceImpl implements GoogleSheetsService {

    @Value("${google.sheets.spreadsheet-id}")
    private String spreadsheetId;

    @Value("${google.sheets.range}")
    private String range;

    @Override
    public void addContact(Contact contact) {

        try {
            InputStream inputStream = new ClassPathResource(
                    "credentials/google-credentials.json"
            ).getInputStream();

            GoogleCredentials credentials =
                    GoogleCredentials.fromStream(inputStream)
                            .createScoped(
                                    Collections.singleton(
                                            SheetsScopes.SPREADSHEETS
                                    )
                            );

            HttpRequestInitializer requestInitializer =
                    new HttpCredentialsAdapter(credentials);

            Sheets sheetsService = new Sheets.Builder(
                    GoogleNetHttpTransport.newTrustedTransport(),
                    GsonFactory.getDefaultInstance(),
                    requestInitializer
            )
                    .setApplicationName("contact-api")
                    .build();

            List<Object> row = List.of(
                    contact.getFirstName(),
                    contact.getLastName(),
                    contact.getEmailID(),
                    contact.getPhoneNumber(),
                    contact.getAddress(),
                    contact.getMessage(),
                    contact.getCompanyName()
            );

            ValueRange body = new ValueRange()
                    .setValues(Collections.singletonList(row));

            sheetsService.spreadsheets()
                    .values()
                    .append(spreadsheetId, range, body)
                    .setValueInputOption("USER_ENTERED")
                    .execute();

        } catch (Exception e) {
            throw new RuntimeException(
                    "Failed to save contact details to Google Sheets",
                    e
            );
        }
    }
}