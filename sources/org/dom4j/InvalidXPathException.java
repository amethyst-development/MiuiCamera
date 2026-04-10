package org.dom4j;

import A.W;
import androidx.constraintlayout.core.a;

/* JADX INFO: loaded from: classes7.dex */
public class InvalidXPathException extends IllegalArgumentException {
    private static final long serialVersionUID = 3257009869058881592L;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public InvalidXPathException(String str) {
        super(W.f("Invalid XPath expression: ", str));
    }

    public InvalidXPathException(String str, String str2) {
        StringBuffer stringBuffer = new StringBuffer("Invalid XPath expression: ");
        stringBuffer.append(str);
        stringBuffer.append(" ");
        stringBuffer.append(str2);
        super(stringBuffer.toString());
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public InvalidXPathException(String str, Throwable th2) {
        StringBuffer stringBufferF = a.f("Invalid XPath expression: '", str, "'. Caused by: ");
        stringBufferF.append(th2.getMessage());
        super(stringBufferF.toString());
    }
}
