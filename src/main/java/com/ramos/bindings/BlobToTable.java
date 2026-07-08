package com.ramos.bindings;

import com.microsoft.azure.functions.ExecutionContext;
import com.microsoft.azure.functions.OutputBinding;
import com.microsoft.azure.functions.annotation.BindingName;
import com.microsoft.azure.functions.annotation.BlobTrigger;
import com.microsoft.azure.functions.annotation.FunctionName;
import com.microsoft.azure.functions.annotation.TableOutput;
import com.ramos.entity.FileEntity;

public class BlobToTable {

    @FunctionName("BlobToTable")
    public void run(
            @BlobTrigger(
                    name = "file",
                    path = "mycontainer/{name}",
                    connection = "AzureWebJobsStorage") byte[] content,
            @TableOutput(
                    name = "table",
                    tableName = "mytable",
                    connection = "AzureWebJobsStorage") OutputBinding<FileEntity> output,
            @BindingName("name") final String name,
            final ExecutionContext context) {
        FileEntity entity = new FileEntity();
        entity.setPartitionKey("files");
        entity.setRowKey(name);
        entity.setFileSize(String.valueOf(content.length));
        output.setValue(entity);
        context.getLogger().info("Archivo detectado: " + name);
    }
}