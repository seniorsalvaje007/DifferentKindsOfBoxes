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

public class MisplacingBox extends Box{
    
    private ArrayList<Item> lista;
    
    public MisplacingBox () {
        this.lista = new ArrayList<>();
    }
    
    @Override
    public void add (Item item) {
        this.lista.add(item);
    }
    
    @Override
    public boolean isInBox (Item item) {
        return false;
    }
}
