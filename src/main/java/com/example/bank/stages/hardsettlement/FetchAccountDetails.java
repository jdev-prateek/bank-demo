package com.example.bank.stages.hardsettlement;

import com.example.bank.entity.AccountDetails;
import com.example.bank.model.postinginstruction.PostingInstructionContext;
import com.example.bank.workflow.ContextMap;
import com.example.bank.workflow.Stage;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;

@Component
public class FetchAccountDetails implements Stage {
	private static final Logger log = LoggerFactory.getLogger(FetchAccountDetails.class);

	@Override
	public void execute(ContextMap contextMap) {
		log.info("account details");
//		contextMap.put(AccountDetails.class, getAccount());
	}

	public AccountDetails getAccount() {
//		throw new IllegalArgumentException("AccountDetails failed");
		return new AccountDetails("12345");
	}
}
