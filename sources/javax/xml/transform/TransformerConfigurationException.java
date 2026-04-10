package javax.xml.transform;

/* JADX INFO: loaded from: classes6.dex */
public class TransformerConfigurationException extends TransformerException {
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public TransformerConfigurationException() {
        super("Configuration Error");
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public TransformerConfigurationException(String str) {
        super(str);
    }

    public TransformerConfigurationException(String str, Throwable th2) {
        super(str, th2);
    }

    public TransformerConfigurationException(String str, SourceLocator sourceLocator) {
        super(str, sourceLocator);
    }

    public TransformerConfigurationException(String str, SourceLocator sourceLocator, Throwable th2) {
        super(str, sourceLocator, th2);
    }

    public TransformerConfigurationException(Throwable th2) {
        super(th2);
    }
}
