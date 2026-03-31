package com.movieverse.model;

import jakarta.persistence.*;
import org.hibernate.annotations.CreationTimestamp;
import java.time.LocalDateTime;

@Entity
@Table(name = "review_reactions", uniqueConstraints = @UniqueConstraint(columnNames = {"user_id", "review_id"}))
public class ReviewReaction {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "user_id", nullable = false)
    private User user;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "review_id", nullable = false)
    private Review review;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private ReactionType type;

    @CreationTimestamp
    @Column(name = "created_at", updatable = false)
    private LocalDateTime createdAt;

    public enum ReactionType { LIKE, DISLIKE }

    // Constructors
    public ReviewReaction() {}

    public ReviewReaction(Long id, User user, Review review, ReactionType type, LocalDateTime createdAt) {
        this.id = id;
        this.user = user;
        this.review = review;
        this.type = type;
        this.createdAt = createdAt;
    }

    // Getters
    public Long getId() { return id; }
    public User getUser() { return user; }
    public Review getReview() { return review; }
    public ReactionType getType() { return type; }
    public LocalDateTime getCreatedAt() { return createdAt; }

    // Setters
    public void setId(Long id) { this.id = id; }
    public void setUser(User user) { this.user = user; }
    public void setReview(Review review) { this.review = review; }
    public void setType(ReactionType type) { this.type = type; }
    public void setCreatedAt(LocalDateTime createdAt) { this.createdAt = createdAt; }
}
