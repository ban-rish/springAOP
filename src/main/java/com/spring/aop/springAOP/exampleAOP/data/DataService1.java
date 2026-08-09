package com.spring.aop.springAOP.exampleAOP.data;

import com.spring.aop.springAOP.exampleAOP.annotations.TrackTime;
import org.springframework.stereotype.Repository;

@Repository
public class DataService1 {
    @TrackTime
    public int[] getRepository(){
        return new int[]{1,2,3};
    }

}
