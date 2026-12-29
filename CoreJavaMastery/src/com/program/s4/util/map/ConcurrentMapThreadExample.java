package com.program.s4.util.map;

import java.util.concurrent.ConcurrentHashMap;

public class ConcurrentMapThreadExample {

	// Instance-level field (not static) for clean OOP design
	private final ConcurrentHashMap<Integer, ConcurrentHashMap<String, Integer>> shoppingCart = new ConcurrentHashMap<>();

	public static void main(String[] args) {
		ConcurrentMapThreadExample store = new ConcurrentMapThreadExample();
		/*
		 * 1. computeIfAbsent() creates a customer's cart safely if it doesn't exist. 2.
		 * merge() safely increases the quantity for a product. 3. join() waits until
		 * both threads finish.
		 */

		// Thread 1 updates customer 101
		Thread t1 = new Thread(() -> {
			store.addProduct(101, "iPhone");
			store.addProduct(101, "iPhone");
			store.addProduct(101, "Laptop");
		});

		// Thread 2 updates customer 102 AND concurrently updates customer 101
		Thread t2 = new Thread(() -> {
			store.addProduct(102, "Headphones");
			store.addProduct(102, "Headphones");
			store.addProduct(102, "Mouse");
			store.addProduct(101, "iPhone"); // Concurrent write to same cart
		});

		t1.start();
		t2.start();

		try {
			t1.join();
			t2.join();
		} catch (InterruptedException e) {
			Thread.currentThread().interrupt();
		}

		System.out.println("\nFinal Shopping Cart:");
		System.out.println(store.shoppingCart);
	}

	public void addProduct(int customerId, String productName) {
		// 1. Safely creates the inner map if customerId doesn't exist yet
		ConcurrentHashMap<String, Integer> cart = shoppingCart.computeIfAbsent(customerId,
				id -> new ConcurrentHashMap<>());

		// 2. Atomically inserts 1 or sums with the existing quantity
		cart.merge(productName, 1, Integer::sum);
	}

}
