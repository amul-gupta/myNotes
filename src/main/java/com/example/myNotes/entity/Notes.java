package com.example.myNotes.entity;

import lombok.*;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;
import java.util.Date;


@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
@Document(collection = "notes")
public class Notes {

    @Id
    private String id;

    @NonNull
    private String title;

    private String content;

    private Date date;

}
