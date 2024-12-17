package com.paya.EncouragementService.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.UUID;

@Entity
@Table(name = "rank_level_data")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class RankLevelEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    @Column(name = "id", nullable = false, columnDefinition = "uniqueidentifier")
    private UUID id;


    @Column(name = "rank", nullable = false)
    private Integer rank; // رتبه

    @Column(name = "degree", nullable = false)
    private Integer degree; // درجه

    @Column(name = "job_level", nullable = false, length = 50)
    private String jobLevel; // سطح شغلی

    @Column(name = "field_number", nullable = false)
    private Integer fieldNumber; // رشته

    // سازنده بدون ID
    public RankLevelEntity(Integer rank, Integer degree, String jobLevel, Integer fieldNumber) {
        this.rank = rank;
        this.degree = degree;
        this.jobLevel = jobLevel;
        this.fieldNumber = fieldNumber;
    }
}
