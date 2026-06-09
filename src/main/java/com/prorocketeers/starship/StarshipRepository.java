package com.prorocketeers.starship;

import io.quarkus.hibernate.orm.panache.PanacheRepository;
import jakarta.enterprise.context.ApplicationScoped;

@ApplicationScoped
public class StarshipRepository implements PanacheRepository<Starship> {
}
