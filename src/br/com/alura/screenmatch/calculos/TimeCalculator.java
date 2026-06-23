package br.com.alura.screenmatch.calculos;

import br.com.alura.screenmatch.modelos.Title;

public class TimeCalculator {
    private int timeTotal = 0;

    public int getTimeTotal() {
        return this.timeTotal;
    }


//    public void includes(Movie m){
//        this.timeTotal +=m.getTotalMinutes();
//    }
//    public void includes(Series s){
//        this.timeTotal +=s.getTotalMinutes();
//    }
    public void includes (Title title){
        System.out.println("Adding total minutes in "+ title);
        this.timeTotal += title.getTotalMinutes();
    }
}
