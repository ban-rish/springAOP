package com.spring.aop.springAOP.exampleAOP.data;

import com.spring.aop.springAOP.exampleAOP.annotations.TrackTime;
import org.springframework.stereotype.Repository;

@Repository
public class DataService2 {
    @TrackTime
    public int[] getRepository(){

        try {
            Thread.sleep(30);
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }

        return new int[]{11,22,33};
    }
}
