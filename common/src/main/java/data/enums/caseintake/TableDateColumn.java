package data.enums.caseintake;

import java.time.format.DateTimeFormatter;

public enum TableDateColumn {

    CREATED_DATE("Created Date", DateTimeFormatter.ofPattern("M/d/yyyy, h:mm a")),
    LAST_MODIFIED_DATE("Last Modified Date", DateTimeFormatter.ofPattern("M/d/yyyy, h:mm a")),
    DATE_RECEIVED("Date Received", DateTimeFormatter.ofPattern("M/d/yyyy, h:mm a"));

    private final String column;
    private final DateTimeFormatter formatter;

    TableDateColumn(String column, DateTimeFormatter formatter) {
        this.column = column;
        this.formatter = formatter;
    }

    public String getColumn() {
        return column;
    }

    public DateTimeFormatter getFormatter() {
        return formatter;
    }
}
