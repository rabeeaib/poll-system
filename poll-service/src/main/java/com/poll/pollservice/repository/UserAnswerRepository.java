package com.poll.pollservice.repository;

import com.poll.pollservice.model.UserAnswer;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.List;

@Repository
public class UserAnswerRepository {

    @Autowired
    private JdbcTemplate jdbcTemplate;

    private RowMapper<UserAnswer> rowMapper = new RowMapper<UserAnswer>() {
        @Override
        public UserAnswer mapRow(ResultSet rs, int rowNum) throws SQLException {
            UserAnswer answer = new UserAnswer();
            answer.setId(rs.getLong("id"));
            answer.setUserId(rs.getLong("user_id"));
            answer.setQuestionId(rs.getLong("question_id"));
            answer.setSelectedOption(rs.getInt("selected_option"));
            return answer;
        }
    };

    public UserAnswer save(UserAnswer answer) {
        String sql = "INSERT INTO user_answers (user_id, question_id, selected_option) VALUES (?, ?, ?)";
        jdbcTemplate.update(sql, answer.getUserId(), answer.getQuestionId(), answer.getSelectedOption());
        return answer;
    }

    public List<UserAnswer> findByUserId(Long userId) {
        String sql = "SELECT * FROM user_answers WHERE user_id = ?";
        return jdbcTemplate.query(sql, rowMapper, userId);
    }

    public List<UserAnswer> findByQuestionId(Long questionId) {
        String sql = "SELECT * FROM user_answers WHERE question_id = ?";
        return jdbcTemplate.query(sql, rowMapper, questionId);
    }

    public long countByQuestionId(Long questionId) {
        String sql = "SELECT COUNT(*) FROM user_answers WHERE question_id = ?";
        return jdbcTemplate.queryForObject(sql, Long.class, questionId);
    }

    public long countByQuestionIdAndSelectedOption(Long questionId, Integer selectedOption) {
        String sql = "SELECT COUNT(*) FROM user_answers WHERE question_id = ? AND selected_option = ?";
        return jdbcTemplate.queryForObject(sql, Long.class, questionId, selectedOption);
    }

    public void deleteByQuestionId(Long questionId) {
        String sql = "DELETE FROM user_answers WHERE question_id = ?";
        jdbcTemplate.update(sql, questionId);
    }
}