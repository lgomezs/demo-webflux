package com.example.example.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serializable;

@AllArgsConstructor
@NoArgsConstructor
@Data
public class ProductDTO implements Serializable {
	private static final long serialVersionUID = 1L;

	private String id;

	private String name;

	private String description;
}
