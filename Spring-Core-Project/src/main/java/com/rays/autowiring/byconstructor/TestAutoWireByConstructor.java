package com.rays.autowiring.byconstructor;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

import com.rays.autowiring.byconstructor.Order;

public class TestAutoWireByConstructor {

	public static void main(String[] args) {

		ApplicationContext context = new ClassPathXmlApplicationContext("autowiringByConstructor.xml");

		Order o = context.getBean("order", Order.class);
		
		o.placedOrder(3);

	}
	
}
