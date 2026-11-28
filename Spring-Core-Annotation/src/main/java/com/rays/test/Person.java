package com.rays.test;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

public class Person {

	@Component("person")
	public class person{
		
		
		@Value("Shivani")
		private String name;
		
		@Value("Indore")
		private String address;
		
		
		public String getName() {
			return name;
		}

		public void setName(String name) {
			this.name = name;
		}

		public String getAddress() {
			return address;
		}

		public void setAddress(String address) {
			this.address = address;
		}

	
		
	}
	
}
