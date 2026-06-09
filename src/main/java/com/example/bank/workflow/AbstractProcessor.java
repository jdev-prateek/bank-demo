package com.example.bank.workflow;

import java.util.ArrayList;
import java.util.List;

public abstract class AbstractProcessor<SharedContext> implements Stage<SharedContext> {
	List<Stage<SharedContext>> stageList = new ArrayList<>();

	public abstract void registerStages();

	public AbstractProcessor<SharedContext> addStage(Stage<SharedContext> stage) {
		stageList.add(stage);
		return this;
	}

	public void startPipeline(SharedContext sharedContext){
		for (Stage<SharedContext> stage : stageList) {
			stage.execute(sharedContext);
		}
	}
}
