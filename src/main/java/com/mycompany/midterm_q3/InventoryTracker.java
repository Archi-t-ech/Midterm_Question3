/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.midterm_q3;

/**
 *
 * @author archit
 */
public class InventoryTracker {
     private String productId;

    public InventoryTracker(String productId) {
        this.productId = productId;
    }

    // Getter for product ID
    public String getProductId() {
        return productId;
    }
    
    public boolean checkStockLevel(int currentStock, int minThreshold) {
    return currentStock > minThreshold;
}

    public void alertLowStock(int currentStock, int minThreshold) {
    if (currentStock <= minThreshold) {
        System.out.println("Alert: Low stock for " + productId);
    }
}

}
