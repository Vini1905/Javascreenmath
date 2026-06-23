package br.com.alura.screenmatch.calculos;

public class RecommendationFilter {
    private String recommendation;

    public void filters(Classification classification){
        if(classification.getClassification()>=4){
            System.out.println("Most watched at the moment");
        }
        else if(classification.getClassification()>=2){
            System.out.println("Pretty Well received");
        }
        else{
            System.out.println("Put on your watch list!");
    }
    }
}
