package com.example.bank;

import com.example.bank.processor.postinginstruction.settlement.HardSettlementProcessor;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

@SpringBootApplication
public class BankDemoApplication {
	private static final Logger log = LoggerFactory.getLogger(BankDemoApplication.class);

	public static void main(String[] args) {
		SpringApplication.run(BankDemoApplication.class, args);
	}

	@Bean
	public CommandLineRunner commandLineRunner(HardSettlementProcessor hardSettlementProcessor) {
		return args -> {

				hardSettlementProcessor.execute();

		};
	}
}
