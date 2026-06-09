package com.example.bank.stages.hardsettlement;

import com.example.bank.model.postinginstruction.PostingInstructionContext;
import com.example.bank.pipeline.Stage;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;

@Component
public class SaveTransactionHistory implements Stage<PostingInstructionContext> {
	private static final Logger log = LoggerFactory.getLogger(SaveTransactionHistory.class);

	@Override
	public void execute(PostingInstructionContext postingInstructionContext) {
		log.info("transaction saved");
	}
}
