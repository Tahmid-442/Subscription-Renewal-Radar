package model;

import java.time.LocalDate;

public class BillingPlan {
    private final String provider;
    private final double cost;
    private final LocalDate startDate;

    public BillingPlan(String provider, double cost, LocalDate startDate) {
        this.provider = provider;
        this.cost = cost;
        this.startDate = startDate;
    }

    public String getProvider() { return provider; }
    public double getCost() { return cost; }
    public LocalDate getStartDate() { return startDate; }

    public LocalDate getNextRenewal() {
        return startDate.plusMonths(1);
    }

    public double getMonthlyCost() {
        return cost;
    }
}
