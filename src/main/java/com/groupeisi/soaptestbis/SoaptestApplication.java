package com.groupeisi.soaptestbis;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class SoaptestApplication {

        public static void main(String[] args) {
            SpringApplication.run(SoaptestApplication.class, args);
            System.out.println("\n========================================");
            System.out.println("--> API SOAP demarree avec succes !");
            System.out.println("========================================");
            System.out.println("--> WSDL disponible a : http://localhost:8080/ws/books.wsdl");
            System.out.println("--> Endpoint SOAP : http://localhost:8080/ws");
            System.out.println("========================================\n");
        }

}
