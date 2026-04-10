package org.dom4j.dtd;

import Mf.f;

/* JADX INFO: loaded from: classes7.dex */
public class ElementDecl {
    private String model;
    private String name;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public ElementDecl() {
    }

    public String getModel() {
        return this.model;
    }

    public String getName() {
        return this.name;
    }

    public void setModel(String str) {
        this.model = str;
    }

    public void setName(String str) {
        this.name = str;
    }

    public String toString() {
        StringBuffer stringBuffer = new StringBuffer("<!ELEMENT ");
        stringBuffer.append(this.name);
        stringBuffer.append(" ");
        return f.f(stringBuffer, this.model, ">");
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public ElementDecl(String str, String str2) {
        this.name = str;
        this.model = str2;
    }
}
