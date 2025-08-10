package com.eatery.Cafe.Repositories;

import com.eatery.Cafe.Models.Owner;
import com.eatery.Cafe.Models.OwnerPhone;
import com.eatery.Cafe.Mappers.OwnerRowMapper;

import org.springframework.beans.factory.annotation.Autowired;
// import org.springframework.dao.EmptyResultDataAccessException;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.support.GeneratedKeyHolder;
import org.springframework.jdbc.support.KeyHolder;
import org.springframework.stereotype.Repository;

import java.sql.PreparedStatement;
import java.util.List;
import java.util.Optional;

@Repository
public class OwnerRepo {

    @Autowired
    private JdbcTemplate jdbcTemplate;

    public List<Owner> findAll() {
        String sql = "SELECT * FROM owner";
        return jdbcTemplate.query(sql, new OwnerRowMapper());
    }

    public Optional<Owner> findById(Long ownerId) {
        String sql = "SELECT * FROM owner WHERE ownerId = ?";
        try {
            Owner owner = jdbcTemplate.queryForObject(sql, new OwnerRowMapper(), ownerId);
            return Optional.ofNullable(owner);
        } catch (Exception e) {
            return Optional.empty();
        }
    }

    public Long save(Owner owner) {
        if (owner.getOwnerId() == null) {
            String sql = "INSERT INTO owner (name, city, partnership, state, userId, owneremail) VALUES (?, ?, ?, ?, ?, ?)";
            KeyHolder keyHolder = new GeneratedKeyHolder();

            jdbcTemplate.update(connection -> {
                PreparedStatement ps = connection.prepareStatement(sql, new String[]{"ownerId"});
                ps.setString(1, owner.getName());
                ps.setString(2, owner.getCity());
                ps.setString(3, owner.getPartnership());
                ps.setString(4, owner.getState());
                ps.setLong(5, owner.getUserId());
                ps.setString(6, owner.getEmail());
                return ps;
            }, keyHolder);

            owner.setOwnerId(keyHolder.getKey().longValue());
            return owner.getOwnerId();
        } else {
            String sql = "UPDATE owner SET name = ?, city = ?, partnership = ?, state = ?, userId = ?, email = ? WHERE ownerId = ?";
            jdbcTemplate.update(sql, owner.getName(), owner.getCity(), owner.getPartnership(),
                    owner.getState(), owner.getUserId(), owner.getEmail(), owner.getOwnerId());
            return owner.getOwnerId();
        }
    }

    public void deleteById(Long ownerId) {
        String sql = "DELETE FROM owner WHERE ownerId = ?";
        jdbcTemplate.update(sql, ownerId);
    }

    public void savePhone(OwnerPhone ownerPhone) {
        String sql = "INSERT INTO OwnerPhone (ownerId, phone) VALUES (?, ?)";
        jdbcTemplate.update(sql, ownerPhone.getOwnerId(), ownerPhone.getOwnerPhone());
    }

    public List<String> getPhonesByOwnerId(Long ownerId) {
        String sql = "SELECT phone FROM ownerphone WHERE ownerId = ?";
        return jdbcTemplate.queryForList(sql, String.class, ownerId);
    }

    public Owner findByUserId(Long userId) {
        String sql = "SELECT * FROM Owner WHERE userId = ?";
        
        return jdbcTemplate.queryForObject(sql, new OwnerRowMapper(), userId);
        
    }
}
