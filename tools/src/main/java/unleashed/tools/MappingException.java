package unleashed.tools;

/** A name mapping file is malformed or contains clashing names. */
public class MappingException extends Exception {
    public MappingException(String message) {
        super(message);
    }
}
