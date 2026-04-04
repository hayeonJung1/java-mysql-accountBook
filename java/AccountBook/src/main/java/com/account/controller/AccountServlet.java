package com.account.controller;

import java.io.IOException;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import com.account.dao.AccountDAO;
import com.account.dao.AccountDTO;

@WebServlet("/account") // 브라우저에서 접근할 주소 이름입니다.
public class AccountServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;

    // 데이터를 서버로 보낼 때(저장할 때) 실행되는 메서드
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        // 1. 한글 깨짐 방지 설정
        request.setCharacterEncoding("UTF-8");

        // 2. HTML 폼에서 보낸 데이터 읽기
        String date = request.getParameter("date");
        String type = request.getParameter("type");
        String item = request.getParameter("item");
        int amount = Integer.parseInt(request.getParameter("amount"));

        // 3. 데이터를 DTO 바구니에 담기
        AccountDTO dto = new AccountDTO();
        dto.setTargetDate(date);
        dto.setType(type);
        dto.setItem(item);
        dto.setAmount(amount);

        // 4. DAO 일꾼을 시켜서 DB에 저장하기
        AccountDAO dao = new AccountDAO();
        int result = dao.insertAccount(dto);

        // 5. 결과 처리 (성공하면 메인 페이지로 이동)
        if (result > 0) {
            response.sendRedirect("index.html");
        } else {
            System.out.println("저장 실패!");
        }
    }
}