package com.bustracker.bus_tracker.controller;

import com.bustracker.bus_tracker.BusTrackerDTO;
import com.bustracker.bus_tracker.custom_messages.ErrorMessage;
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

        try {
            var result = registroDadosUseCase.execute(registro);
            return ResponseEntity.ok(result);
        }catch (IllegalArgumentException e){
            var errorMessage=new ErrorMessage(e.getMessage(),"INVALID_PARAMS");
            return ResponseEntity.status(400).body(errorMessage);
        }

    }

    @GetMapping("/sendtoapp")
    public ResponseEntity<?> getBusInfo(){
        try {
            var result = getBusInfoUseCase.execute();
            return ResponseEntity.ok(result);
        }catch (NullPointerException e){
            var errorMessage=new ErrorMessage("Nenhum feeder válido ativo!","No Data");
            return ResponseEntity.status(400).body(errorMessage);
        }
    }


}
