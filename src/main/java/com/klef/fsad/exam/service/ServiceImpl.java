package com.klef.fsad.exam.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.klef.fsad.exam.entity.Invoice;
import com.klef.fsad.exam.repository.InvoiceRepository;


@Service
public class ServiceImpl implements com.klef.fsad.exam.service.Service{
	
	@Autowired
	private InvoiceRepository repo;

	@Override
	public String addInvoice(Invoice invoice) {
		repo.save(invoice);
		return "Added successfully";
	}

	@Override
	public List<Invoice> display() {
		return repo.findAll();
	}
	

}
