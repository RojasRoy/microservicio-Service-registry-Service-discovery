package com.aprendiendo.meter_converter.server;

import org.springframework.stereotype.Service;

@Service
public class ConverterServer implements IConverterServer{


    @Override
    public Double convertCentimeters(Double meters) {

        return meters*100;

    }
}
