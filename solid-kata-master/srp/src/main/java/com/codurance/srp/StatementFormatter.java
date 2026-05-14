package com.codurance.srp;

import java.text.DecimalFormat;
import java.text.DecimalFormatSymbols;
import java.text.MessageFormat;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.atomic.AtomicInteger;

import static java.util.stream.Collectors.toList;

public class StatementFormatter {

    private static final String DATE_FORMAT = "dd/MM/yyyy";
    private static final String AMOUNT_FORMAT = "#.00";

    public List<String> formatLines(List<Transaction> transactions) {
        final AtomicInteger balance = new AtomicInteger(0);
        return transactions.stream()
                .map(transaction -> formatLine(transaction, balance.addAndGet(transaction.amount())))
                .collect(toList());
    }

    private String formatLine(Transaction transaction, int balance) {
        return MessageFormat.format("{0} | {1} | {2}",
                formatDate(transaction.date()),
                formatAmount(transaction.amount()),
                formatAmount(balance));
    }

    private String formatDate(LocalDate date) {
        return DateTimeFormatter.ofPattern(DATE_FORMAT).format(date);
    }

    public String formatAmount(int amount) {
        return new DecimalFormat(AMOUNT_FORMAT, DecimalFormatSymbols.getInstance(Locale.UK)).format(amount);
    }
}
