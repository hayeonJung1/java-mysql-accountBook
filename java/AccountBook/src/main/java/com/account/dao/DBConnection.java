package com.account.dao;

import java.sql.Connection;
import java.sql.DriverManager;

public class DBConnection {
    public static Connection getConnection() {
        Connection conn = null;
        
        // 1. 접속 정보 설정
        String url = "jdbc:mysql://localhost:3306/account_db?serverTimezone=UTC"; 
        String user = "root";      // MySQL 사용자 아이디 (기본은 root)
        String password = "admin"; // [중요] 본인의 MySQL 비밀번호를 적으세요!
        
        try {
            // 2. 드라이버 로딩 (MySQL과 대화할 수 있는 번역기를 불러옴)
            Class.forName("com.mysql.cj.jdbc.Driver");
            
            // 3. 실제 연결 생성
            conn = DriverManager.getConnection(url, user, password);
            System.out.println("DB 연결 성공!"); // 콘솔창 확인용
            
        } catch (Exception e) {
            System.out.println("DB 연결 실패...");
            e.printStackTrace();
        }
        
        return conn;
    }
}