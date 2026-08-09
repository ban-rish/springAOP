package com.spring.aop.springAOP.exampleAOP.business;

import com.spring.aop.springAOP.exampleAOP.annotations.TrackTime;
import com.spring.aop.springAOP.exampleAOP.data.DataService1;
import com.spring.aop.springAOP.exampleAOP.data.DataService2;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Arrays;

@Service
public class BusinessService2 {

    @Autowired
    private DataService2 dataService2;

    public int calculateMin(){
        try {
            Thread.sleep(30);
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }

        return Arrays.stream(dataService2.getRepository()).min().orElse(0);
    }

//    public int throwException(){
//        int [] data = dataService1.getRepository();
//        throw new RuntimeException("This is a test");
//    }
}
