package com.example.bank.workflow;

public final class ContextKey<T> {
	private final String name;

	public ContextKey(String name) {
		this.name = name;
	}

	public String getName() {
		return name;
	}
}
