package com.poll.pollservice.repository;

import com.poll.pollservice.model.PollQuestion;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.List;

@Repository
public class PollQuestionRepository {

    @Autowired
    private JdbcTemplate jdbcTemplate;

    private RowMapper<PollQuestion> rowMapper = new RowMapper<PollQuestion>() {
        @Override
        public PollQuestion mapRow(ResultSet rs, int rowNum) throws SQLException {
            PollQuestion question = new PollQuestion();
            question.setId(rs.getLong("id"));
            question.setQuestionTitle(rs.getString("question_title"));
            question.setOption1(rs.getString("option1"));
            question.setOption2(rs.getString("option2"));
            question.setOption3(rs.getString("option3"));
            question.setOption4(rs.getString("option4"));
            return question;
        }
    };

    public PollQuestion save(PollQuestion question) {
        if (question.getId() == null) {
            String sql = "INSERT INTO poll_questions (question_title, option1, option2, option3, option4) VALUES (?, ?, ?, ?, ?)";
            jdbcTemplate.update(sql, question.getQuestionTitle(), question.getOption1(),
                    question.getOption2(), question.getOption3(), question.getOption4());
            return question;
        } else {
            String sql = "UPDATE poll_questions SET question_title=?, option1=?, option2=?, option3=?, option4=? WHERE id=?";
            jdbcTemplate.update(sql, question.getQuestionTitle(), question.getOption1(),
                    question.getOption2(), question.getOption3(), question.getOption4(), question.getId());
            return question;
        }
    }

    public List<PollQuestion> findAll() {
        String sql = "SELECT * FROM poll_questions";
        return jdbcTemplate.query(sql, rowMapper);
    }

    public PollQuestion findById(Long id) {
        String sql = "SELECT * FROM poll_questions WHERE id = ?";
        List<PollQuestion> questions = jdbcTemplate.query(sql, rowMapper, id);
        return questions.isEmpty() ? null : questions.get(0);
    }

    public void deleteById(Long id) {
        String sql = "DELETE FROM poll_questions WHERE id = ?";
        jdbcTemplate.update(sql, id);
    }
}