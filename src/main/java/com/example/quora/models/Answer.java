package com.example.quora.models;

import jakarta.persistence.Entity;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToOne;
import lombok.*;

@Setter
@Getter
@Builder
@Entity
@NoArgsConstructor
@AllArgsConstructor
public class Answer extends BaseModel{

    private String text;

    @ManyToOne
    private Question question;

    @ManyToOne
    private User user;
}
