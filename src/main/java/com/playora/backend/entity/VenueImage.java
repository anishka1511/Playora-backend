package com.playora.backend.entity;

import jakarta.persistence.*;

import java.time.LocalDateTime;


@Entity
@Table(name = "venue_images")
public class VenueImage {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name="id")
    private Long id;

    @ManyToOne
    @JoinColumn(name="venue_id", nullable = false)
    private Venue venue;


    @Column(name="image_url", nullable = false)
    private String imageUrl;

    @Column(name="public_id")
    private String publicId;

    @Column(name="is_primary")
    private Boolean isPrimary;

    @Column(name = "created_at", insertable = false, updatable = false)
    private LocalDateTime createdAt;



    public VenueImage(){

    }
    public VenueImage(String imageUrl, String publicId, Boolean isPrimary) {
        this.imageUrl = imageUrl;
        this.publicId = publicId;
        this.isPrimary = isPrimary;
    }


    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Venue getVenue() {
        return venue;
    }

    public void setVenue(Venue venue) {
        this.venue = venue;
    }

    public String getImageUrl() {
        return imageUrl;
    }

    public void setImageUrl(String imageUrl) {
        this.imageUrl = imageUrl;
    }

    public String getPublicId() {
        return publicId;
    }

    public void setPublicId(String publicId) {
        this.publicId = publicId;
    }

    public Boolean getPrimary() {
        return isPrimary;
    }

    public void setPrimary(Boolean primary) {
        isPrimary = primary;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }


}
