package de.lhind.internship.mini.project.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

@Entity
@Table(name="room")
@Getter
@Setter
public class Room {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)

    private int id;
    private int roomNumber;

    @Enumerated(EnumType.STRING)
    private RoomType roomType = RoomType.STANDARD;

    private int capacity;
    private double pricePerNight;

    @Enumerated(EnumType.STRING)
    private RoomStatus status = RoomStatus.AVAILABLE;

    @ManyToOne
    @JoinColumn(name = "hotel_id", nullable = false)
    private Hotel hotel;

}
