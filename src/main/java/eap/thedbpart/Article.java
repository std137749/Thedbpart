/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package eap.thedbpart;

/**
 *
 * @author spongy
 */
public class Article {
    private Integer id;
    private int pageId;
    private int categoryId;
    private String comments;
    private Integer score;

    public Article() {}

    public Article(Integer id, int pageId, int categoryId, String comments, Integer score) {
        this.id = id;
        this.pageId = pageId;
        this.categoryId = categoryId;
        this.comments = comments;
        this.score = score;
    }

    public Integer getId() { return id; }
    public void setId(Integer id) { this.id = id; }

    public int getPageId() { return pageId; }
    public void setPageId(int pageId) { this.pageId = pageId; }

    public int getCategoryId() { return categoryId; }
    public void setCategoryId(int categoryId) { this.categoryId = categoryId; }

    public String getComments() { return comments; }
    public void setComments(String comments) { this.comments = comments; }

    public Integer getScore() { return score; }
    public void setScore(Integer score) { this.score = score; }

    @Override
    public String toString() {
        return "Article{id=" + id +
               ", pageId=" + pageId +
               ", categoryId=" + categoryId +
               ", comments='" + comments + '\'' +
               ", score=" + score + '}';
    }
}