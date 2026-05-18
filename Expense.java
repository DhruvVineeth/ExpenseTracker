import java.time.LocalDate;
import java.util.Objects;

/**
 * Represents an expense with validation, builder pattern, and comprehensive methods.
 */
public class Expense {
    private final long id;
    private final double amount;
    private final String category;
    private final String description;
    private final LocalDate date;

    /**
     * Private constructor used by the builder.
     */
    private Expense(ExpenseBuilder builder) {
        this.id = builder.id;
        this.amount = builder.amount;
        this.category = builder.category;
        this.description = builder.description;
        this.date = builder.date;
    }

    // Getters
    public long getId() {
        return id;
    }

    public double getAmount() {
        return amount;
    }

    public String getCategory() {
        return category;
    }

    public String getDescription() {
        return description;
    }

    public LocalDate getDate() {
        return date;
    }

    @Override
    public String toString() {
        return "Expense{" +
                "id=" + id +
                ", amount=" + String.format("%.2f", amount) +
                ", category='" + category + '\'' +
                ", description='" + description + '\'' +
                ", date=" + date +
                '}';
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Expense expense = (Expense) o;
        return id == expense.id &&
                Double.compare(expense.amount, amount) == 0 &&
                Objects.equals(category, expense.category) &&
                Objects.equals(description, expense.description) &&
                Objects.equals(date, expense.date);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id, amount, category, description, date);
    }

    /**
     * Builder class for constructing Expense objects with validation.
     */
    public static class ExpenseBuilder {
        private long id;
        private double amount;
        private String category;
        private String description;
        private LocalDate date;

        public ExpenseBuilder withId(long id) {
            if (id <= 0) {
                throw new IllegalArgumentException("ID must be positive");
            }
            this.id = id;
            return this;
        }

        public ExpenseBuilder withAmount(double amount) {
            if (amount <= 0) {
                throw new IllegalArgumentException("Amount must be positive");
            }
            if (amount > 1_000_000) {
                throw new IllegalArgumentException("Amount exceeds maximum limit of 1,000,000");
            }
            this.amount = amount;
            return this;
        }

        public ExpenseBuilder withCategory(String category) {
            if (category == null || category.trim().isEmpty()) {
                throw new IllegalArgumentException("Category cannot be null or empty");
            }
            if (category.length() > 50) {
                throw new IllegalArgumentException("Category cannot exceed 50 characters");
            }
            this.category = category.trim();
            return this;
        }

        public ExpenseBuilder withDescription(String description) {
            if (description == null || description.trim().isEmpty()) {
                throw new IllegalArgumentException("Description cannot be null or empty");
            }
            if (description.length() > 500) {
                throw new IllegalArgumentException("Description cannot exceed 500 characters");
            }
            this.description = description.trim();
            return this;
        }

        public ExpenseBuilder withDate(LocalDate date) {
            if (date == null) {
                throw new IllegalArgumentException("Date cannot be null");
            }
            if (date.isAfter(LocalDate.now())) {
                throw new IllegalArgumentException("Date cannot be in the future");
            }
            this.date = date;
            return this;
        }

        /**
         * Builds and returns the Expense object after validation.
         */
        public Expense build() {
            validateAllFields();
            return new Expense(this);
        }

        private void validateAllFields() {
            if (id == 0) {
                throw new IllegalStateException("ID is required");
            }
            if (amount == 0) {
                throw new IllegalStateException("Amount is required");
            }
            if (category == null) {
                throw new IllegalStateException("Category is required");
            }
            if (description == null) {
                throw new IllegalStateException("Description is required");
            }
            if (date == null) {
                throw new IllegalStateException("Date is required");
            }
        }
    }
}