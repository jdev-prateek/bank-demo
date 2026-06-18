package com.example.bank.processor.postinginstruction.settlement;

import com.example.bank.model.postinginstruction.FraudCheckDetails;
import com.example.bank.model.postinginstruction.ValidatedInstruction;
import com.example.bank.workflow.ContextKey;

public class SettlementContextKeys {
	public static ContextKey<FraudCheckDetails> FRAUD_CHECK_DETAILS =
			new ContextKey<>("fraud check");

	public static ContextKey<ValidatedInstruction> VALIDATED_INSTRUCTION =
			new ContextKey<>("validated instruction");
}
