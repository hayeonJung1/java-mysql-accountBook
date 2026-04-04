package com.account.dao;

public class AccountDTO {
	// private 변수 : 데이터 보호
    private int id;
    private String targetDate;
    private String type;
    private String item;
    private int amount;

    // 기본 생성자
    public AccountDTO() {}

    // Getter와 Setter
    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public String getTargetDate() { return targetDate; }
    public void setTargetDate(String targetDate) { this.targetDate = targetDate; }

    public String getType() { return type; }
    public void setType(String type) { this.type = type; }

    public String getItem() { return item; }
    public void setItem(String item) { this.item = item; }

    public int getAmount() { return amount; }
    public void setAmount(int amount) { this.amount = amount; }
}