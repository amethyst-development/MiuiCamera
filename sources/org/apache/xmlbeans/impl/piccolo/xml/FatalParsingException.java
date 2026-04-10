package org.apache.xmlbeans.impl.piccolo.xml;

import org.xml.sax.SAXException;

/* JADX INFO: loaded from: classes7.dex */
class FatalParsingException extends SAXException {
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public FatalParsingException(String str) {
        super(str);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public FatalParsingException(String str, Exception exc) {
        super(str, exc);
    }
}
