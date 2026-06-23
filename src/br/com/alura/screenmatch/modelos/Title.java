package br.com.alura.screenmatch.modelos;

public class Title {
    private String name;
    private int releaseDate;
    private boolean includedInPlan;
    private double sumOfRatings;
    private int totalRating;
    private int totalMinutes;

    public void setReleaseDate(int releaseDate) {
        this.releaseDate = releaseDate;
    }

    public int getTotalRating() {
        return totalRating;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }

    public boolean isIncludedInPlan() {
        return includedInPlan;
    }

    public double getSumOfRatings() {
        return sumOfRatings;
    }

    public int getTotalMinutes() {
        return totalMinutes;
    }

    public int getReleaseDate() {
        return releaseDate;
    }

    public void setIncludedInPlan(boolean includedInPlan) {
        this.includedInPlan = includedInPlan;
    }

    public void setTotalMinutes(int totalMinutes) {
        this.totalMinutes = totalMinutes;
    }

    public void exhibitsTechnicalFile() {
        System.out.println("Name of the movie:" + name);
        System.out.println("The movie was released:" + releaseDate);
    }

    public void rates(double score) {
        sumOfRatings += score;
        totalRating++;
    }

    public double catchAverage() {
        return sumOfRatings / totalRating;
    }


}

