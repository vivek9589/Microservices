package com.learn.microservices.enrollment;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.web.client.RestTemplateBuilder;
import org.springframework.cloud.client.discovery.EnableDiscoveryClient;
import org.springframework.cloud.openfeign.EnableFeignClients;
import org.springframework.context.annotation.Bean;
import org.springframework.web.client.RestTemplate;

/*
@EnableFeignClients   :-
It tells Spring Boot:

“Scan for interfaces annotated with @FeignClient and generate the code to make HTTP calls automatically.”
 */


@SpringBootApplication
@EnableDiscoveryClient
// @EnableFeignClients(basePackages = "com.learn.microservices.enrollment.client")
@EnableFeignClients
public class EnrollmentServiceApplication {

	public static void main(String[] args) {
		SpringApplication.run(EnrollmentServiceApplication.class, args);
	}
/*
	@Bean
	public RestTemplate restTemplate(RestTemplateBuilder builder)
	{
		return builder.build();
	}


 */

}
