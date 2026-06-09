package com.example.bank.exceptions;

import java.util.List;

public class ParallelStageException extends RuntimeException {
	public ParallelStageException(List<Throwable> errors) {
		super("ParallelPipeline Failed (" + errors.size() + " errors)" );
		errors.forEach(this::addSuppressed);
	}
}
