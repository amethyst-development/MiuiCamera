package org.apache.xmlbeans.impl.soap;

/* JADX INFO: loaded from: classes7.dex */
public class SOAPElementFactory {

    /* JADX INFO: renamed from: sf, reason: collision with root package name */
    private SOAPFactory f27300sf;

    private SOAPElementFactory(SOAPFactory sOAPFactory) {
        this.f27300sf = sOAPFactory;
    }

    public static SOAPElementFactory newInstance() throws SOAPException {
        try {
            return new SOAPElementFactory(SOAPFactory.newInstance());
        } catch (Exception e) {
            StringBuffer stringBuffer = new StringBuffer("Unable to create SOAP Element Factory: ");
            stringBuffer.append(e.getMessage());
            throw new SOAPException(stringBuffer.toString());
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public SOAPElement create(Name name) throws SOAPException {
        return this.f27300sf.createElement(name);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public SOAPElement create(String str) throws SOAPException {
        return this.f27300sf.createElement(str);
    }

    public SOAPElement create(String str, String str2, String str3) throws SOAPException {
        return this.f27300sf.createElement(str, str2, str3);
    }
}
