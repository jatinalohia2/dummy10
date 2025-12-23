package com.techTamashaWithJatin.SpringbootTutorial.test;

import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.stereotype.Component;

@Component
@ConditionalOnProperty(name = "deploy.enviroment" , havingValue = "prod")
public class ProductionDatabase implements DataBase {

    @Override
    public String getDB(){
        return "Production Database";
    }

}
