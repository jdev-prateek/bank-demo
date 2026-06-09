package com.example.bank.model.postinginstruction;

import com.example.bank.entity.AccountDetails;

public class PostingInstructionContext {
	ValidatedInstruction validatedInstruction;
	TransactionHistory transactionHistory;
	AccountDetails accountDetails;
	FraudCheckDetails fraudCheckDetails;

	public ValidatedInstruction getValidatedInstruction() {
		return validatedInstruction;
	}

	public void setValidatedInstruction(ValidatedInstruction validatedInstruction) {
		this.validatedInstruction = validatedInstruction;
	}

	public TransactionHistory getTransactionHistory() {
		return transactionHistory;
	}

	public void setTransactionHistory(TransactionHistory transactionHistory) {
		this.transactionHistory = transactionHistory;
	}

	public AccountDetails getAccountDetails() {
		return accountDetails;
	}

	public void setAccountDetails(AccountDetails accountDetails) {
		this.accountDetails = accountDetails;
	}

	public FraudCheckDetails getFraudCheckDetails() {
		return fraudCheckDetails;
	}

	public void setFraudCheckDetails(FraudCheckDetails fraudCheckDetails) {
		this.fraudCheckDetails = fraudCheckDetails;
	}
}
