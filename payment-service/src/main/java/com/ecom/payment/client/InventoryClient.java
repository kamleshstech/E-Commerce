package com.ecom.payment.client;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;

@FeignClient(name = "inventory-service")
public interface InventoryClient {
	
	@PostMapping("/api/inventory/{orderId}/commit")
	public void commitInventory(@PathVariable String orderId);
	
	@PostMapping("/api/inventory/{orderId}/rollback")
	public void rollbackInventory(@PathVariable String orderId);
}
