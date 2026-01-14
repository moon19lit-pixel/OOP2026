package edu.lua.soto.actividad1.ui;

import edu.lua.soto.actividad1.process.Switch;

public class CLI {
    public static void start(){
        Switch switch_wifi = new Switch();
        System.out.println("bienvenido al programa");
        System.out.println("el switch esta"+switch_wifi.isOn());
        if(switch_wifi.isOn()){
            System.out.println("deseas apagar el switch");
        }
        System.out.println("el switch esta"+switch_wifi.isOn());
    }
}
