package com.techTamashaWithJatin.SpringbootTutorial.test;

import org.springframework.stereotype.Component;

@Component
public class DBService {

    // 1. field injection
//    @Autowired
//    private  DataBase dataBase;


    // 2. Recm. part is Constructor injection :

    private final DataBase dataBase;

    public DBService(DataBase dataBase){
        this.dataBase = dataBase;
    }

    public String getDB(){
        return dataBase.getDB();
    }

}
