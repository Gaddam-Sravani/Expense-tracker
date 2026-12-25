package com.tracker.model;
import java.math.BigDecimal;
import java.time.LocalDate;
public class Expense {
	private int expenseId;
	private int categoryId;
	private BigDecimal amount;
	private LocalDate expenseDate;
	private String note;
	private String categoryName;
	public Expense(int categoryId, BigDecimal amount, LocalDate expenseDate, String note) {
		this.categoryId=categoryId;
		this.amount=amount;
		this.expenseDate=expenseDate;
		this.note=note;
	}
	public Expense() {
	
	}
	public Expense(int expenseId, int categoryId, String categoryName, BigDecimal amount, LocalDate expenseDate, String note) {
		this.categoryId=categoryId;
		this.categoryName=categoryName;
		this.expenseId=expenseId;
		this.amount=amount;
		this.expenseDate=expenseDate;
		this.note=note;
	}
	public int getExpenseId() {
		return expenseId;
	}
	public int getCategoryId() {
		return categoryId;
	}
	public String getCategoryName() {
		return categoryName;
	}
	public String getNote() {
		return note;
	}
	public BigDecimal getAmount() {
		return amount;
	}
	public LocalDate getExpenseDate() {
		return expenseDate;
	}
	@Override
	public String toString() {
	    String catName = (categoryName != null) ? categoryName : "-";
	    return String.format("%-5d | %-12s | %-6d | %-12s | %-10s | %s",
		    expenseId, expenseDate, categoryId, catName, amount, note);
	}

}
