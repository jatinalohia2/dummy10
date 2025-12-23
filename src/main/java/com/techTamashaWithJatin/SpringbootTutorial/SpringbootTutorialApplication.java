package com.techTamashaWithJatin.SpringbootTutorial;

import com.techTamashaWithJatin.SpringbootTutorial.test.DBService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class SpringbootTutorialApplication implements CommandLineRunner{

    @Autowired
    private DBService dbService;

    public static void main(String[] args) {
		SpringApplication.run(SpringbootTutorialApplication.class, args);
    }

    @Override
    public void run(String... args) throws Exception {

        String db = dbService.getDB();
        System.out.println(db);

    }
}
