package com.example.bank.processor.postinginstruction;

import com.example.bank.model.postinginstruction.PostingInstructionContext;
import com.example.bank.pipeline.AbstractProcessor;

public abstract class AbstractPostingInstruction extends AbstractProcessor<PostingInstructionContext> {
	@Override
	public void execute(PostingInstructionContext postingInstructionContext) {
		startPipeline(postingInstructionContext);
	}
}
