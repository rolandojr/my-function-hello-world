package com.ramos.functions;

import com.microsoft.azure.functions.ExecutionContext;
import com.microsoft.azure.functions.annotation.BindingName;
import com.microsoft.azure.functions.annotation.BlobTrigger;
import com.microsoft.azure.functions.annotation.FunctionName;

public class BlobFunction {

    @FunctionName("BlobExample")
    public void run(
            @BlobTrigger(
                    name = "file",
                    path = "mycontainer/{name}",
                    dataType = "binary",
                    connection = "AzureWebJobsStorage") byte[] content,
            @BindingName("name") final String name,
            final ExecutionContext context) {

        context.getLogger().info("Archivo detectado: " + name);
        context.getLogger().info("Contenido: " + new String(content));
    }

}
