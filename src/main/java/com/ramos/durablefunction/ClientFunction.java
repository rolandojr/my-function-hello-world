package com.ramos.durablefunction;

import com.microsoft.azure.functions.*;
import com.microsoft.azure.functions.annotation.AuthorizationLevel;
import com.microsoft.azure.functions.annotation.FunctionName;
import com.microsoft.azure.functions.annotation.HttpTrigger;
import com.microsoft.durabletask.DurableTaskClient;
import com.microsoft.durabletask.azurefunctions.DurableClientContext;
import com.microsoft.durabletask.azurefunctions.DurableClientInput;

import java.util.Optional;

public class ClientFunction {

    @FunctionName("StartOrchestration")
    public HttpResponseMessage startOrchestration(
            @HttpTrigger(
                    name = "req",
                    methods = {HttpMethod.GET, HttpMethod.POST},
                    authLevel = AuthorizationLevel.ANONYMOUS) HttpRequestMessage<Optional<String>> request,
            @DurableClientInput(name = "client") DurableClientContext clientContext,
            final ExecutionContext context) {
        context.getLogger().info("Iniciando gatillo HTTP para Durable Functions...");
        String name = request.getQueryParameters().get("name");
        DurableTaskClient client = clientContext.getClient();
        String instanceId = client.scheduleNewOrchestrationInstance("OrchestratorFunction", name);
        context.getLogger().info("Orquestación iniciada con ID de instancia: " + instanceId);

        return clientContext.createCheckStatusResponse(request, instanceId);

    }
}
