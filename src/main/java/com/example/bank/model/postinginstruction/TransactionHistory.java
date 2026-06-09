package com.example.bank.model.postinginstruction;

public class TransactionHistory {
	String transactionId;

	public TransactionHistory(String transactionId) {
		this.transactionId = transactionId;
	}

	public String getTransactionId() {
		return transactionId;
	}
}
