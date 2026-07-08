package com.ramos.functions;

import com.microsoft.azure.functions.ExecutionContext;
import com.microsoft.azure.functions.annotation.FunctionName;
import com.microsoft.azure.functions.annotation.QueueTrigger;

public class QueueFunction {

    @FunctionName("QueueTrigger")
    public void run(
            @QueueTrigger(name = "message", queueName = "myqueue-items", connection = "AzureWebJobsStorage") String message,
            final ExecutionContext context) {
        context.getLogger().info("Queue trigger function processed a message: " + message);
    }
}
