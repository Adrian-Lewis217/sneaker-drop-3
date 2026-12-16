package com.pluralsight.sneakerdrop.controllers;

import com.pluralsight.sneakerdrops.models.Sneaker;
import com.pluralsight.sneakerdrops.services.SneakerService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

// Receives every request that starts with /sneakers and decides the answer.
// What a method returns is the answer itself: Spring turns the list into JSON.
@RestController
@RequestMapping("/sneakers")
public class SneakerController {
    private final SneakerService sneakerService;

    public SneakerController(SneakerService sneakerService){
        this.sneakerService = sneakerService;
    }

    // GET /sneakers: the first row of the design, the list of all sneakers.
    @GetMapping
    public List<Sneaker> getAll() {
        return sneakerService.getAll();
    }
}