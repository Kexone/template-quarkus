package com.prorocketeers.starship;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;

import java.util.Collection;

@ApplicationScoped
public class StarshipService {

    @Inject
    StarshipRepository starshipRepository;

    public Collection<Starship> getStarships() {
        return starshipRepository.listAll();
    }
}
