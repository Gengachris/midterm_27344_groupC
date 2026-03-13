package com.ngtrustLtd.ngtrustBackend.model;

import jakarta.persistence.*;

@Entity
@Table(name = "locations")
public class Location {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "location_id")
    private Long id;

    @Column(name = "location_name", nullable = false)
    private String name;

    @Column(name = "location_code")
    private String code;

    @Convert(converter = LocationTypeConverter.class)
    @Column(name = "location_type")
    private LocationType type;

    @ManyToOne
    @JoinColumn(name = "parent_location_id")
    private Location parentLocation;

    public Long getId() {
        return this.id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getName() {
        return this.name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getCode() {
        return this.code;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public LocationType getType() {
        return this.type;
    }

    public void setType(LocationType type) {
        this.type = type;
    }

    public Location getParentLocation() {
        return this.parentLocation;
    }

    public void setParentLocation(Location parentLocation) {
        this.parentLocation = parentLocation;
    }

}
