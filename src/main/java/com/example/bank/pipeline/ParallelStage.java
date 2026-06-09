package com.example.bank.pipeline;

import com.example.bank.exceptions.ParallelStageException;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.CompletableFuture;

public class ParallelStage<SharedContext> implements Stage<SharedContext> {
	List<Stage<SharedContext>> stageList;

	public ParallelStage(List<Stage<SharedContext>> stageList) {
		this.stageList = stageList;
	}

	@Override
	public void execute(SharedContext sharedContext) {
		List<Throwable> errors = new ArrayList<>();

		CompletableFuture.allOf(stageList.stream().map(stage -> {
			return CompletableFuture.runAsync(() -> {
				stage.execute(sharedContext);
			}).exceptionally((throwable) -> {
				errors.add(throwable);
				return null;
			});
		}).toArray(CompletableFuture[]::new)).join();

		if (!errors.isEmpty()) {
			throw new ParallelStageException(errors);
		}
	}

	public static <SharedContext> ParallelStage<SharedContext> parallel(Stage<SharedContext>... stages) {
		return new ParallelStage<>(List.of(stages));
	}
}
