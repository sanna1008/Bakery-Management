package com.bitsamad.BakeryManagement.Bakery_ManagementSystem.entity;

import com.bitsamad.BakeryManagement.Bakery_ManagementSystem.Impl.Frosting;
import com.bitsamad.BakeryManagement.Bakery_ManagementSystem.Impl.Syrup;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Component;

@Component
public class CakeBaker {
    Frosting frosting;
    Syrup syrup;

    CakeBaker(@Qualifier("Choco") Frosting frosting, Syrup syrup){
        this.frosting=frosting;
        this.syrup=syrup;
    }

    public void bakeCake(){
        System.out.println("Baking the cake using "+ frosting.getFrostingType() + " and "+ syrup.getSyrupType());

    }
}
