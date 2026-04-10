package org.w3c.dom;

/* JADX INFO: loaded from: classes8.dex */
public interface DOMConfiguration {
    boolean canSetParameter(String str, Object obj);

    Object getParameter(String str);

    DOMStringList getParameterNames();

    void setParameter(String str, Object obj);
}
