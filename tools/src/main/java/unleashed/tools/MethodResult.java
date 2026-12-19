package unleashed.tools;

/** The comparison outcome for one method. {@code detail} never contains constant values. */
public record MethodResult(String owner, String name, String desc, Status status, String detail) {
    public enum Status { MATCH, MISMATCH, MISSING, EXTRA }
}
