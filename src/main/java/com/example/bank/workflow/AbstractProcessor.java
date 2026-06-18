package com.example.bank.workflow;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.ArrayList;
import java.util.List;

public abstract class AbstractProcessor {
	private static final Logger log = LoggerFactory.getLogger(AbstractProcessor.class);
	private final List<Stage> stageList = new ArrayList<>();
	private final ContextMap contextMap = new ContextMap();

	public abstract void registerStages();

	public void addStage(Stage stage) {
		stageList.add(stage);
	}

	public void execute(ContextMap contextMap) {
		for (Stage stage : stageList) {
			try {
				stage.beforeExecute(contextMap);
				stage.execute(contextMap);
				stage.afterExecute(contextMap);
			} catch (RuntimeException e) {
				stage.onError(e, contextMap);
			}
		}
	}

	public ContextMap getContextMap() {
		return contextMap;
	}
}
