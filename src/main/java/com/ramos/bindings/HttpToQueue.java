package com.ramos.bindings;

import com.microsoft.azure.functions.ExecutionContext;
import com.microsoft.azure.functions.HttpMethod;
import com.microsoft.azure.functions.HttpRequestMessage;
import com.microsoft.azure.functions.OutputBinding;
import com.microsoft.azure.functions.annotation.AuthorizationLevel;
import com.microsoft.azure.functions.annotation.FunctionName;
import com.microsoft.azure.functions.annotation.HttpTrigger;
import com.microsoft.azure.functions.annotation.QueueOutput;

import java.util.Optional;

public class HttpToQueue {

    @FunctionName("HttpToQueue")
    public void run(
            @HttpTrigger(
                    name = "req",
                    methods = {HttpMethod.POST},
                    authLevel = AuthorizationLevel.ANONYMOUS) HttpRequestMessage<Optional<String>> request,
            @QueueOutput(
                    name = "msg",
                    queueName = "myqueue",
                    connection = "AzureWebJobsStorage") OutputBinding<String> output,
            final ExecutionContext context) {
        String body = request.getBody().orElse("default");
        output.setValue(body);
        context.getLogger().info(String.format("Sending request to queue: %s", body));
    }
}
