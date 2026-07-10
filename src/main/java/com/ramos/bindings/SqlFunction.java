package com.ramos.bindings;

import com.microsoft.azure.functions.*;
import com.microsoft.azure.functions.annotation.AuthorizationLevel;
import com.microsoft.azure.functions.annotation.FunctionName;
import com.microsoft.azure.functions.annotation.HttpTrigger;
import com.ramos.repository.DatabasePool;

import java.sql.*;
import java.util.Optional;

public class SqlFunction {

    @FunctionName("HttpToSql")
    public HttpResponseMessage httpToSql(
            @HttpTrigger(
                    name = "req",
                    methods = {HttpMethod.GET},
                    authLevel = AuthorizationLevel.ANONYMOUS) HttpRequestMessage<Optional<String>> request,
            final ExecutionContext context) {
        String name = request.getQueryParameters().get("name");
        if (name == null) {
            return request.createResponseBuilder(HttpStatus.BAD_REQUEST)
                    .body("Please pass a name on the query string")
                    .build();

        }
        String result = "";

        try {
            // connection to jdbc to azure sql
            String url = System.getenv("SQL_URL");
            String sql = "SELECT TOP 1 greeting FROM Greetings WHERE name = ?";

            try (Connection connection = DatabasePool.getDataSource().getConnection();
                 PreparedStatement preparedStatement = connection.prepareStatement(sql)) {
                preparedStatement.setString(1, name);
                try (ResultSet resultSet = preparedStatement.executeQuery()) {
                    if (resultSet.next()) {
                        result = resultSet.getString("greeting");
                    } else {
                        result = "No greeting found for " + name;
                    }
                }
            }

        } catch (Throwable e) {
            context.getLogger().severe("SQL Exception: " + e.getMessage());
            return request.createResponseBuilder(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body("Database error: " + e.getMessage())
                    .build();
        }
        return request.createResponseBuilder(HttpStatus.OK)
                .body(result)
                .build();
    }
}



