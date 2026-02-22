package com.example.example.domain;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.data.annotation.Id;
import org.springframework.data.relational.core.mapping.Table;

import java.io.Serial;
import java.io.Serializable;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Table(schema = "sales", name = "customer")
public class Customer implements Serializable {

	@Serial
	private static final long serialVersionUID = 4839050687578156058L;

	@Id
	private Long id;

	private String firstName;

	private String lastName;

	private String email;
}
