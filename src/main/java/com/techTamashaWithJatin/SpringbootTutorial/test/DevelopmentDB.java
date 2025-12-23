package com.techTamashaWithJatin.SpringbootTutorial.test;

import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.stereotype.Component;


@Component
@ConditionalOnProperty(name = "deploy.enviroment" , havingValue = "dev")
public class DevelopmentDB implements DataBase{

    @Override
    public String getDB(){
        return "Development Database";
    }

}
