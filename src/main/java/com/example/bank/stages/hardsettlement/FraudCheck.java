package com.example.bank.stages.hardsettlement;

import com.example.bank.model.postinginstruction.FraudCheckDetails;
import com.example.bank.model.postinginstruction.PostingInstructionContext;
import com.example.bank.processor.postinginstruction.settlement.SettlementContextKeys;
import com.example.bank.workflow.ContextMap;
import com.example.bank.workflow.Stage;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;

@Component
public class FraudCheck implements Stage {
	private static final Logger log = LoggerFactory.getLogger(FraudCheck.class);

	@Override
	public void execute(ContextMap contextMap) {
		log.info("fraud check");
		contextMap.put(SettlementContextKeys.FRAUD_CHECK_DETAILS, checkDetails());
	}

	public FraudCheckDetails checkDetails() {
//		throw new IllegalArgumentException("FraudCheckDetails failed");
		return new FraudCheckDetails();
	}
}
