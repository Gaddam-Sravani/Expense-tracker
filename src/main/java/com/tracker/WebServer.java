package com.tracker;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.SerializationFeature;
import com.fasterxml.jackson.datatype.jsr310.JavaTimeModule;
import com.tracker.dao.ExpenseDAO;
import com.tracker.model.Expense;
import io.javalin.Javalin;
import io.javalin.json.JavalinJackson;

import java.util.Map;

public class WebServer {
    public static void main(String[] args) {
        // 1. Configure Jackson so LocalDate converts cleanly to "YYYY-MM-DD"
        ObjectMapper mapper = new ObjectMapper();
        mapper.registerModule(new JavaTimeModule());
        mapper.disable(SerializationFeature.WRITE_DATES_AS_TIMESTAMPS);

        ExpenseDAO dao = new ExpenseDAO();

        // 2. Start Javalin on port 7070 & serve static files from src/main/resources/public
        Javalin app = Javalin.create(config -> {
            config.jsonMapper(new JavalinJackson(mapper, false));
            config.staticFiles.add("/public");
        }).start(7070);

        // 3. GET /api/expenses -> returns all expenses as JSON
        app.get("/api/expenses", ctx -> {
            ctx.json(dao.getAllExpenses());
        });

        // 4. POST /api/expenses -> reads JSON body, inserts into MySQL
        app.post("/api/expenses", ctx -> {
            Expense incoming = ctx.bodyAsClass(Expense.class);
            dao.addExpense(incoming);
            ctx.status(201).json(Map.of("message", "Expense added successfully"));
        });

        // 5. DELETE /api/expenses/{id} -> deletes expense by ID
        app.delete("/api/expenses/{id}", ctx -> {
            int id = Integer.parseInt(ctx.pathParam("id"));
            dao.deleteExpense(id);
            ctx.json(Map.of("message", "Expense deleted", "id", id));
        });

        // 6. GET /api/summary -> returns category-wise totals as JSON
        app.get("/api/summary", ctx -> {
            ctx.json(dao.getCategorySummary());
        });

        System.out.println("Server running at http://localhost:7070");
    }
}

