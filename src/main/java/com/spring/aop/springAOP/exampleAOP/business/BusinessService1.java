package com.spring.aop.springAOP.exampleAOP.business;

import com.spring.aop.springAOP.exampleAOP.data.DataService1;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Arrays;

@Service
public class BusinessService1 {

    @Autowired
    private DataService1 dataService1;

    public int calculateMax(){
        return Arrays.stream(dataService1.getRepository()).max().orElse(0);
    }

    public int throwException(){
        int [] data = dataService1.getRepository();
        throw new RuntimeException("This is a test");
    }
}
