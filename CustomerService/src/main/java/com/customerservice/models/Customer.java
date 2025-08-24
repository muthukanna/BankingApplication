package com.customerservice.models;

import java.time.LocalDate;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Data
@AllArgsConstructor
@Table(name = "Customers")
@NoArgsConstructor
public class Customer implements java.io.Serializable {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long cid;
	private String cname;
	private String caddress;
	private String cPAN;
	private Long cnumber;
	private String cemail;
	private LocalDate cdateOfBirth;
	private String cnationalId;
	private Boolean ckycStatus;

}