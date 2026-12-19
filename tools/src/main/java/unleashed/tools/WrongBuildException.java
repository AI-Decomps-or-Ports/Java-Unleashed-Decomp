package unleashed.tools;

/** Thrown when the supplied game JAR is not the build this decomp targets. */
public class WrongBuildException extends Exception {
    public WrongBuildException(String message) {
        super(message);
    }
}
