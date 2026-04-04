package com.account.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;    
import java.util.ArrayList;  
import java.util.List;      

public class AccountDAO {

    // [기능 1] 가계부 내역 저장 (Create)
    public int insertAccount(AccountDTO dto) {
        String sql = "INSERT INTO account_book (target_date, type, item, amount) VALUES (?, ?, ?, ?)";
        int result = 0;

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            // ? 자리에 DTO에 담긴 데이터를 순서대로 채워넣음
            pstmt.setString(1, dto.getTargetDate());
            pstmt.setString(2, dto.getType());
            pstmt.setString(3, dto.getItem());
            pstmt.setInt(4, dto.getAmount());
            
            result = pstmt.executeUpdate(); // 실행 성공하면 1, 실패하면 0 반환
            System.out.println("데이터 저장 완료!");
            
        } catch (Exception e) {
            e.printStackTrace();
        }
        return result;
    }
    
 // [기능 2] 전체 내역 가져오기 (Read)
    public List<AccountDTO> getAllList() {
        List<AccountDTO> list = new ArrayList<>();
        String sql = "SELECT * FROM account_book ORDER BY target_date DESC";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql);
             ResultSet rs = pstmt.executeQuery()) {

            while (rs.next()) {
                AccountDTO dto = new AccountDTO();
                dto.setId(rs.getInt("id"));
                dto.setTargetDate(rs.getString("target_date"));
                dto.setType(rs.getString("type"));
                dto.setItem(rs.getString("item"));
                dto.setAmount(rs.getInt("amount"));
                list.add(dto);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return list;
    }
}