package com.example.bank.processor.postinginstruction.settlement;


import com.example.bank.stages.hardsettlement.CheckDupeTransaction;
import com.example.bank.stages.hardsettlement.FetchAccountDetails;
import com.example.bank.stages.hardsettlement.FraudCheck;
import com.example.bank.stages.hardsettlement.SaveTransactionHistory;
import com.example.bank.stages.hardsettlement.ValidatorSettlement;
import com.example.bank.workflow.ContextMap;
import jakarta.annotation.PostConstruct;
import org.springframework.stereotype.Component;

import java.util.concurrent.Executor;

import static com.example.bank.workflow.ParallelStage.parallel;

@Component
public class HardSettlementProcessor extends AbstractPostingInstruction {

	private final ValidatorSettlement validatorSettlement;
	private final CheckDupeTransaction checkDupeTransaction;
	private final SaveTransactionHistory saveTransactionHistory;
	private final FetchAccountDetails accountDetails;
	private final FraudCheck fraudCheck;
	private final Executor workflowExecutor;

	public HardSettlementProcessor(ValidatorSettlement validatorSettlement,
	                               CheckDupeTransaction checkDupeTransaction,
	                               SaveTransactionHistory saveTransactionHistory,
	                               FetchAccountDetails accountDetails,
	                               FraudCheck fraudCheck, Executor workflowExecutor) {
		this.validatorSettlement = validatorSettlement;
		this.checkDupeTransaction = checkDupeTransaction;
		this.saveTransactionHistory = saveTransactionHistory;
		this.accountDetails = accountDetails;
		this.fraudCheck = fraudCheck;
		this.workflowExecutor = workflowExecutor;
	}

	@PostConstruct
	public void registerStages() {
		addStage(validatorSettlement);
		addStage(checkDupeTransaction);
		addStage(parallel(workflowExecutor, accountDetails, fraudCheck));
		addStage(saveTransactionHistory);
	}

	@Override
	public void execute() {
		ContextMap contextMap1 = getContextMap();
		execute(contextMap1);
	}
}
