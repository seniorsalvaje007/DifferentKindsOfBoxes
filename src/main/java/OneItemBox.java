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

public class OneItemBox extends Box {
    
    private ArrayList<Item> lista;
    
    public OneItemBox () {
        this.lista = new ArrayList<>();
    }
    
    @Override
    public void add (Item item) {
        if (this.lista.size() == 0) {
            this.lista.add(item);
        }
    }
    
    @Override
    public boolean isInBox (Item item) {
        return this.lista.contains(item);
    }
}
