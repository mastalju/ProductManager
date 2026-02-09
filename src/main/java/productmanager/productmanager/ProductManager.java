/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package productmanager.productmanager;

/**
 *
 * @author julian mastalerz
 */
public class ProductManager {

    public static void main(String[] args) {
        System.out.println("Hello World!");
    }
    // Takes 2 arguements original price and discount and calculates the discount price
    public double calculateDiscount(double originalPrice, double discountPercent) {
        return originalPrice * (1 - discountPercent / 100);
    }
}
