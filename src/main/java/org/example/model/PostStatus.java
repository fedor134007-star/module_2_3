package org.example.model;

//PostStatus (enum ACTIVE, UNDER_REVIEW, DELETED)
public enum PostStatus {
    ACTIVE(1), UNDER_REVIEW(2), DELETED(3);


    private final int id;

    private PostStatus(int id) {
        this.id = id;
    }

    public int getId() {
        return id;
    }

    public static PostStatus getStatus(int status) {
        return switch (status) {
            case 1 -> ACTIVE;
            case 2 -> UNDER_REVIEW;
            case 3 -> DELETED;
            default -> null;
        };
    }

    public static int getIdByStatus(PostStatus status) {
        return status.getId();
    }
}
