package org.w3c.dom.html;

/* JADX INFO: loaded from: classes8.dex */
public interface HTMLTableRowElement extends HTMLElement {
    void deleteCell(int i10);

    String getAlign();

    String getBgColor();

    HTMLCollection getCells();

    String getCh();

    String getChOff();

    int getRowIndex();

    int getSectionRowIndex();

    String getVAlign();

    HTMLElement insertCell(int i10);

    void setAlign(String str);

    void setBgColor(String str);

    void setCells(HTMLCollection hTMLCollection);

    void setCh(String str);

    void setChOff(String str);

    void setRowIndex(int i10);

    void setSectionRowIndex(int i10);

    void setVAlign(String str);
}
