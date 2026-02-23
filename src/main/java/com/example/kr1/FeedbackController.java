//2.1
//package com.example.kr1;
//
//import org.springframework.web.bind.annotation.*;
//import java.util.ArrayList;
//import java.util.List;
//import java.util.Map;
//
//@RestController
//public class FeedbackController {
//
//
//    private final List<Feedback> feedbackStorage = new ArrayList<>();
//
//    @PostMapping("/feedback")
//    public Map<String, String> handleFeedback(@RequestBody Feedback feedback) {
//
//        feedbackStorage.add(feedback);
//
//
//        return Map.of("message", "Feedback received. Thank you, " + feedback.getName() + ".");
//    }
//
//
//
//}
package com.example.kr1;

import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;
import java.util.List;
import java.util.Map;
import java.util.ArrayList;

@RestController
public class FeedbackController {

    private final List<Feedback> feedbackStorage = new ArrayList<>();
    private final List<String> forbiddenWords = List.of("кринж", "рофл", "вайб");

    @PostMapping("/feedback")
    public Map<String, String> addFeedback(@Valid @RequestBody Feedback feedback) {


        for (String word : forbiddenWords) {
            if (feedback.getMessage().toLowerCase().contains(word)) {
                throw new IllegalArgumentException("Использование недопустимых слов");
            }
        }

        feedbackStorage.add(feedback);
        return Map.of("message", "Спасибо, " + feedback.getName() + "! Ваш отзыв сохранён.");
    }
}