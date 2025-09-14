package service;

import model.Food;
import model.Discountable;

public class ShoppingCart {
    private Food[] products;

    public ShoppingCart(Food[] products) {
        this.products = products;
    }

    public double getTotalWithoutDiscount() { // 1.Общая сумма без скидки
        double sum = 0;
        for (int i = 0; i < products.length; i++) {
            Food product = products[i];
            sum = sum + (product.getAmount() * product.getPrice());
        }
        return sum;
    }

    public double getTotalWithDiscount() { // 2. Общая сумма со скидкой
        double sum = 0;
        for (int i = 0; i < products.length; i++) {
            Food product = products[i];

            double discount = ((Discountable) product).getDiscount();
            double discountedPrice = product.getPrice() - (product.getPrice() * discount / 100);

            sum = sum + (product.getAmount() * discountedPrice);
        }
        return sum;

    }

    public double getVegetarianTotalWithoutDiscount() { // 3. Сумма всех вег.продуктов без скидки
        double sum = 0;
        for (int i = 0; i < products.length; i++) {
            Food product = products[i];

            if (product.isVegetarian()) {
                sum = sum + (product.getAmount() * product.getPrice());
            }
        }
            return sum;
        }

    }



