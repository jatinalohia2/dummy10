package com.techTamashaWithJatin.SpringbootTutorial;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping(path = "/student")
public class StudentController {

    // api's

//    @RequestMapping(method = RequestMethod.GET , path = "/getSec" )
    @GetMapping("/getSec")
    public String getSecretKey(){
        return "kfhdskhfsdiofhdsiofhsf";
    }

    @RequestMapping(method = RequestMethod.GET , path = "/getPas" )
    public String getPassword(){
        return "1234";
    }

}
