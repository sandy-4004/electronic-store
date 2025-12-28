package com.electronicStore.entities;

import java.util.Date;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@ToString
public class CreateOrderRequest {

	private String userId;
	private String orderStatus="PENDING";
	private String paymentStatus="NOTPAID";
	private String billingAddress;
	private String billingPhone;
	private String billingName;
	
	
}
