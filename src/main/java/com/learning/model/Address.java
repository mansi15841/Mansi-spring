package com.learning.model;

import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Component;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.PackagePrivate;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Component
@Primary
public class Address implements AddInterface{
	
	private String city = "Panipat", state = "HR";

	
}
