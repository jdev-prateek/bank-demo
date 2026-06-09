package com.example.bank.stages.hardsettlement;

import com.example.bank.model.postinginstruction.FraudCheckDetails;
import com.example.bank.model.postinginstruction.PostingInstructionContext;
import com.example.bank.workflow.Stage;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;

@Component
public class FraudCheck implements Stage<PostingInstructionContext> {
	private static final Logger log = LoggerFactory.getLogger(FraudCheck.class);

	@Override
	public void execute(PostingInstructionContext postingInstructionContext) {
		log.info("fraud check");
		postingInstructionContext.setFraudCheckDetails(checkDetails());
	}

	public FraudCheckDetails checkDetails() {
//		throw new IllegalArgumentException("FraudCheckDetails failed");
		return new FraudCheckDetails();
	}
}
