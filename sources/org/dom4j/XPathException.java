package org.dom4j;

import A.W;
import androidx.constraintlayout.core.a;

/* JADX INFO: loaded from: classes7.dex */
public class XPathException extends RuntimeException {
    private String xpath;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public XPathException(String str) {
        super(W.f("Exception occurred evaluting XPath: ", str));
        this.xpath = str;
    }

    public String getXPath() {
        return this.xpath;
    }

    public XPathException(String str, String str2) {
        StringBuffer stringBuffer = new StringBuffer("Exception occurred evaluting XPath: ");
        stringBuffer.append(str);
        stringBuffer.append(" ");
        stringBuffer.append(str2);
        super(stringBuffer.toString());
        this.xpath = str;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public XPathException(String str, Exception exc) {
        StringBuffer stringBufferF = a.f("Exception occurred evaluting XPath: ", str, ". Exception: ");
        stringBufferF.append(exc.getMessage());
        super(stringBufferF.toString());
        this.xpath = str;
    }
}
