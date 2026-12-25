package com.tracker;
import com.tracker.dao.ExpenseDAO;
import com.tracker.model.Expense;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.Scanner;
import java.util.Map;
public class Main {
	public static void main(String...args) {
		System.out.println("---------------------EXPENSE TRACKER-------------------------");
		Scanner sc=new Scanner(System.in);
		ExpenseDAO dao=new ExpenseDAO();
		while(true) {
			System.out.println("\n\n");
			System.out.println("Tasks");
			System.out.println("1. Add Expense ");
			System.out.println("2. View All Expenses");
			System.out.println("3. Delete Expense");
			System.out.println("4. Category-wise Summary");
			System.out.println("5. Exit");
			System.out.print("Please choose a number from the above options:");
			int choice=sc.nextInt();
			if(choice==5) break;
			System.out.println("\n\n");
			switch(choice) {
				case 1:
					System.out.print("Enter category id:");
					int catId=sc.nextInt();
					System.out.print("Enter amount:");
					BigDecimal amt=sc.nextBigDecimal();
					System.out.print("Enter Expense Date(YYYY-MM-DD):");
					LocalDate dt=LocalDate.parse(sc.next());
					System.out.print("Enter Optional Note:");
					sc.nextLine();
					String note=sc.nextLine();
					Expense sample=new Expense(catId,amt,dt,note);
					dao.addExpense(sample);
					break;
				case 2:
					System.out.printf("%-5s | %-12s | %-6s | %-12s | %-10s | %s%n","ID", "DATE", "CAT_ID", "CATEGORY", "AMOUNT", "NOTE");
						System.out.println("--------------------------------------------------------------------");
					List<Expense> all=dao.getAllExpenses();
					for(int i=0;i<all.size();i++) {
						System.out.println(all.get(i));
					}
					System.out.println("\n");
					break;
				case 3:
					System.out.print("Enter expense id to be deleted:");
					int deleteId=sc.nextInt();
					dao.deleteExpense(deleteId);
					System.out.println("Updated list of expenses:\n");
					System.out.printf("%-5s | %-12s | %-6s | %-12s | %-10s | %s%n","ID", "DATE", "CAT_ID", "CATEGORY", "AMOUNT", "NOTE");
						System.out.println("--------------------------------------------------------------------");
					List<Expense> updated=dao.getAllExpenses();
					for(int i=0;i<updated.size();i++) {
						System.out.println(updated.get(i));
					}
					System.out.println("\n\n");
					break;
				case 4:
					Map<String,BigDecimal> map=dao.getCategorySummary();
					System.out.println("----------Category Summary---------\n");
					for(Map.Entry<String,BigDecimal> e:map.entrySet()) {
						System.out.println(e.getKey()+" : ₹"+e.getValue());
					}
					System.out.println("----------------------------");
					System.out.println("\n\n");
					break;
				default:
					break;
			}	
		}
		sc.close();
	}
}

