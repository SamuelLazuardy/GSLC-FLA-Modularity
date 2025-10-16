package main;

import nonfactory.NotificationService;

public class Main {
	
	public void nonfactoryTest() {
        NotificationService service = new NotificationService();
        service.sendNotification("EMAIL", "Welcome!");
        service.sendNotification("SMS", "Your code is 1234");	
	}
	
	public void factoryTest() {
        NotificationService service = new NotificationService();
        service.sendNotification("EMAIL", "Welcome!");
        service.sendNotification("PUSH", "System update available.");
	}
	
	public Main() {
		
		nonfactoryTest();
		factoryTest();
	}
	
	public static void main(String[] args) {
		new Main();
	}
}
