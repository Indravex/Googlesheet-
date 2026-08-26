package com.contact.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import lombok.*;

@Entity
@Table(name = "contact")
@AllArgsConstructor
@NoArgsConstructor
@Data
@Getter
@Setter
public class Contact {
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;

	private String firstName;
	
	private String lastName;
	
	@NotBlank(message = "Email is required!")
	@Email(message = "Please provide valid email !")
	@Column(nullable = false,unique = true)
	private String emailID;

	@Column(nullable = false,unique = true)
	private String phoneNumber;
	
	private String message;
	
	private String address;
	
	private String companyName;
	
}
