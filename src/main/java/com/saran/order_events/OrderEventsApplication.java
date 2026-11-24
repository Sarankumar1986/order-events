package com.saran.order_events;

import com.saran.order_events.model.OrderItem;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import java.math.BigDecimal;

@SpringBootApplication
public class OrderEventsApplication {

	public static void main(String[] args) {


//		OrderItem item = new OrderItem("SKU1", 2, new BigDecimal("3.50"));
//		System.out.println(item);
//		System.out.println("Price: " + item.price());

		SpringApplication.run(OrderEventsApplication.class, args);
	}

}
