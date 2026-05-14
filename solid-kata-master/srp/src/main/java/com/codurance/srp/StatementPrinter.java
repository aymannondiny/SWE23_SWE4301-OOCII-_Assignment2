package com.codurance.srp;

import java.util.LinkedList;
import java.util.List;

public class StatementPrinter {

    private static final String STATEMENT_HEADER = "DATE | AMOUNT | BALANCE";

    private final Console console;
    private final StatementFormatter formatter;

    public StatementPrinter(Console console, StatementFormatter formatter) {
        this.console = console;
        this.formatter = formatter;
    }

    public void print(List<Transaction> transactions) {
        console.printLine(STATEMENT_HEADER);
        LinkedList<String> lines = new LinkedList<>(formatter.formatLines(transactions));
        lines.descendingIterator().forEachRemaining(console::printLine);
    }
}
