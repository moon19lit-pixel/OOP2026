package edu.lua.soto.actividad3.ejercicios;

import java.util.ArrayList;
import java.util.List;

public class Lista {
        public List<Integer> MoverCerosderecha(List<Integer> listaOriginal) {
        //Aqui se guardan los numeros que no son 0//
        List<Integer> listaResult = new ArrayList<>();


        for (Integer numero : listaOriginal) {
            if (numero != 0) { //Aqui se agregan los numeros diferentes a 0//
                listaResult.add(numero);
            }
        }
        while (listaResult.size()< listaOriginal.size()){ //Este metodo ayuda a medir, el size identifica cuantos numeros que no son 0 sean rescatados de la lista original//

            listaResult.add(0);

        }
        return listaResult;


    }
}

