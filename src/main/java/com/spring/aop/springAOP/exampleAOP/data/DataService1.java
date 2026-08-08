package com.spring.aop.springAOP.exampleAOP.data;

import org.springframework.stereotype.Repository;

@Repository
public class DataService1 {

    public int[] getRepository(){
        return new int[]{1,2,3};
    }

}
