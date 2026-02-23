package com.example.kr1;

import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;
import java.util.Map;

@RestController
public class SumController {

    @PostMapping("/sum")
    public Map<String, Integer> calculateSum(@RequestBody Map<String, Integer> numbers) {
        int a = numbers.get("a");
        int b = numbers.get("b");
        int sum = a + b;

        return Map.of("result", sum);
    }
}