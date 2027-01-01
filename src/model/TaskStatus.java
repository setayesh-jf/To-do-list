package model;

public enum TaskStatus {
    PENDING, COMPLETED;
    @Override public String toString() { return this == PENDING ? "Pending" : "Completed"; }
}
