package org.apache.xmlbeans.impl.soap;

/* JADX INFO: loaded from: classes7.dex */
public interface SOAPHeaderElement extends SOAPElement {
    String getActor();

    boolean getMustUnderstand();

    void setActor(String str);

    void setMustUnderstand(boolean z4);
}
