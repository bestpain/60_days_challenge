package collections.q4.hashmap;

import java.math.BigDecimal;

enum Reconciliation{
    MISMATCHED_AMOUNT,
    MISSING_IN_B,
    MATCHED,
    MISSING_IN_A
}


public record Transaction(String id, BigDecimal amount, String status) {
}
