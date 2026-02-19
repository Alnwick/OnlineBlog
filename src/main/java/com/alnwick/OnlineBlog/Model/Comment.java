package com.alnwick.OnlineBlog.Model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDateTime;

@Getter @Setter
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(name = "comments")
public class Comment {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(length = 100)
    private String content;

    private LocalDateTime publicationDate;

    @ManyToOne
    @JoinColumn(name = "users_id")
    private UserBlog user;

    @ManyToOne
    @JoinColumn(name = "posts_id")
    private Post post;
}
