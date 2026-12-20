package service;

import model.BillingPlan;
import java.util.ArrayList;
import java.util.List;

public class RadarService {
    private final List<BillingPlan> plans = new ArrayList<>();

    public void add(BillingPlan plan) {
        plans.add(plan);
    }

    public List<BillingPlan> getAll() {
        return plans;
    }

    public double monthlyBurn() {
        double total = 0;
        for (BillingPlan plan : plans) {
            total += plan.getMonthlyCost();
        }
        return total;
    }
}
