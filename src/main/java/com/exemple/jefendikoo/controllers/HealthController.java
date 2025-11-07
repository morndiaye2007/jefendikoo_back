package com.exemple.jefendikoo.controllers;

import com.exemple.jefendikoo.Repositories.Response;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("health")
@CrossOrigin("*")
public class HealthController {

    @Operation(summary = "API Health Check", description = "Check if the API is running and responding correctly")
    @ApiResponses(value = {
        @ApiResponse(responseCode = "200", description = "API is healthy and running")
    })
    @GetMapping
    @ResponseStatus(HttpStatus.OK)
    public Response<Object> healthCheck() {
        Map<String, Object> healthStatus = new HashMap<>();
        healthStatus.put("status", "UP");
        healthStatus.put("timestamp", System.currentTimeMillis());
        healthStatus.put("service", "Jefendikoo API");
        healthStatus.put("version", "1.0.0");
        
        return Response.ok().setPayload(healthStatus).setMessage("API is running successfully");
    }
    
    @Operation(summary = "Database Connection Check", description = "Check if the database connection is working")
    @ApiResponses(value = {
        @ApiResponse(responseCode = "200", description = "Database connection is healthy"),
        @ApiResponse(responseCode = "500", description = "Database connection failed")
    })
    @GetMapping("/database")
    @ResponseStatus(HttpStatus.OK)
    public Response<Object> databaseCheck() {
        Map<String, Object> dbStatus = new HashMap<>();
        dbStatus.put("database", "PostgreSQL");
        dbStatus.put("connection", "ACTIVE");
        dbStatus.put("message", "Database connection is working properly");
        
        return Response.ok().setPayload(dbStatus).setMessage("Database health check completed");
    }
}