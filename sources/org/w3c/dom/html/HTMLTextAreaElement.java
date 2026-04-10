package org.w3c.dom.html;

/* JADX INFO: loaded from: classes8.dex */
public interface HTMLTextAreaElement extends HTMLElement {
    void blur();

    void focus();

    String getAccessKey();

    int getCols();

    String getDefaultValue();

    boolean getDisabled();

    HTMLFormElement getForm();

    String getName();

    boolean getReadOnly();

    int getRows();

    int getTabIndex();

    String getType();

    String getValue();

    void select();

    void setAccessKey(String str);

    void setCols(int i10);

    void setDefaultValue(String str);

    void setDisabled(boolean z4);

    void setName(String str);

    void setReadOnly(boolean z4);

    void setRows(int i10);

    void setTabIndex(int i10);

    void setValue(String str);
}
