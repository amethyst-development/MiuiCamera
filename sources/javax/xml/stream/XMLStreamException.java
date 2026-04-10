package javax.xml.stream;

import com.xiaomi.onetrack.util.ab;

/* JADX INFO: loaded from: classes6.dex */
public class XMLStreamException extends Exception {
    protected Location location;
    protected Throwable nested;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public XMLStreamException() {
    }

    public Location getLocation() {
        return this.location;
    }

    public Throwable getNestedException() {
        return this.nested;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public XMLStreamException(String str) {
        super(str);
    }

    public XMLStreamException(Throwable th2) {
        this.nested = th2;
    }

    public XMLStreamException(String str, Throwable th2) {
        super(str);
        this.nested = th2;
    }

    public XMLStreamException(String str, Location location, Throwable th2) {
        StringBuffer stringBuffer = new StringBuffer("ParseError at [row,col]:[");
        stringBuffer.append(location.getLineNumber());
        stringBuffer.append(ab.b);
        stringBuffer.append(location.getColumnNumber());
        stringBuffer.append("]\nMessage: ");
        stringBuffer.append(str);
        super(stringBuffer.toString());
        this.nested = th2;
        this.location = location;
    }

    public XMLStreamException(String str, Location location) {
        StringBuffer stringBuffer = new StringBuffer("ParseError at [row,col]:[");
        stringBuffer.append(location.getLineNumber());
        stringBuffer.append(ab.b);
        stringBuffer.append(location.getColumnNumber());
        stringBuffer.append("]\nMessage: ");
        stringBuffer.append(str);
        super(stringBuffer.toString());
        this.location = location;
    }
}
