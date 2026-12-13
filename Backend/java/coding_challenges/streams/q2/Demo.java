package streams.q2;

import java.math.BigDecimal;
import java.time.Instant;
import java.util.Arrays;
import java.util.DoubleSummaryStatistics;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

record PaymentRecord(String transactionId,
                     String customerId,
                     String status,
                     BigDecimal amount,
                     String currency,
                     Instant timestamp) {
};

record CustomerPaymentSummary(
        String customerId,
        BigDecimal totalAmount,
        long successfulTransactions,
        long failedTransactions) {
};

public class Demo {
    public static void main(String[] args) {
        List<PaymentRecord> records = Arrays.asList(
                new PaymentRecord(
                        "TXN-1001",
                        "CUST-101",
                        "SUCCESS",
                        new BigDecimal("1200.50"),
                        "INR",
                        Instant.parse("2026-08-01T10:15:30Z")
                ),

                new PaymentRecord(
                        "TXN-1002",
                        "CUST-101",
                        "FAILED",
                        new BigDecimal("500.00"),
                        "INR",
                        Instant.parse("2026-08-01T11:20:10Z")
                ),

                new PaymentRecord(
                        "TXN-1003",
                        "CUST-101",
                        "SUCCESS",
                        new BigDecimal("799.50"),
                        "INR",
                        Instant.parse("2026-08-02T09:10:00Z")
                ),

                new PaymentRecord(
                        "TXN-1004",
                        "CUST-102",
                        "SUCCESS",
                        new BigDecimal("2500.00"),
                        "INR",
                        Instant.parse("2026-08-02T12:30:00Z")
                ),

                new PaymentRecord(
                        "TXN-1005",
                        "CUST-102",
                        "FAILED",
                        new BigDecimal("1000.00"),
                        "INR",
                        Instant.parse("2026-08-02T13:45:00Z")
                ),

                new PaymentRecord(
                        "TXN-1006",
                        "CUST-102",
                        "FAILED",
                        new BigDecimal("750.00"),
                        "INR",
                        Instant.parse("2026-08-03T08:15:00Z")
                ),

                new PaymentRecord(
                        "TXN-1007",
                        "CUST-103",
                        "SUCCESS",
                        new BigDecimal("450.75"),
                        "INR",
                        Instant.parse("2026-08-03T14:20:00Z")
                ),

                new PaymentRecord(
                        "TXN-1008",
                        "CUST-103",
                        "SUCCESS",
                        new BigDecimal("549.25"),
                        "INR",
                        Instant.parse("2026-08-03T15:30:00Z")
                ),

                new PaymentRecord(
                        "TXN-1009",
                        "CUST-103",
                        "FAILED",
                        new BigDecimal("200.00"),
                        "INR",
                        Instant.parse("2026-08-04T10:00:00Z")
                ),

                new PaymentRecord(
                        "TXN-1010",
                        "CUST-104",
                        "FAILED",
                        new BigDecimal("999.99"),
                        "INR",
                        Instant.parse("2026-08-04T11:00:00Z")
                ),

                // amount = null
                new PaymentRecord(
                        "TXN-1011",
                        "CUST-104",
                        "SUCCESS",
                        null,
                        "INR",
                        Instant.parse("2026-08-04T12:00:00Z")
                ),

                // status = null
                new PaymentRecord(
                        "TXN-1012",
                        "CUST-105",
                        null,
                        new BigDecimal("300.00"),
                        "INR",
                        Instant.parse("2026-08-05T09:00:00Z")
                ),

                // customerId = null
                new PaymentRecord(
                        "TXN-1013",
                        null,
                        "SUCCESS",
                        new BigDecimal("800.00"),
                        "INR",
                        Instant.parse("2026-08-05T10:00:00Z")
                ),

                // completely null record
                null,

                new PaymentRecord(
                        "TXN-1014",
                        "CUST-105",
                        "SUCCESS",
                        new BigDecimal("1500.00"),
                        "INR",
                        Instant.parse("2026-08-05T11:00:00Z")
                ),

                new PaymentRecord(
                        "TXN-1015",
                        "CUST-105",
                        "FAILED",
                        new BigDecimal("400.00"),
                        "INR",
                        Instant.parse("2026-08-05T12:00:00Z")
                ),

                // Another customer with only successful transactions
                new PaymentRecord(
                        "TXN-1016",
                        "CUST-106",
                        "SUCCESS",
                        new BigDecimal("100.00"),
                        "INR",
                        Instant.parse("2026-08-06T09:00:00Z")
                ),

                new PaymentRecord(
                        "TXN-1017",
                        "CUST-106",
                        "SUCCESS",
                        new BigDecimal("200.00"),
                        "INR",
                        Instant.parse("2026-08-06T10:00:00Z")
                ),

                // Another customer with only failed transactions
                new PaymentRecord(
                        "TXN-1018",
                        "CUST-107",
                        "FAILED",
                        new BigDecimal("600.00"),
                        "INR",
                        Instant.parse("2026-08-06T11:00:00Z")
                ),

                new PaymentRecord(
                        "TXN-1019",
                        "CUST-107",
                        "FAILED",
                        new BigDecimal("700.00"),
                        "INR",
                        Instant.parse("2026-08-06T12:00:00Z")
                )
        );

        customerPaymentSummaryMap(records);
    }

    public static Map<String, CustomerPaymentSummary> customerPaymentSummaryMap(List<PaymentRecord> paymentRecords) {
        // group by customer id
        // calcualte toal amount for success
        // count successful/failed transactions

//        Map<String, CustomerPaymentSummary> customerPaymentSummaryMap = paymentRecords.stream().collect(Collectors.groupingBy(paymentRecord -> paymentRecord.customerId(),
//                Collectors.collectingAndThen(Collectors.toList(), (paymentRecordList) -> {
//                            DoubleSummaryStatistics doubleSummaryStatistics = paymentRecordList.stream().collect(Collectors.summarizingDouble(
//                                    payment -> payment.amount().doubleValue()));
//
//                            return new CustomerPaymentSummary(paymentRecordList.getFirst().customerId(),
//                                    doubleSummaryStatistics.getSum(), doubleSummaryStatistics.getCount(), 0);
//
//                        }
//                )));

        Map<String, CustomerPaymentSummary> customerPaymentSummaryMap = paymentRecords.stream()
                .filter(paymentRecord -> paymentRecord != null && paymentRecord.customerId() != null)
                .collect(Collectors.groupingBy(paymentRecord ->
                        paymentRecord.customerId(),
                        Collectors.collectingAndThen(Collectors.toList(),
                        paymentRecords1 -> {
                            return paymentRecords1.stream().reduce(new CustomerPaymentSummary(
                                            paymentRecords1.getFirst().customerId(), BigDecimal.ZERO, 0, 0),

                                    (CustomerPaymentSummary accumulator, PaymentRecord current) -> {
                                        long totalSuccess = accumulator.successfulTransactions();
                                        BigDecimal totalAmount = BigDecimal.ZERO;
                                        long totalFailures = accumulator.failedTransactions();
                                        if ("SUCCESS".equals(current.status())) {
                                            totalSuccess++;

                                            if (current.amount() != null) {
                                                totalAmount = accumulator.totalAmount().add(current.amount());
                                            }

                                        } else if ("FAILED".equals(current.status())) {
                                            totalFailures++;

                                        } else {
                                            // null / unknown status → ignore
                                        }
                                        return new CustomerPaymentSummary(accumulator.customerId(), totalAmount, totalSuccess, totalFailures);
                                    },
                                    (customerPaymentSummary, customerPaymentSummary2) -> {
                                        return new CustomerPaymentSummary(
                                                customerPaymentSummary.customerId(),
                                                customerPaymentSummary.totalAmount().add(customerPaymentSummary2.totalAmount()),
                                                customerPaymentSummary.successfulTransactions() + customerPaymentSummary2.successfulTransactions(),
                                                customerPaymentSummary.failedTransactions() + customerPaymentSummary2.failedTransactions()
                                        );
                                    });
                        })));


        System.out.println(customerPaymentSummaryMap);

        return null;
    }
}
