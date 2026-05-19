package com.truck;

import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/trucks")
public class TruckController {

    private final List<Truck> trucks = List.of(
        new Truck("Mercedes SK 1844", "OM 442 LA", 1994),
        new Truck("Mercedes SK 2644", "OM 442 LA", 1996),
        new Truck("Mercedes Actros",  "OM 471",   2012)
    );

    @GetMapping
    public List<Truck> getAllTrucks() {
        return trucks;
    }

    @GetMapping("/health")
    public String health() {
        return "OK";
    }
}
