package com.example.quora.models;

import jakarta.persistence.*;
import lombok.*;

import java.util.ArrayList;
import java.util.List;

@Entity
//@Table(name = "questions")
@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class Question extends BaseModel {

    private String title;

    private String body;

    @ManyToOne
    private User user;

    @OneToMany
    List<Topic> topics = new ArrayList<>();
}
