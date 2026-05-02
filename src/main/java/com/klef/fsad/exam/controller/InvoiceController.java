package com.klef.fsad.exam.controller;



import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.klef.fsad.exam.entity.Invoice;
import com.klef.fsad.exam.service.Service;

@RestController
public class InvoiceController {
	@Autowired
	private Service service;
	
	@GetMapping("/display")
	public ResponseEntity<List<Invoice>> display()
	{
		List<Invoice> output =service.display();
		return ResponseEntity.status(200).body(output);
	}
	
	@PostMapping("/add")
	public ResponseEntity<String> add(@RequestBody Invoice invoice)
	{
		String output=service.addInvoice(invoice);
		return ResponseEntity.status(201).body(output);
	}
	
	

}
