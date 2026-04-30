/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */

/**
 *
 * @author seniorsalvaje
 */

import java.util.ArrayList;

public class BoxWithMaxWeight extends Box {
    
    private int capacidad;
    private ArrayList<Item> lista;
    
    public BoxWithMaxWeight (int capacity) {
        this.capacidad = capacity;
        this.lista = new ArrayList<>();
    }
    
    @Override
    public void add (Item item) {
        int pesoActual = 0;
        for (Item i:lista) {
            pesoActual += i.getWeight();
        }
        
        if (item.getWeight() + pesoActual <= this.capacidad) {
            this.lista.add(item);
        }
    }
    
    @Override
    public boolean isInBox(Item item) {
        return this.lista.contains(item);
    }
}
