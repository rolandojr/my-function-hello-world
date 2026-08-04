package com.ramos.functions;

import com.microsoft.azure.functions.*;
import com.microsoft.azure.functions.annotation.AuthorizationLevel;
import com.microsoft.azure.functions.annotation.FunctionName;
import com.microsoft.azure.functions.annotation.HttpTrigger;

import java.util.Optional;

public class CheckSecretFunction {

    @FunctionName("CheckSecret")
    public HttpResponseMessage run(
            @HttpTrigger(
                    name = "req",
                    methods = {HttpMethod.GET},
                    authLevel = AuthorizationLevel.ANONYMOUS
            ) HttpRequestMessage<Optional<String>> request,
            final ExecutionContext context) {

        // Leer variables de entorno
        String user = System.getenv("SQL_USERNAME");
        String pass = System.getenv("SQL_PASSWORD");

        // Log para verificar en Application Insights
        context.getLogger().info("SQL_USERNAME: " + user);
        context.getLogger().info("SQL_PASSWORD: " + pass);

        // Respuesta HTTP
        return request.createResponseBuilder(HttpStatus.OK)
                .body("User: " + user + ", Pass: " + pass)
                .build();
    }
}