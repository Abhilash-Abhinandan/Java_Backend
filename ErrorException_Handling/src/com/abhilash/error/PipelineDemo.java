package com.abhilash.error;

import java.io.IOException;

// Custom exception -> InvalidPriceException
class InvalidPriceException extends RuntimeException {
    public InvalidPriceException(String message, Throwable cause) {
        super(message, cause);
    }
}

// Custom exception -> OrderRepositoryException
class OrderRepositoryException extends RuntimeException {
    public OrderRepositoryException(String message, Throwable cause) {
        super(message, cause);
    }
}

// Custom exception -> OrderProcessingExceptoion
class OrderProcessingException extends RuntimeException {
    public OrderProcessingException(String message, Throwable cause) {
        super(message, cause);
    }
}

class PriceParser0 {
    public double parse(String raw) {
        try {
            return Double.parseDouble(raw);
        } catch (NumberFormatException e) {
            throw new InvalidPriceException("Failed to parse price: " + raw, e);
        }
    }
}

class OrderRepository00 {
    public String load(String orderId) {
        try {
            return readFromDisk(orderId);
        } catch (IOException e) {
            throw new OrderRepositoryException(
                    "Could not load order " + orderId, e);
        }
    }

    private String readFromDisk(String orderId) throws IOException {
        throw new IOException("disk read failed");
    }
}

class OrderService0 {
    private final PriceParser0 parser = new PriceParser0();
    private final OrderRepository00 repo = new OrderRepository00();

    public void processOrder(String orderId, String rawPrice) {
        try {
            double price = parser.parse(rawPrice);
            String raw = repo.load(orderId);
            System.out.println("Processed " + orderId + " at " + price + ": " + raw);
        } catch (InvalidPriceException | OrderRepositoryException e) {
            throw new OrderProcessingException(
                    "Order processing failed for " + orderId, e);
        }
    }
}

public class PipelineDemo {
    public static void main(String[] args) {
        try {
            new OrderService0().processOrder("ORD-9001", "42.50");
        } catch (OrderProcessingException e) {
            System.out.println("Top-level: " + e.getMessage());

            Throwable root = e;
            while (root.getCause() != null) {
                root = root.getCause();
            }
            System.out.println("Root cause: " + root.getClass().getSimpleName()
                    + " - " + root.getMessage());
        }
    }
}