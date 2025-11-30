package com.bitsamad.BakeryManagement.Bakery_ManagementSystem.Impl;

import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Component;

@Component
@Qualifier("Choco")
public class ChocolateFrostingImpl implements Frosting{
    @Override
    public String getFrostingType() {
        return "Chocolate";
    }
}
