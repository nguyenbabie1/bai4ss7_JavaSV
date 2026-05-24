package org.example.ss7btvn4.service;

import org.example.ss7btvn4.exception.ResourceNotFoundException;
import org.springframework.stereotype.Service;

@Service
public class GetService {
    public String getValue(Long id){
        if(id!=1L){
            throw new ResourceNotFoundException("Resource not found");
        }
        return ""+id;
    }
}
