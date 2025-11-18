package com.groupeisi.soaptestbis.config;

import org.springframework.boot.web.servlet.ServletRegistrationBean;
import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.core.io.ClassPathResource;
import org.springframework.ws.config.annotation.EnableWs;
import org.springframework.ws.transport.http.MessageDispatcherServlet;
import org.springframework.ws.wsdl.wsdl11.DefaultWsdl11Definition;
import org.springframework.xml.xsd.SimpleXsdSchema;
import org.springframework.xml.xsd.XsdSchema;

/**
 * Configuration du Web Service SOAP
 * Cette classe configure Spring pour exposer notre API SOAP
 * Note: N'hérite plus de WsConfigurerAdapter (déprécié depuis Spring Boot 3.x)
 */
@EnableWs
@Configuration
public class WebServiceConfig {

    /**
     * Configure le servlet qui va gérer les requêtes SOAP
     * Les requêtes seront disponibles sur /ws/*
     */
    @Bean
    public ServletRegistrationBean<MessageDispatcherServlet> messageDispatcherServlet(ApplicationContext applicationContext) {
        MessageDispatcherServlet servlet = new MessageDispatcherServlet();
        servlet.setApplicationContext(applicationContext);
        servlet.setTransformWsdlLocations(true);
        return new ServletRegistrationBean<>(servlet, "/ws/*");
    }

    /**
     * Expose le WSDL (Web Services Description Language)
     * Le WSDL décrit comment utiliser notre API SOAP
     * Accessible à : http://localhost:8080/ws/books.wsdl
     */
    @Bean(name = "books") //important a revoir
    public DefaultWsdl11Definition defaultWsdl11Definition(XsdSchema booksSchema) {
        DefaultWsdl11Definition wsdl11Definition = new DefaultWsdl11Definition();

        // Nom du port
        wsdl11Definition.setPortTypeName("BooksPort");

        // URL où le service est disponible
        wsdl11Definition.setLocationUri("/ws");

        // Namespace cible
        wsdl11Definition.setTargetNamespace("http://example.com/books");

        // Schéma XSD utilisé
        wsdl11Definition.setSchema(booksSchema);

        return wsdl11Definition;
    }

    /**
     * Charge le schéma XSD qui définit la structure des messages
     */
    @Bean
    public XsdSchema booksSchema() {
        return new SimpleXsdSchema(new ClassPathResource("xsd/books.xsd"));
    }
}