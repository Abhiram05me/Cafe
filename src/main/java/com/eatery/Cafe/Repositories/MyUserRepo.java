package com.eatery.Cafe.Repositories;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.EmptyResultDataAccessException;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.jdbc.support.GeneratedKeyHolder;
import org.springframework.jdbc.support.KeyHolder;
import org.springframework.stereotype.Repository;
// import org.springframework.transaction.annotation.Transactional;

import com.eatery.Cafe.Models.MyUser;
import org.springframework.jdbc.core.JdbcTemplate;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.Optional;


@Repository
public class MyUserRepo {

    @Autowired
    private JdbcTemplate jdbcTemplate;


    public Optional<MyUser> findByUsername(String username) {
        String sql = "SELECT * FROM my_user WHERE username = ?";
        try {
            MyUser user = jdbcTemplate.queryForObject(sql, USER_ROW_MAPPER,username);
            return Optional.of(user);
        } catch (EmptyResultDataAccessException e) {
            return Optional.empty(); // Return empty if no user found
        }
    }    


    // public int save(MyUser user) {
    //     String sql = "INSERT INTO my_user (username, password, roles) VALUES (?, ?, ?)";
    //     return jdbcTemplate.update(sql, user.getUsername(), user.getPassword(), user.getRoles());
    // }
    

    // @Transactional
    // public Long save(MyUser user) {
    //     String sql = "INSERT INTO my_user (username, password, roles) VALUES (?, ?, ?)";
    //     jdbcTemplate.update(sql, user.getUsername(), user.getPassword(), user.getRoles());
    //     // Assuming you retrieve the generated ID afterwards
    //     return jdbcTemplate.queryForObject("SELECT LAST_INSERT_ID()", Long.class); // Or adjust to your DB specifics
    // }

    // RowMapper to map ResultSet to MyUser object
    private static final RowMapper<MyUser> USER_ROW_MAPPER = new RowMapper<MyUser>() {
        @Override
        public MyUser mapRow(ResultSet rs, int rowNum) throws SQLException {
            MyUser user = new MyUser();
            user.setId(rs.getLong("id")); // Assuming the column name is 'id'
            user.setUsername(rs.getString("username")); // Assuming the column name is 'username'
            user.setPassword(rs.getString("password")); // Assuming the column name is 'password'
            user.setRoles(rs.getString("roles")); // Assuming the column name is 'roles'
            return user;
        }
    };

    // SQL query to insert user data
    private static final String INSERT_USER_SQL = "INSERT INTO my_user (username, password, roles) VALUES (?, ?, ?)";

    // Retrieve the generated userId after insertion
    public Long save(MyUser myUser) {
        KeyHolder keyHolder = new GeneratedKeyHolder();
        jdbcTemplate.update(connection -> {
            PreparedStatement ps = connection.prepareStatement(INSERT_USER_SQL, new String[] { "id" });
            ps.setString(1, myUser.getUsername());
            ps.setString(2, myUser.getPassword());
            ps.setString(3, myUser.getRoles());
            return ps;
        }, keyHolder);

        // Get the generated user ID
        return keyHolder.getKey().longValue();
    }
}
    