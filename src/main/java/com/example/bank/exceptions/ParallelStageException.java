package com.example.bank.exceptions;

import java.util.ArrayList;
import java.util.List;

public class ParallelStageException extends RuntimeException {
	List<Throwable> errors;

	public ParallelStageException(List<Throwable> errors) {
		super("ParallelStage Failed");
		this.errors = errors;
	}

	public List<Throwable> getErrors() {
		return errors;
	}

	@Override
	public String toString() {
		return "ParallelStageException{" +
				"errors=" + errors +
				'}';
	}
}
