package com.academiadev.model;

public class BasicPlan implements SubscriptionPlan {
    @Override public String name() { return "BASIC"; }
    @Override public int activeEnrollmentLimit() { return 3; }
    @Override public String toString() { return name(); }
}