package com.vcube.expensetracker.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.vcube.expensetracker.model.ExpenseTracker;
import com.vcube.expensetracker.service.ExpenseTrackerService;

@CrossOrigin(origins="http://localhost:3000")
@RestController
@RequestMapping("/expense")
//http://localhost:9999/expense
public class ExpenseController {

	@Autowired
	ExpenseTrackerService expenseTrackerService;
	
	@PostMapping("/create")
	ExpenseTracker createExpense(@RequestBody ExpenseTracker expenseTracker) {
		return expenseTrackerService.createExpense(expenseTracker);
	}
	
	@DeleteMapping("/delete/{expenseId}")
	String deleteExpense(@PathVariable long expenseId) {
		expenseTrackerService.deleteExpense(expenseId);
		return "Expense Id  " + expenseId + " deleted successfully";
	}
	
	@GetMapping("/getExpenses")
	List<ExpenseTracker> getExpenses(){
		return expenseTrackerService.getAllExpenses();
	}
	
	@GetMapping("/getExpense/{expenseId}")
	ExpenseTracker getExpense(@PathVariable long expenseId) {
		return expenseTrackerService.getExpense(expenseId);
	}
	
	@GetMapping("/getExpense/cat/{category}")
	List<ExpenseTracker> getExpense(@PathVariable String category){
		return expenseTrackerService.getExpense(category);
	}
	
	@PutMapping("/update/{expenseId}")
	ExpenseTracker updateExpense(@PathVariable long expenseId,@RequestBody ExpenseTracker expenseTracker) {
		return expenseTrackerService.updateExpense(expenseTracker, expenseId);
	}
}
