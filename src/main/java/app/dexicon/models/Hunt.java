package app.dexicon.models;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;

public class Hunt {
    public enum Status {
        ACTIVE,
        COMPLETED,
        ENDED
    }

    private int id;
    private DexEntry dexEntry;
    private int count;
    private String odds;
    private String method;
    private LocalDate startDate;
    private LocalDate endDate;
    private String notes;
    private Status status;

    public Hunt() {
    }

    public Hunt(int id, DexEntry dexEntry, int count, String odds, String method, LocalDate startDate, LocalDate endDate, String notes, Status status) {
        setId(id);
        setDexEntry(dexEntry);
        setCount(count);
        setOdds(odds);
        setMethod(method);
        setStartDate(startDate);
        setEndDate(endDate);
        setNotes(notes);
        setStatus(status);
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        if (id <= 0) {
            throw new IllegalArgumentException("ID must be positive");
        }
        this.id = id;
    }

    public DexEntry getDexEntry() {
        return dexEntry;
    }

    public void setDexEntry(DexEntry dexEntry) {
        this.dexEntry = dexEntry;
    }

    public int getCount() {
        return count;
    }

    public void setCount(int count) {
        if (count < 0) {
            throw new IllegalArgumentException("Count must be positive");
        }
        this.count = count;
    }

    public String getOdds() {
        return odds;
    }

    public void setOdds(String odds) {
        this.odds = odds;
    }

    public String getMethod() {
        return method;
    }

    public void setMethod(String method) {
        this.method = method;
    }

    public LocalDate getStartDate() {
        return startDate;
    }

    public void setStartDate(LocalDate startDate) {
        if (startDate == null) {
            throw new IllegalArgumentException("Start Date is required");
        }
        if (startDate.isAfter(LocalDate.now())) {
            throw new IllegalArgumentException("Start Date cannot be in the future");
        }
        this.startDate = startDate;
    }

    public void setStartDateFromStr(String startDate) {
        if (startDate == null) {
            throw new IllegalArgumentException("Start Date is required");
        }
        try {
            LocalDate parsedDate = LocalDate.parse(startDate, DateTimeFormatter.ISO_LOCAL_DATE);
            setStartDate(parsedDate);
        } catch (DateTimeParseException e) {
            throw new IllegalArgumentException("Invalid date format");
        }
    }

    public LocalDate getEndDate() {
        return endDate;
    }

    public void setEndDate(LocalDate endDate) {
        if (endDate == null) {
            this.endDate = endDate;
        } else if (endDate.isAfter(LocalDate.now())) {
            throw new IllegalArgumentException("End Date cannot be in the future");
        } else if (startDate == null) {
            throw new IllegalArgumentException("End Date cannot be set before Start Date is set");
        } else if (endDate.isBefore(startDate)) {
            throw new IllegalArgumentException("End Date cannot be before Start Date");
        }
        else {
            this.endDate = endDate;
        }
    }

    public void setEndDateFromStr(String endDate) {
        try {
            LocalDate parsedDate = LocalDate.parse(endDate, DateTimeFormatter.ISO_LOCAL_DATE);
            setEndDate(parsedDate);
        } catch (DateTimeParseException e) {
            throw new IllegalArgumentException("Invalid date format");
        }
    }

    public String getNotes() {
        return notes;
    }

    public void setNotes(String notes) {
        this.notes = notes;
    }

    public Status getStatus() {
        return status;
    }

    public void setStatus(Status status) {
        this.status = status;
    }
}
