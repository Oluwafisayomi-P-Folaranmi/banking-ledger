package com.github.jukkarol.clients.transactionService;

import com.github.jukkarol.clients.BaseApiClient;
import com.github.jukkarol.config.TestConfig;
import io.restassured.response.Response;
import org.springframework.stereotype.Component;

import java.math.BigDecimal;
import java.util.Map;

import static io.restassured.RestAssured.given;

@Component
public class TransactionApiClient extends BaseApiClient {

    private final TestConfig myConfig;

    public TransactionApiClient(TestConfig config) {
        super(config.getTransactionService().getUrl());
        this.myConfig = config;
    }

    public Response makeTransfer(String token, String fromAccountNumber, String toAccountNumber, BigDecimal amount) {
        return given(spec)
                .header("Authorization", "Bearer " + token)
                .body(Map.of("fromAccountNumber", fromAccountNumber, "toAccountNumber", toAccountNumber, "amount", amount))
                .when()
                .post("/transactions")
                .then()
                .log().ifError()
                .extract().response();
    }

    public Response getAccountTransactions(String token, String accountNumber) {
        return given(spec)
                .header("Authorization", "Bearer " + token)
                .when()
                .get("/transactions/" + accountNumber)
                .then()
                .log().ifError()
                .extract().response();
    }
}