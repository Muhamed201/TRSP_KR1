package com.example.kr1;

import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;
import java.util.Map;

@RestController
public class PersonController {
// 1.4
//    @GetMapping("/users")
//    public Person getUser() {
//        return new Person("Рамазанов Мухамед", 1);
//    }


    @PostMapping("/user")
    public Person checkAdult(@RequestBody Map<String, Object> input) {
        String name = (String) input.get("name");
        int age = (Integer) input.get("age");

        boolean isAdult = age >= 18;

        return new Person(name, age, isAdult);
    }
}

