package com.example.bank.stages.hardsettlement;

import com.example.bank.model.postinginstruction.PostingInstructionContext;
import com.example.bank.workflow.ContextMap;
import com.example.bank.workflow.Stage;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;

@Component
public class SaveTransactionHistory implements Stage {
	private static final Logger log = LoggerFactory.getLogger(SaveTransactionHistory.class);

	@Override
	public void execute(ContextMap contextMap) {
		log.info("transaction saved");
	}
}
