package org.w3c.dom.html;

/* JADX INFO: loaded from: classes8.dex */
public interface HTMLTableSectionElement extends HTMLElement {
    void deleteRow(int i10);

    String getAlign();

    String getCh();

    String getChOff();

    HTMLCollection getRows();

    String getVAlign();

    HTMLElement insertRow(int i10);

    void setAlign(String str);

    void setCh(String str);

    void setChOff(String str);

    void setVAlign(String str);
}
