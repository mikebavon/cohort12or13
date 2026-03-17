package org.example;

import org.example.strategy.InternDev;
import org.example.strategy.InternInfra;
import org.example.strategy.InternQa;
import org.example.strategy.InternServiceI;

public class InternFactory {

    public static InternServiceI register(InternType type){
        InternServiceI intern = null;
        if (type == InternType.DEV) {
             intern =  new InternDev();
             //set up iDE FOR DEV
            //SET GIT
            //SET UP DOCKER
            //LINUX....
        } else if (type == InternType.QA)
            intern = new InternQa();
            //test tools....
        else if (type == InternType.INFRA)
            intern  = new InternInfra();
            //set up o.s

        return intern;
    }
}
