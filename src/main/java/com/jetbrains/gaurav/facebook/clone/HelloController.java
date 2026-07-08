
package com.jetbrains.gaurav.facebook.clone;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class HelloController {

    @GetMapping("/hello")
    public String sayHello() {
        return "Hello Coppin State! My Facebook Clone backend is officially alive!";
    }
}

