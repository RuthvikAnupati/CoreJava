package com.multithreading;

public class Demo1 extends Thread {

	public static void main(String[] args) {
		System.out.println(Thread.currentThread());

		Demo1 d1 = new Demo1();
		d1.start();

		for (int i = 0; i <= 10; i++) {
			System.out.println("main " + i);
		}
	}

//	void hello() {
//		for (int i = 0; i <= 10; i++) {
//			System.out.println("hello " + i);
//		}
//	}
	@Override
	public void run() {
		System.out.println(Thread.currentThread());
		for (int i = 0; i <= 10; i++) {
			System.out.println("hello " + i);
		}
	}
}
