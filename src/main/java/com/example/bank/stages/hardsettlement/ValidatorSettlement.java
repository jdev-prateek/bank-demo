package com.example.bank.stages.hardsettlement;

import com.example.bank.model.postinginstruction.PostingInstructionContext;
import com.example.bank.model.postinginstruction.ValidatedInstruction;
import com.example.bank.pipeline.Stage;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;

@Component
public class ValidatorSettlement implements Stage<PostingInstructionContext> {
	private static final Logger log = LoggerFactory.getLogger(ValidatorSettlement.class);

	@Override
	public void execute(PostingInstructionContext postingInstructionContext) {
		ValidatedInstruction validatedInstruction = new ValidatedInstruction("12345");
		postingInstructionContext.setValidatedInstruction(validatedInstruction);
		log.info("validation done");
	}
}
