package com.academiadev.model;

import java.util.Objects;

public class Student extends User {
    private SubscriptionPlan subscriptionPlan;

    public Student(String name, String email, SubscriptionPlan plan) {
        super(name, email);
        this.subscriptionPlan = Objects.requireNonNull(plan);
    }

    public SubscriptionPlan getSubscriptionPlan() { return subscriptionPlan; }
    public void setSubscriptionPlan(SubscriptionPlan subscriptionPlan) { this.subscriptionPlan = subscriptionPlan; }
}