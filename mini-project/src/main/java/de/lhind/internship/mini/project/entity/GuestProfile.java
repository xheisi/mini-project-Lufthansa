package de.lhind.internship.mini.project.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.util.Date;

@Entity
@Table(name="guestProfile")
@Getter
@Setter
public class GuestProfile {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)

    private int id;
    private String address;
    private Date dateOfBirth;
    private String nationality;
    private String preferredLanguage;

    @OneToOne
    @JoinColumn(name="guest_id")
    private GuestProfile guestProfile;
}
