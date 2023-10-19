package MovieManage;

import java.util.ArrayList;
import java.util.List;

class Movie {
    private String title;
    private String director;
    private String mainActor;
    private String plotSummary;
    private int duration;
    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getDirector() {
        return director;
    }

    public void setDirector(String director) {
        this.director = director;
    }

    public String getMainActor() {
        return mainActor;
    }

    public void setMainActor(String mainActor) {
        this.mainActor = mainActor;
    }

    public String getPlotSummary() {
        return plotSummary;
    }

    public void setPlotSummary(String plotSummary) {
        this.plotSummary = plotSummary;
    }

    public int getDuration() {
        return duration;
    }

    public void setDuration(int duration) {
        this.duration = duration;
    }

    // Getters and setters

    @Override
    public String toString() {
        return "Title: " + title +
                "\nDirector: " + director +
                "\nMain Actor: " + mainActor +
                "\nPlot Summary: " + plotSummary +
                "\nDuration: " + duration + " minutes\n";
    }
    public Movie(String title, String director, String mainActor, String plotSummary, int duration) {
        this.title = title;
        this.director = director;
        this.mainActor = mainActor;
        this.plotSummary = plotSummary;
        this.duration = duration;
    }

}
