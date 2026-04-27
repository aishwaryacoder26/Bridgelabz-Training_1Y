package LambdaExpression;

import java.util.*;
import java.util.stream.*;

public class InvoiceCreation {

    public static void main(String[] args) {

        List<String> transactionIDs = Arrays.asList(
                "TXN101", "TXN102", "TXN103", "TXN104"
        );

        List<Invoice> invoices = transactionIDs.stream()
                .map(Invoice::new)
                .collect(Collectors.toList());

        invoices.forEach(Invoice::display);
    }
}