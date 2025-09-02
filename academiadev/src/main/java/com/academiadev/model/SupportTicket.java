package com.academiadev.model;

import java.time.LocalDateTime;
import java.util.concurrent.atomic.AtomicLong;

public class SupportTicket {
    private static final AtomicLong SEQ = new AtomicLong(1);
    private final long id = SEQ.getAndIncrement();
    private final String userEmail;
    private final String title;
    private final String message;
    private final LocalDateTime createdAt = LocalDateTime.now();

    public SupportTicket(String userEmail, String title, String message) {
        this.userEmail = userEmail.toLowerCase();
        this.title = title;
        this.message = message;
    }

    public long getId() { return id; }
    public String getUserEmail() { return userEmail; }
    public String getTitle() { return title; }
    public String getMessage() { return message; }
    public LocalDateTime getCreatedAt() { return createdAt; }

    @Override public String toString() {
        return "Ticket{" + id + ", user='" + userEmail + '\'' + ", title='" + title + '\'' + ", createdAt=" + createdAt + '}';
    }
}