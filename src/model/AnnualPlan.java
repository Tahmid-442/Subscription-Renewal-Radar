package model;

import java.time.LocalDate;

public class AnnualPlan extends BillingPlan {
    public AnnualPlan(String provider, double cost, LocalDate startDate) {
        super(provider, cost, startDate);
    }

    @Override
    public LocalDate getNextRenewal() {
        return getStartDate().plusYears(1);
    }

    @Override
    public double getMonthlyCost() {
        return getCost() / 12.0;
    }
}
