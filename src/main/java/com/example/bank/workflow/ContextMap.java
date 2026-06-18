package com.example.bank.workflow;

import java.util.concurrent.ConcurrentHashMap;

public class ContextMap {
	private final ConcurrentHashMap<ContextKey<?>, Object> map = new ConcurrentHashMap<>();

	public <T> void put(ContextKey<T> key, T val) {
		map.put(key, val);
	}

	@SuppressWarnings("unchecked")
	public <T> T get(ContextKey<T> key) {
		return (T) map.get(key);
	}
}
