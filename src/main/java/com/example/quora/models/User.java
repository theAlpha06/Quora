package com.example.quora.models;
import com.example.quora.models.BaseModel;
import jakarta.persistence.*;
import lombok.*;

@Getter
@Setter
//@Table(name = "users")
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Entity
public class User extends BaseModel {

    private String username;

    private String email;

    private String bio;
}
