package com.excellence.transformer.poc.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.excellence.transformer.poc.service.ResourceTransformerServiceImpl;

@RestController
@RequestMapping("/api/transform")
public class ResourceTransformerController {

	private final ResourceTransformerServiceImpl resourceTransformerService;

	@Autowired
	public ResourceTransformerController(ResourceTransformerServiceImpl resourceService) {
		super();
		this.resourceTransformerService = resourceService;
	}

	@GetMapping("/{methodName}")
	public ResponseEntity<String> transformByMethodName(@PathVariable("methodName") String methodName) {
		String response = resourceTransformerService.transformByMethodName(methodName);
		return ResponseEntity.ok(response);
	}

	@GetMapping
	public ResponseEntity<String> welcomeMessage() {
		return new ResponseEntity<>("Welcome To Transfoermer", HttpStatus.OK);
	}

}
