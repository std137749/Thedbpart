/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package eap.thedbpart;

/**
 *
 * @author spongy
 */
public class Thedbpart {

    public static void main(String[] args) throws Exception {

            // Create database + tables (runs only once)
            DB.initSchema();

            CategoryDAO categoryDAO = new CategoryDAO();
            ArticleDAO articleDAO = new ArticleDAO();

            // ----- INSERT CATEGORY -----
            Category category = new Category(null, "Technology");
            categoryDAO.insert(category);
            System.out.println("Inserted category:");
            System.out.println(category);

            // ----- INSERT ARTICLE -----
            Article article = new Article(
                    null,
                    1001,
                    category.getId(),
                    "Derby + JDBC works!",
                    9
            );
            articleDAO.insert(article);
            System.out.println("Inserted article:");
            System.out.println(article);

            // ----- SELECT ONE -----
            System.out.println("\nSelect by ID:");
            System.out.println(categoryDAO.findById(category.getId()));
            System.out.println(articleDAO.findById(article.getId()));

            // ----- SELECT ALL -----
            System.out.println("\nAll categories:");
            categoryDAO.findAll().forEach(System.out::println);

            System.out.println("\nAll articles:");
            articleDAO.findAll().forEach(System.out::println);

            // ----- UPDATE -----
            category.setCategoryName("Technology Updated");
            categoryDAO.update(category);

            article.setComments("Updated comment");
            article.setScore(10);
            articleDAO.update(article);

            System.out.println("\nAfter update:");
            categoryDAO.findAll().forEach(System.out::println);
            articleDAO.findAll().forEach(System.out::println);

            // ----- DELETE -----
            articleDAO.delete(article.getId());
            categoryDAO.delete(category.getId());

            System.out.println("\nAfter delete:");
            categoryDAO.findAll().forEach(System.out::println);
            articleDAO.findAll().forEach(System.out::println);


    }
}
