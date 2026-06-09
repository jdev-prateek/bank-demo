package com.example.bank.model.postinginstruction;

public class ValidatedInstruction {
	String accountId;

	public ValidatedInstruction(String accountId) {
		this.accountId = accountId;
	}

	public String getAccountId() {
		return accountId;
	}
}
