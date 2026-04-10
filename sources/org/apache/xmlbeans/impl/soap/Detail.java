package org.apache.xmlbeans.impl.soap;

import java.util.Iterator;

/* JADX INFO: loaded from: classes7.dex */
public interface Detail extends SOAPFaultElement {
    DetailEntry addDetailEntry(Name name) throws SOAPException;

    Iterator getDetailEntries();
}
