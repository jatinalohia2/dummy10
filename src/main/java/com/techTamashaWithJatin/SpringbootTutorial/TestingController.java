package com.techTamashaWithJatin.SpringbootTutorial;

import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class TestingController {

    @PostMapping("/getTest")
    public String test(){
        return "dummy test";
    }

}
