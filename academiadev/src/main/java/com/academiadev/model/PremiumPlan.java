package com.academiadev.model;

public class PremiumPlan implements SubscriptionPlan {
    @Override public String name() { return "PREMIUM"; }
    @Override public int activeEnrollmentLimit() { return Integer.MAX_VALUE; }
    @Override public String toString() { return name(); }
}