package com.prorocketeers;


import jakarta.ws.rs.GET;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.Produces;
import org.eclipse.microprofile.openapi.annotations.Operation;
import org.eclipse.microprofile.openapi.annotations.tags.Tag;

import java.util.Map;

@Path("/api/info")
@Tag(name = "Info")
public class InfoResource {

    @GET
    @Produces("application/json")
    @Operation(summary = "Returns backend technology info")
    public Map<String, String> info() {
        return Map.of("technology", "Java 25 / Quarkus / Maven / PostgreSQL");
    }
}