package com.jt.jt_blogs.service;

import com.jt.jt_blogs.model.Blog;
import com.jt.jt_blogs.repository.BlogRepository;

import lombok.RequiredArgsConstructor;

import org.springframework.jdbc.core.BeanPropertyRowMapper;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class BlogService {
    private final JdbcTemplate jdbcTemplate;
    private final BlogRepository repository;
private static final String BLOGS_TABLE = "blogs";

public List<Blog> getBlogs() {
    List<Blog> existingBlogs = repository.findAll();
    return existingBlogs;
}
    // public List<Blog> getAllBlogs() {
    //     String query = "SELECT * FROM %s".formatted(BLOGS_TABLE);

        // int id = resultSet.getInt("id");
        // String heading = resultSet.getString("heading");
        // String description = resultSet.getString("description");

        // return new Blog(id, heading, description);
        // });

    //     return jdbcTemplate.query(query, new BeanPropertyRowMapper<>(Blog.class));
    // }

    public void createBlog(String heading, String description) {
    //     String query = "INSERT INTO %s (heading, description) VALUES(?, ?)".formatted(BLOGS_TABLE);
    //     jdbcTemplate.update(query, heading, description);
    // }
        Blog newblog = Blog.builder()
                .heading(heading)
                .description(description)
                .build();
        repository.save(newblog);
    }

    public void deleteBlogById(int id) {
       Blog toDeleBlog = getBlogById(id);
       repository.delete(toDeleBlog);
    }

    public Blog getBlogById(int id){
        // Optional<Blog> optBlog = repository.findById(id);
        Blog blog = repository.findById(id).orElseThrow();
        return blog;
    }

    // Removed duplicate getBlogById method (use repository-based getBlogById instead)

    public void updateBlog(Blog blog) {
        // int id = blog.getId();
        // String heading = blog.getHeading();
        // String description = blog.getDescription();
        // String query = "UPDATE %s SET heading = ?, description = ? WHERE id = ?".formatted(BLOGS_TABLE);
        // jdbcTemplate.update(query, blog.getHeading(), blog.getDescription(), blog.getId());
        repository.save(blog);
    }
}