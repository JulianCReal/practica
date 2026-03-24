package com.eci.tdse.math_service;

import java.util.concurrent.atomic.AtomicLong;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
@RestController
public class MathController {
    private final AtomicLong counter = new AtomicLong();
    @GetMapping("/sqrt")
    public MathResponse sqrt(@RequestParam(value = "number") double number) {
        return new MathResponse(counter.incrementAndGet(), Math.sqrt(number));
    }
}
