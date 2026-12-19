package com.database.dao;

import com.database.model.CustomerDBModel;

public class RunnerClass {

	public static void main(String[] args) {
		CustomerDBModel customerdbmodel =CustomerDao.getCustomerinfo();
		System.out.println(customerdbmodel);
	}

}
