package com.example.bank.workflow;

public interface Stage {
	default String getName() {
		return getClass().getSimpleName();
	}

	void execute(ContextMap contextMap);

	default void beforeExecute(ContextMap contextMap) {
	}

	default void afterExecute(ContextMap contextMap) {
	}

	default void onError(Throwable exception, ContextMap contextMap) {
	}
}
