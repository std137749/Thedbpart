/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package eap.thedbpart;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.sql.Types;
import java.util.ArrayList;
import java.util.List;

public class ArticleDAO {

    // INSERT
    public Article insert(Article a) throws SQLException {
        String sql =
                "INSERT INTO articles (pageid, categoryid, comments, score) VALUES (?,?,?,?)";

        try (Connection con = DB.getConnection();
             PreparedStatement ps =
                     con.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {

            ps.setInt(1, a.getPageId());
            ps.setInt(2, a.getCategoryId());
            ps.setString(3, a.getComments());

            if (a.getScore() == null) {
                ps.setNull(4, Types.INTEGER);
            } else {
                ps.setInt(4, a.getScore());
            }

            ps.executeUpdate();

            try (ResultSet rs = ps.getGeneratedKeys()) {
                if (rs.next()) {
                    a.setId(rs.getInt(1));
                }
            }
            return a;
        }
    }

    // UPDATE
    public boolean update(Article a) throws SQLException {
        String sql =
                "UPDATE articles SET pageid=?, categoryid=?, comments=?, score=? WHERE id=?";

        try (Connection con = DB.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, a.getPageId());
            ps.setInt(2, a.getCategoryId());
            ps.setString(3, a.getComments());

            if (a.getScore() == null) {
                ps.setNull(4, Types.INTEGER);
            } else {
                ps.setInt(4, a.getScore());
            }

            ps.setInt(5, a.getId());
            return ps.executeUpdate() == 1;
        }
    }

    // DELETE
    public boolean delete(int id) throws SQLException {
        String sql = "DELETE FROM articles WHERE id=?";

        try (Connection con = DB.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, id);
            return ps.executeUpdate() == 1;
        }
    }

    // SELECT ONE
    public Article findById(int id) throws SQLException {
        String sql =
                "SELECT id, pageid, categoryid, comments, score FROM articles WHERE id=?";

        try (Connection con = DB.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, id);

            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return new Article(
                            rs.getInt("id"),
                            rs.getInt("pageid"),
                            rs.getInt("categoryid"),
                            rs.getString("comments"),
                            rs.getObject("score") == null ? null : rs.getInt("score")
                    );
                }
                return null;
            }
        }
    }

    // SELECT ALL
    public List<Article> findAll() throws SQLException {
        List<Article> list = new ArrayList<>();
        String sql =
                "SELECT id, pageid, categoryid, comments, score FROM articles ORDER BY id";

        try (Connection con = DB.getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                list.add(new Article(
                        rs.getInt("id"),
                        rs.getInt("pageid"),
                        rs.getInt("categoryid"),
                        rs.getString("comments"),
                        rs.getObject("score") == null ? null : rs.getInt("score")
                ));
            }
        }
        return list;
    }
}