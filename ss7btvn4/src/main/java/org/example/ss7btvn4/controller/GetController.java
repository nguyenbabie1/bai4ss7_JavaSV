package org.example.ss7btvn4.controller;

import lombok.RequiredArgsConstructor;
import org.example.ss7btvn4.service.GetService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1")
@RequiredArgsConstructor
public class GetController {
    private final GetService getService;
    @GetMapping("/{id}")
    public ResponseEntity<?> get(@PathVariable Long id){
        return ResponseEntity.status(HttpStatus.OK).body(getService.getValue(id));
    }
}
