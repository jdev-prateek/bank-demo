package com.example.bank.workflow;

import com.example.bank.exceptions.ParallelStageException;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.CompletableFuture;

public class ParallelStage<SharedContext> implements Stage<SharedContext> {
	private static final Logger log = LoggerFactory.getLogger(ParallelStage.class);
	List<Stage<SharedContext>> stageList;

	public ParallelStage(List<Stage<SharedContext>> stageList) {
		this.stageList = stageList;
	}

	@Override
	public void execute(SharedContext sharedContext) {
		List<Throwable> errors = Collections.synchronizedList(new ArrayList<>());

		CompletableFuture.allOf(stageList.stream().map(stage -> {
			return CompletableFuture.runAsync(() -> {
				long start = System.currentTimeMillis();
				stage.execute(sharedContext);
				long end = System.currentTimeMillis();
				log.info(stage.getClass().getSimpleName() + " took " + (end - start) + " ms");
			}).exceptionally((throwable) -> {
				errors.add(throwable.getCause());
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
