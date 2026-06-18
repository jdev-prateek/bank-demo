package com.example.bank.stages.hardsettlement;

import com.example.bank.model.postinginstruction.PostingInstructionContext;
import com.example.bank.model.postinginstruction.ValidatedInstruction;
import com.example.bank.processor.postinginstruction.settlement.SettlementContextKeys;
import com.example.bank.workflow.ContextMap;
import com.example.bank.workflow.Stage;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;

@Component
public class ValidatorSettlement implements Stage {
	private static final Logger log = LoggerFactory.getLogger(ValidatorSettlement.class);

	@Override
	public void beforeExecute(ContextMap contextMap) {
		Stage.super.beforeExecute(contextMap);
		System.out.println("called everytime");
	}

	@Override
	public void execute(ContextMap contextMap) {
		ValidatedInstruction validatedInstruction = new ValidatedInstruction("12345");
		contextMap.put(SettlementContextKeys.VALIDATED_INSTRUCTION, validatedInstruction);
		log.info("validation done");
	}
}
