package com.poll.userservice.repository;

import com.poll.userservice.model.User;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.time.LocalDate;
import java.util.List;

@Repository
public class UserRepository {

    @Autowired
    private JdbcTemplate jdbcTemplate;

    private RowMapper<User> rowMapper = new RowMapper<User>() {
        @Override
        public User mapRow(ResultSet rs, int rowNum) throws SQLException {
            User user = new User();
            user.setId(rs.getLong("id"));
            user.setFirstName(rs.getString("first_name"));
            user.setLastName(rs.getString("last_name"));
            user.setEmail(rs.getString("email"));
            user.setAge(rs.getInt("age"));
            user.setAddress(rs.getString("address"));
            user.setJoiningDate(rs.getObject("joining_date", LocalDate.class));
            return user;
        }
    };

    public User save(User user) {
        if (user.getId() == null) {
            String sql = "INSERT INTO users (first_name, last_name, email, age, address, joining_date) VALUES (?, ?, ?, ?, ?, ?)";
            jdbcTemplate.update(sql, user.getFirstName(), user.getLastName(), user.getEmail(),
                    user.getAge(), user.getAddress(), user.getJoiningDate());
            return user;
        } else {
            String sql = "UPDATE users SET first_name=?, last_name=?, email=?, age=?, address=?, joining_date=? WHERE id=?";
            jdbcTemplate.update(sql, user.getFirstName(), user.getLastName(), user.getEmail(),
                    user.getAge(), user.getAddress(), user.getJoiningDate(), user.getId());
            return user;
        }
    }

    public List<User> findAll() {
        String sql = "SELECT * FROM users";
        return jdbcTemplate.query(sql, rowMapper);
    }

    public User findById(Long id) {
        String sql = "SELECT * FROM users WHERE id = ?";
        List<User> users = jdbcTemplate.query(sql, rowMapper, id);
        return users.isEmpty() ? null : users.get(0);
    }

    public void deleteById(Long id) {
        String sql = "DELETE FROM users WHERE id = ?";
        jdbcTemplate.update(sql, id);
    }
}