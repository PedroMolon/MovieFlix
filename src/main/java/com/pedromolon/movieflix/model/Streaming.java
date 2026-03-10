package com.pedromolon.movieflix.model;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "tb_streaming")
@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
@Builder
public class Streaming {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String name;

}
