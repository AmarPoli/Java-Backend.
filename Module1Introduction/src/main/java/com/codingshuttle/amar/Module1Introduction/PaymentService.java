package com.codingshuttle.amar.Module1Introduction;

import jakarta.annotation.PostConstruct;
import jakarta.annotation.PreDestroy;

// This is manage own by spring framework to create bean to signify or tell that an annotation are coming from springframework.stereotype.component
// component is something that basically signifies something to the java compiler at run time maybe at the compile time.
// ioc container , spring container application context ....  are same thing
//
//import org.springframework.stereotype.Component;
//
//@Component
public class PaymentService {
    // create the pay Function and printing (paying...) in result;
    public void pay() {
        System.out.println("Paying...");
    }


    @PostConstruct
    public void afterasadssds() {
        System.out.println("before paying");
    }

    @PreDestroy

    public void Beforeaaaaa() {
        System.out.println("Payment is done");
    }

}