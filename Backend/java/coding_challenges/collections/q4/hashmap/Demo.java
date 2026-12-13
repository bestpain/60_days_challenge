package collections.q4.hashmap;

import java.math.BigDecimal;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;

public class Demo {
    public static void main(String[] args) {
        List<Transaction> systemA = List.of(
                new Transaction("T1", new BigDecimal("100.00"), "SUCCESS"),
                new Transaction("T2", new BigDecimal("200.00"), "SUCCESS"),
                new Transaction("T3", new BigDecimal("300.00"), "SUCCESS"),
                new Transaction("T4", new BigDecimal("500.00"), "FAILED"),
                new Transaction("T6", new BigDecimal("750.00"), "SUCCESS"),
                new Transaction("T7", new BigDecimal("125.50"), "SUCCESS"),
                new Transaction("T8", new BigDecimal("900.00"), "SUCCESS")
        );

        List<Transaction> systemB = List.of(
                new Transaction("T1", new BigDecimal("100.00"), "SUCCESS"),
                new Transaction("T2", new BigDecimal("250.00"), "SUCCESS"),
                new Transaction("T4", new BigDecimal("500.00"), "FAILED"),
                new Transaction("T5", new BigDecimal("400.00"), "SUCCESS"),
                new Transaction("T6", new BigDecimal("750.00"), "SUCCESS"),
                new Transaction("T7", new BigDecimal("125.50"), "SUCCESS"),
                new Transaction("T8", new BigDecimal("950.00"), "SUCCESS")
        );

        System.out.println(generateReconciliationReport(systemA, systemB));
    }

    public static Map<String, Reconciliation> generateReconciliationReport(List<Transaction> systemA, List<Transaction> systemB) {

        Map<String, Transaction> transactionMap = new HashMap<>();
        Map<String, Reconciliation> reconciliationMap = new HashMap<>();

        // FIX 1: Detect duplicate IDs in System A
        for (Transaction transaction : systemA) {
            if (transactionMap.containsKey(transaction.id())) {
                throw new IllegalArgumentException(
                        "Duplicate transaction ID in System A: " + transaction.id()
                );
            }

            transactionMap.put(transaction.id(), transaction);
        }


        for (Transaction transaction : systemB) {

            Transaction t = transactionMap.get(transaction.id());

            if (t == null) reconciliationMap.put(transaction.id(), Reconciliation.MISSING_IN_A);

            else if (!Objects.equals(t.amount(), transaction.amount()))
                reconciliationMap.put(transaction.id(), Reconciliation.MISMATCHED_AMOUNT);

            else reconciliationMap.put(transaction.id(), Reconciliation.MATCHED);
        }

        for (Transaction transaction : systemA) {
            if(!reconciliationMap.containsKey(transaction.id())) reconciliationMap.put(transaction.id() , Reconciliation.MISSING_IN_B);
        }
        return reconciliationMap;
    }
}
