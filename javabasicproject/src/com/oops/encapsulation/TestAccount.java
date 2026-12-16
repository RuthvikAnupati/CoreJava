// Driver Class
package com.oops.encapsulation;

public class TestAccount {

	public static void main(String[] args) {
		Account a1 = new Account();
		a1.setaccNum(12345);
		a1.setBal(2324.0);
		a1.setName("Ruthvik");
		
		System.out.println(a1.getaccNum());
		System.out.println(a1.getBal());
		System.out.println(a1.getName());
	}

}
