package com.bitsamad.BakeryManagement.Bakery_ManagementSystem.Impl;

import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Component;

@Component
@Primary
@Qualifier("Vani")
public class VanilaFrostingImpl implements Frosting{
    @Override
    public String getFrostingType() {
        return "Vanila";
    }
}
