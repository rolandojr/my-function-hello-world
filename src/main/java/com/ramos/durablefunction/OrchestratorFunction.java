package com.ramos.durablefunction;

import com.microsoft.azure.functions.ExecutionContext;
import com.microsoft.azure.functions.annotation.FunctionName;
import com.microsoft.durabletask.Task;
import com.microsoft.durabletask.TaskOrchestrationContext;
import com.microsoft.durabletask.azurefunctions.DurableActivityTrigger;
import com.microsoft.durabletask.azurefunctions.DurableOrchestrationTrigger;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class OrchestratorFunction {

    @FunctionName("OrchestratorFunction")
    public List<String> runOrchestrator(
            @DurableOrchestrationTrigger(name = "ctx") TaskOrchestrationContext ctx) {

        String name = ctx.getInput(String.class);

        List<String> names = Arrays.asList("Rolando", "Ana", "Luis", "Carlos");

        List<Task<String>> tasks = names.stream()
                .map(data -> ctx.callActivity("SayHelloActivity", data, String.class))
                .toList();
        return ctx.allOf(tasks).await();
    }

    @FunctionName("SayHelloActivity")
    public String sayHelloActivity(
            @DurableActivityTrigger(name = "name") String name,
            final ExecutionContext context) {
        try {
            context.getLogger().info("Iniciando operacion para : " + name);
            Thread.sleep(50000); // Simulate some work
            context.getLogger().info("Finalizando operacion para : " + name);
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
        return "Hello, " + name + "!";
    }

    @FunctionName("SaveToDatabaseActivity")
    public String saveToDatabaseActivity(
            @DurableActivityTrigger(name = "greeting") String greeting,
            final ExecutionContext context) {
        // Simulate saving to a database
        context.getLogger().info("Saving to database: " + greeting);
        return "Saved: " + greeting;
    }
}