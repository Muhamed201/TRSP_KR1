//2.1
//package com.example.kr1;
//
//public class Feedback {
//    private String name;
//    private String message;
//
//    public Feedback() {}
//
//    public String getName() { return name; }
//    public String getMessage() { return message; }
//}

package com.example.kr1;

import jakarta.validation.constraints.Size;
import jakarta.validation.constraints.NotBlank;

public class Feedback {

    @NotBlank
    @Size(min = 2, max = 50, message = "Имя должно быть от 2 до 50 символов")
    private String name;

    @NotBlank
    @Size(min = 10, max = 500, message = "Отзыв должен быть от 10 до 500 символов")

    private String message;


    public String getName() { return name; }
    public String getMessage() { return message; }
}