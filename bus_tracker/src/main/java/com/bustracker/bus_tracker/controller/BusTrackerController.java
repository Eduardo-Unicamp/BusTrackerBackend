package com.bustracker.bus_tracker.controller;

import com.bustracker.bus_tracker.BusTrackerDTO;

import com.bustracker.bus_tracker.entity.Registro;
import com.bustracker.bus_tracker.useCases.RegistroDadosUseCase;
import com.bustracker.bus_tracker.useCases.GetBusInfoUseCase;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RequestMapping("/bustracker")
@RestController
public class BusTrackerController {

    @Autowired
    RegistroDadosUseCase registroDadosUseCase;

    @Autowired
    GetBusInfoUseCase getBusInfoUseCase;

    @PostMapping("/create")
    public ResponseEntity<?> create(@RequestBody Registro registro){
            var result = registroDadosUseCase.execute(registro);
            return ResponseEntity.ok(result);

    }

    @GetMapping("/sendtoapp")
    public ResponseEntity<?> getBusInfo(){
            var result = getBusInfoUseCase.execute();
            return ResponseEntity.ok(result);
    }


}
