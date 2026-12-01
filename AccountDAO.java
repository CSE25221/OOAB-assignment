package com.bank.dao;

import com.bank.db.DatabaseConnection;
import java.math.BigDecimal;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class AccountDAO {

    public record AccountRecord(
            int accountId,
            int customerId,
            String accountNumber,
            String accountType,
            BigDecimal balance
    ) {}

    public List<AccountRecord> findByCustomerId(int customerId) throws SQLException {
        String sql = """
                SELECT account_id, customer_id, account_number, account_type, balance
                FROM accounts
                WHERE customer_id = ?
                ORDER BY account_id
                """;

        List<AccountRecord> results = new ArrayList<>();
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, customerId);
            try (ResultSet rs = stmt.executeQuery()) {
                while (rs.next()) {
                    results.add(new AccountRecord(
                            rs.getInt("account_id"),
                            rs.getInt("customer_id"),
                            rs.getString("account_number"),
                            rs.getString("account_type"),
                            rs.getBigDecimal("balance")
                    ));
                }
            }
        }
        return results;
    }

    public BigDecimal getBalance(int accountId) throws SQLException {
        String sql = "SELECT balance FROM accounts WHERE account_id = ?";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, accountId);
            try (ResultSet rs = stmt.executeQuery()) {
                if (rs.next()) {
                    return rs.getBigDecimal("balance");
                }
            }
        }
        throw new SQLException("Account not found: " + accountId);
    }

    public boolean updateBalance(int accountId, BigDecimal newBalance) throws SQLException {
        String sql = "UPDATE accounts SET balance = ? WHERE account_id = ?";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setBigDecimal(1, newBalance);
            stmt.setInt(2, accountId);
            return stmt.executeUpdate() == 1;
        }
    }
}