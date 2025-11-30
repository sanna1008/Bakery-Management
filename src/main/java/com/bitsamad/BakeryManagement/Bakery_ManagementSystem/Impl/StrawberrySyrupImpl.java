package com.bitsamad.BakeryManagement.Bakery_ManagementSystem.Impl;

import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Component;

@Component
@Qualifier("Straw")
public class StrawberrySyrupImpl implements Syrup{
    @Override
    public String getSyrupType() {
        return "Strawberry";
    }
}
