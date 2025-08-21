package com.microservice.ServiceB.controller;

import java.time.Duration;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import reactor.core.publisher.Mono;


@RestController
@RequestMapping("/b")
public class ServiceBController {
	
	@GetMapping
	public String serviceB() {
//		System.out.println("Called from service A");
//		if(true)
//		throw new NullPointerException("Exception from service B");
		System.out.println("Service B is processing...");
//	    try {
//			Thread.sleep(10000);
//		} catch (InterruptedException e) {
//			// TODO Auto-generated catch block
//			e.printStackTrace();
//		}
		System.out.println("Called from service A");
		return "service B is called from service A";
	}
	
	@GetMapping("/process")
    public Mono<String> processServiceB() {
        return Mono.just("Call Successful!")
                   .delayElement(Duration.ofSeconds(5)) // simulates delay
                   .doOnCancel(() -> System.out.println("Call cancelled by client!"));
    }
}
