package com.example.bank.workflow;

public interface Stage<SharedContext> {
	default String getName() {
		return getClass().getSimpleName();
	}

	void execute(SharedContext sharedContext);
}


