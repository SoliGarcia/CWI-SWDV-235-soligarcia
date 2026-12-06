package edu.cwi;

import static org.junit.Assert.assertEquals;
import org.junit.Test;

import io.javalin.Javalin;
import static io.javalin.apibuilder.ApiBuilder.crud;
import io.javalin.testtools.JavalinTest;
import io.javalin.testtools.Response;

public class TransactionsControllerTest {

    @Test
    public void getUnknownTransaction() {

        Javalin app = Javalin.create(config -> {
            config.routes.apiBuilder(() -> {
                crud("transactions/{id}", new TransactionsController());
            });
        });


        JavalinTest.test(app, (server, client) -> {
            Response response = client.get("/transactions/67");


            assertEquals(404, response.code());
            assertEquals("Transaction not found", response.body().string());
        });
    }
}