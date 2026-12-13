package com.vcube.expensetracker.service;

import java.util.List;

import com.vcube.expensetracker.model.ExpenseTracker;

public interface ExpenseTrackerService {

//	create an expense
	public abstract ExpenseTracker createExpense(ExpenseTracker expenseTracker);
	
//	Read all the expenses
	public abstract List<ExpenseTracker> getAllExpenses();
	
//	Read the expense by ID
	public abstract ExpenseTracker getExpense(long expenseId);
	
//	Read the expense by category
	public abstract List<ExpenseTracker> getExpense(String category);
	
//	Update Expense
	public abstract ExpenseTracker updateExpense(ExpenseTracker expenseTracker,long expenseId);
	
//	Delete Expense
	public abstract void deleteExpense(long expenseId);
}
