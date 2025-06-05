package ETL.model;


import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import java.time.LocalDateTime;
import java.util.Objects;

@JsonIgnoreProperties(ignoreUnknown = true)
public class Post {

    private int userId;
    private int id;
    private String title;
    private String body;


    private String category;
    private LocalDateTime extractionDate;
    private boolean isLongPost;
    private String titleUpper;
    private String bodyTruncated;


    public Post() {}

    public Post(int userId, int id, String title, String body) {
        this.userId = userId;
        this.id = id;
        this.title = title;
        this.body = body;
    }


    public int getUserId() { return userId; }
    public void setUserId(int userId) { this.userId = userId; }

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }

    public String getBody() { return body; }
    public void setBody(String body) { this.body = body; }

    public String getCategory() { return category; }
    public void setCategory(String category) { this.category = category; }

    public LocalDateTime getExtractionDate() { return extractionDate; }
    public void setExtractionDate(LocalDateTime extractionDate) {
        this.extractionDate = extractionDate;
    }

    public boolean isLongPost() { return isLongPost; }
    public void setLongPost(boolean longPost) { isLongPost = longPost; }

    public String getTitleUpper() { return titleUpper; }
    public void setTitleUpper(String titleUpper) { this.titleUpper = titleUpper; }

    public String getBodyTruncated() { return bodyTruncated; }
    public void setBodyTruncated(String bodyTruncated) {
        this.bodyTruncated = bodyTruncated;
    }


    public boolean isValid() {
        return id > 0 && userId > 0 &&
                title != null && !title.trim().isEmpty() &&
                body != null && !body.trim().isEmpty();
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Post post = (Post) o;
        return id == post.id && userId == post.userId;
    }

    @Override
    public int hashCode() {
        return Objects.hash(id, userId);
    }

    @Override
    public String toString() {
        return "Post{" +
                "id=" + id +
                ", userId=" + userId +
                ", title='" + (title != null ? title.substring(0, Math.min(title.length(), 30)) + "..." : "null") + '\'' +
                ", category='" + category + '\'' +
                ", isLongPost=" + isLongPost +
                '}';
    }
}
