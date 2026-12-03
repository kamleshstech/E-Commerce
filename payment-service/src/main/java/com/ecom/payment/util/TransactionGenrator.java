package com.ecom.payment.util;

import java.util.UUID;

public class TransactionGenrator {
	public static String generate() {
		return "txn-"+UUID.randomUUID();
	}
}
