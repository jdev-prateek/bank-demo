package com.example.bank.pipeline;

public interface Stage<SharedContext> {
	void execute(SharedContext sharedContext);
}


