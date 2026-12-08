
package ExpenseTracker;

import java.math.BigDecimal;
import java.util.List;

import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/expenses")
public class ExpenseController {

    private final ExpenseRepository repository;

    public ExpenseController(ExpenseRepository repository) {
        this.repository = repository;
    }

    @GetMapping
    public List<Expense> getExpenses() {
        return repository.findAll();
    }

    @PostMapping
    public Expense addExpense(@RequestBody Expense expense) {

        if (expense.getDate() == null ||
            expense.getAmount() == null ||
            expense.getAmount().compareTo(BigDecimal.ZERO) <= 0 ||
            expense.getCategory() == null ||
            expense.getCategory().isBlank() ||
            expense.getDescription() == null ||
            expense.getDescription().isBlank()) {

            throw new IllegalArgumentException("Invalid expense details");
        }

        return repository.save(expense);
    }

    @DeleteMapping("/{id}")
    public void deleteExpense(@PathVariable Long id) {
        repository.deleteById(id);
    }

    @GetMapping("/total")
    public BigDecimal getTotal() {
        return repository.findAll().stream()
            .map(Expense::getAmount)
            .reduce(BigDecimal.ZERO, BigDecimal::add);
    }
}
