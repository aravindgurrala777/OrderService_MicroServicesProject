package com.project.task.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.project.task.dto.OrderResponseDto;
import com.project.task.service.OrderService;

@RestController
@RequestMapping("/task/order")
public class OrderController {

	@Autowired
	private OrderService orderService;
	
	@GetMapping("/{id}")
	public ResponseEntity<OrderResponseDto> getOrderById(@PathVariable Long id){
		
		OrderResponseDto response = orderService.getOrderById(id);
		
		if(response == null) {
			
			return ResponseEntity.notFound().build();
		}
		
		return ResponseEntity.ok(response);
	}
	
}
