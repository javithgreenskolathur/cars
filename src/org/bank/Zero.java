package org.bank;


class A extends Thread{
	
	public void run() {
		for (int i = 0; i < 10; i++) {
			System.out.println("Harish");
			try {
				Thread.sleep(5);
			} catch (InterruptedException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
		}

	}
}
class B extends Thread{
	
	public void run() {
		for (int i = 0; i < 10; i++) {
			System.out.println("Kumar");
			try {
				Thread.sleep(5);
			} catch (InterruptedException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
		}
	}
}
public class Zero {
	public static void main(String[] args) {
		A a = new A();
		a.setPriority(5);
		a.start();
		
		
		
		B b = new B();
		b.setPriority(2);
		b.start();
	
	}
}
