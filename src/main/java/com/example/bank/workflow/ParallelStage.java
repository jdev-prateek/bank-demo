package com.example.bank.workflow;

import com.example.bank.exceptions.ParallelStageException;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.slf4j.MDC;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.Executor;

public class ParallelStage<SharedContext> implements Stage<SharedContext> {
	private static final Logger log = LoggerFactory.getLogger(ParallelStage.class);
	private final List<Stage<SharedContext>> stageList;
	private final Executor executor;

	public ParallelStage(Executor executor, List<Stage<SharedContext>> stageList) {
		this.executor = executor;
		this.stageList = stageList;
	}

	@Override
	public void execute(SharedContext sharedContext) {
		List<Throwable> errors = Collections.synchronizedList(new ArrayList<>());
		Map<String, String> copyOfContextMap = MDC.getCopyOfContextMap();

		CompletableFuture.allOf(stageList.stream().map(stage -> {
			return CompletableFuture.runAsync(() -> {
				runWithMDC(sharedContext, stage, copyOfContextMap);
			}, executor).exceptionally((throwable) -> {
				errors.add(throwable.getCause());
				return null;
			});
		}).toArray(CompletableFuture[]::new)).join();

		if (!errors.isEmpty()) {
			throw new ParallelStageException(errors);
		}
	}

	private static <SharedContext> void runWithMDC(SharedContext sharedContext,
	                                               Stage<SharedContext> stage,
	                                               Map<String, String> contextMap
	) {
		if (contextMap != null) {
			MDC.setContextMap(contextMap);
		}

		try {
			long start = System.currentTimeMillis();
			stage.execute(sharedContext);
			long end = System.currentTimeMillis();
			log.info(stage.getClass().getSimpleName() + " took " + (end - start) + " ms");
		} finally {
			MDC.clear();
		}
	}

	@SafeVarargs
	public static <SharedContext> ParallelStage<SharedContext> parallel(Executor executor, Stage<SharedContext>... stages) {
		return new ParallelStage<>(executor, List.of(stages));
	}
}
