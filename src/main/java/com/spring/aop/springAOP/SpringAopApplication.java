package com.spring.aop.springAOP;

import com.spring.aop.springAOP.exampleAOP.business.BusinessService1;
import com.spring.aop.springAOP.exampleAOP.business.BusinessService2;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.EnableAspectJAutoProxy;

@SpringBootApplication
@EnableAspectJAutoProxy
public class SpringAopApplication implements CommandLineRunner {

	private Logger logger = LoggerFactory.getLogger(SpringAopApplication.class);

	@Autowired
	private BusinessService1 businessService1;

	@Autowired
	private BusinessService2 businessService2;

	public static void main(String[] args) {
		SpringApplication.run(SpringAopApplication.class, args);
	}

	@Override
	public void run(String... args) {
		logger.info("Max Value is {}", businessService1.calculateMax());
		logger.info("Min Value is {}", businessService2.calculateMin());
		logger.info("Exception thrown is {}", businessService1.throwException());
	}
}
