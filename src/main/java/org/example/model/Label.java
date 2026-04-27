package org.example.model;

import jakarta.persistence.*;
import java.util.Objects;

@Entity
@Table(name = "labels")
public class Label {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private Long id;
    @Column(name = "post_id")
    private Long postId;
    @Column(name = "name")
    private String name;

    public Label() {
    }

    public Label(String name, Long postId) {
        this.name = name;
        this.postId = postId;
    }


    public Label(Long id, String name) {
        this.id = id;
        this.name = name;
    }

    public Label(Long id, String name, Long postId) {
        this.id = id;
        this.postId = postId;
        this.name = name;
    }


    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Long getPostId() {
        return postId;
    }

    public void setPostId(Long postId) {
        this.postId = postId;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        Label label = (Label) o;
        return Objects.equals(id, label.id) && Objects.equals(postId, label.postId) && Objects.equals(name, label.name);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id, postId, name);
    }

    @Override
    public String toString() {
        return "Label{" +
                "id=" + id +
                ", postId=" + postId +
                ", name='" + name + '\'' +
                '}';
    }
}
