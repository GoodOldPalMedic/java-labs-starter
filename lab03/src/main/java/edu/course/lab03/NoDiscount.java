package edu.course.lab03;

public final class NoDiscount implements DiscountPolicy {

    @Override
    public double apply(double price) {
        validatePrice(price);
        return price;
    }

    private void validatePrice(double price) {
        if (!Double.isFinite(price) || price < 0) {
            throw new IllegalArgumentException("Price must be a finite non-negative number");
        }
    }
}
