package br.com.infnet.ex03.original;

public class Calculadora {
    public double calculatePrice(double basePrice, int customerType, boolean holiday) {
        double discount = 0;
        if (customerType == 1) discount = 0.1;
        else if (customerType == 2) discount = 0.15;
        if (holiday) discount += 0.05;
        return basePrice * (1 - discount);
    }
}
