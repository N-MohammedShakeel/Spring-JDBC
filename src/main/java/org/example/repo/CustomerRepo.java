package org.example.repo;

import org.example.model.Customer;
import org.springframework.jdbc.core.JdbcTemplate;

import java.util.List;

public class CustomerRepo {

    private JdbcTemplate jdbcTemplate;

    public void setJdbcTemplate(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    public int save(Customer customer) {
        String sql = "insert into customer(id, accno, name, balance) values(?, ?, ?, ?)";

        return jdbcTemplate.update(
                sql,
                customer.getId(),
                customer.getAcc_no(),
                customer.getName(),
                customer.getBalance()
        );
    }

    public Customer findByAccNo(int accNo) {
        String sql = "select * from customer where accno = ?";

        try {
            return jdbcTemplate.queryForObject(
                    sql,
                    (rs, rowNum) -> {
                        Customer customer = new Customer();
                        customer.setId(rs.getInt("id"));
                        customer.setAcc_no(rs.getInt("accno"));
                        customer.setName(rs.getString("name"));
                        customer.setBalance(rs.getDouble("balance"));
                        return customer;
                    },
                    accNo
            );
        } catch (Exception e) {
            return null;
        }
    }

    public void updateBalance(int accNo, double balance) {
        String sql = "update customer set balance = ? where accno = ?";
        jdbcTemplate.update(sql, balance, accNo);
    }

    public List<Customer> findAll() {
        String sql = "select * from customer";
        return jdbcTemplate.query(sql, (rs, rowNum) -> {
            Customer customer = new Customer();
            customer.setId(rs.getInt("id"));
            customer.setAcc_no(rs.getInt("accno"));
            customer.setName(rs.getString("name"));
            customer.setBalance(rs.getDouble("balance"));
            return customer;
        });
    }
}