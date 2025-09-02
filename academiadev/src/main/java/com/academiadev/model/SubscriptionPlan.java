package com.academiadev.model;

public interface SubscriptionPlan {
    String name();
    // retorna o limite de matrículas ativas; Integer.MAX_VALUE = ilimitado
    int activeEnrollmentLimit();
}