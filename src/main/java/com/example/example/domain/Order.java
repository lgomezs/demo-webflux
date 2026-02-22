package com.example.example.domain;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.data.annotation.Id;
import org.springframework.data.relational.core.mapping.Column;
import org.springframework.data.relational.core.mapping.Table;

import java.io.Serial;
import java.io.Serializable;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Table(schema = "sales", name = "order_customer")
public class Order implements Serializable {
	@Serial
	private static final long serialVersionUID = 9028497786112115255L;

	@Id
	private Long id;

	@Column("customer_id")
	private Long customerId;

	@Column("order_number")
	private String orderNumber;

	private String status;

}
