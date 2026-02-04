package com.aprendiendo.meter_converter.controller;

import com.aprendiendo.meter_converter.server.IConverterServer;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/converter")
public class ConverterController {

    @Autowired
    private IConverterServer convServ;

    @GetMapping("/meters/{meters}")
    public Double convertCentimeters(@PathVariable double meters){
        return convServ.convertCentimeters(meters);
    }

}
