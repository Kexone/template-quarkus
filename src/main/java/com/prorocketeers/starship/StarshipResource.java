package com.prorocketeers.starship;

import jakarta.inject.Inject;
import jakarta.ws.rs.GET;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.Produces;
import org.eclipse.microprofile.openapi.annotations.Operation;
import org.eclipse.microprofile.openapi.annotations.tags.Tag;

import java.util.Collection;

@Path("/api/starship")
@Tag(name = "Starship")
public class StarshipResource {

    @Inject
    StarshipService starshipService;

    @GET
    @Produces("application/json")
    @Operation(summary = "Get all starships")
    public Collection<Starship> getStarships() {
        return starshipService.getStarships();
    }
}
