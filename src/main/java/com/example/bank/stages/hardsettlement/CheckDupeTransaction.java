package com.example.bank.stages.hardsettlement;

import com.example.bank.model.postinginstruction.PostingInstructionContext;
import com.example.bank.pipeline.Stage;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;

@Component
public class CheckDupeTransaction implements Stage<PostingInstructionContext> {
	private static final Logger log = LoggerFactory.getLogger(CheckDupeTransaction.class);

	@Override
	public void execute(PostingInstructionContext postingInstructionContext) {
		log.info("dupe check");
	}
}
