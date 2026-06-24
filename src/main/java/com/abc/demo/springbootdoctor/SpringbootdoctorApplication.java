package com.abc.demo.springbootdoctor;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.client.discovery.EnableDiscoveryClient;
import org.springframework.cloud.client.loadbalancer.LoadBalanced;
import org.springframework.cloud.client.loadbalancer.LoadBalanced;
import org.springframework.context.annotation.Bean;
import org.springframework.web.client.RestTemplate;
import org.springframework.web.reactive.function.client.WebClient;
@EnableDiscoveryClient
@SpringBootApplication
public class SpringbootdoctorApplication {
	public static void main(String[] args) {
		SpringApplication.run(SpringbootdoctorApplication.class, args);
	}
	@LoadBalanced
	@Bean
	public RestTemplate template() {
		return new RestTemplate();
	}
//	@Bean
//	public WebClient webclient() {
//		return WebClient.builder().build();
//		
//	}
}