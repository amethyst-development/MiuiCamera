package org.dom4j;

import java.io.PrintStream;
import java.io.PrintWriter;

/* JADX INFO: loaded from: classes7.dex */
public class DocumentException extends Exception {
    private Throwable nestedException;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public DocumentException() {
        super("Error occurred in DOM4J application.");
    }

    @Override // java.lang.Throwable
    public String getMessage() {
        if (this.nestedException == null) {
            return super.getMessage();
        }
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(super.getMessage());
        stringBuffer.append(" Nested exception: ");
        stringBuffer.append(this.nestedException.getMessage());
        return stringBuffer.toString();
    }

    public Throwable getNestedException() {
        return this.nestedException;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // java.lang.Throwable
    public void printStackTrace() {
        super.printStackTrace();
        if (this.nestedException != null) {
            System.err.print("Nested exception: ");
            this.nestedException.printStackTrace();
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public DocumentException(String str) {
        super(str);
    }

    public DocumentException(Throwable th2) {
        super(th2.getMessage());
        this.nestedException = th2;
    }

    public DocumentException(String str, Throwable th2) {
        super(str);
        this.nestedException = th2;
    }

    @Override // java.lang.Throwable
    public void printStackTrace(PrintStream printStream) {
        super.printStackTrace(printStream);
        if (this.nestedException != null) {
            printStream.println("Nested exception: ");
            this.nestedException.printStackTrace(printStream);
        }
    }

    @Override // java.lang.Throwable
    public void printStackTrace(PrintWriter printWriter) {
        super.printStackTrace(printWriter);
        if (this.nestedException != null) {
            printWriter.println("Nested exception: ");
            this.nestedException.printStackTrace(printWriter);
        }
    }
}
