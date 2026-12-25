package com.tracker.dao;
import com.tracker.db.DBConnection;
import com.tracker.model.Expense;
import java.util.ArrayList;
import java.math.BigDecimal;
import java.util.List;
import java.sql.*;
import java.util.Map;
import java.util.LinkedHashMap;
public class ExpenseDAO {
	public void addExpense(Expense expense) {
		String sql = "INSERT INTO expenses (category_id, amount, expense_date, note) VALUES (?, ?, ?, ?)";
		try(Connection con=DBConnection.getConnection();
		    PreparedStatement ps=con.prepareStatement(sql)) {
		    	ps.setInt(1,expense.getCategoryId());
		    	ps.setBigDecimal(2,expense.getAmount());
		    	ps.setDate(3,Date.valueOf(expense.getExpenseDate()));
		    	ps.setString(4,expense.getNote());
		    	int rows=ps.executeUpdate();
			if(rows>0) System.out.println("Successfully Inserted");
		}
		catch(SQLException se) {
			se.printStackTrace();	
		}
	}
	public List<Expense> getAllExpenses() {
		String sql="Select expense_id,category_id,category_name,amount,expense_date,note from categories join expenses using(category_id) order by expense_date desc";
		List<Expense> expenses=new ArrayList<>();
		try(Connection con=DBConnection.getConnection();
		    PreparedStatement ps=con.prepareStatement(sql)) {
		 	   ResultSet rs=ps.executeQuery();
		 	   while(rs.next()) {
		 	   	Expense e=new Expense(rs.getInt("expense_id"),rs.getInt("category_id"),rs.getString("category_name"),rs.getBigDecimal("amount"),rs.getDate("expense_date").toLocalDate(),rs.getString("note"));
		 	   	expenses.add(e);
		 	   }
		}
		catch(SQLException se) {
			se.printStackTrace();
		}
		return expenses;
	}
	public void deleteExpense(int expenseId) {
		String sql="Delete from expenses where expense_id=?";
		try(Connection con=DBConnection.getConnection();
		    PreparedStatement ps=con.prepareStatement(sql)) {
		 	ps.setInt(1,expenseId);
		 	int rows=ps.executeUpdate();
		 	if(rows>0) System.out.println("Deleted Successfully");   
		}
		catch(SQLException se) {
			se.printStackTrace();
		}
	}
	public Map<String,BigDecimal> getCategorySummary() {
		String sql="Select category_name,sum(amount) as total_sum from categories join expenses using(category_id) group by category_name order by sum(amount) desc";
		Map<String,BigDecimal> map=new LinkedHashMap<>();
		try(Connection con=DBConnection.getConnection();
		    PreparedStatement ps=con.prepareStatement(sql)) {
		 	ResultSet rs=ps.executeQuery();
		 	while(rs.next()) {
		 		map.put(rs.getString("category_name"),rs.getBigDecimal("total_sum"));
		 	}
		}
		catch(SQLException se) {
			se.printStackTrace();
		}
		return map;
	}	
}

