package model;

public class Evaluation {

    private int alternativeId;
    private int criterionId;
    private double value;

    public Evaluation(int alternativeId, int criterionId, double value) {
        this.alternativeId = alternativeId;
        this.criterionId = criterionId;
        this.value = value;
    }

    public int getAlternativeId() {
        return alternativeId;
    }

    public int getCriterionId() {
        return criterionId;
    }

    public double getValue() {
        return value;
    }
}