package org.dom4j.dtd;

import Mf.f;

/* JADX INFO: loaded from: classes7.dex */
public class InternalEntityDecl {
    private String name;
    private String value;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public InternalEntityDecl() {
    }

    private String escapeEntityValue(String str) {
        StringBuffer stringBuffer = new StringBuffer();
        for (int i10 = 0; i10 < str.length(); i10++) {
            char cCharAt = str.charAt(i10);
            if (cCharAt == '\"') {
                stringBuffer.append("&#34;");
            } else if (cCharAt == '<') {
                stringBuffer.append("&#38;#60;");
            } else if (cCharAt == '>') {
                stringBuffer.append("&#62;");
            } else if (cCharAt == '&') {
                stringBuffer.append("&#38;#38;");
            } else if (cCharAt == '\'') {
                stringBuffer.append("&#39;");
            } else if (cCharAt < ' ') {
                StringBuffer stringBuffer2 = new StringBuffer("&#");
                stringBuffer2.append((int) cCharAt);
                stringBuffer2.append(";");
                stringBuffer.append(stringBuffer2.toString());
            } else {
                stringBuffer.append(cCharAt);
            }
        }
        return stringBuffer.toString();
    }

    public String getName() {
        return this.name;
    }

    public String getValue() {
        return this.value;
    }

    public void setName(String str) {
        this.name = str;
    }

    public void setValue(String str) {
        this.value = str;
    }

    public String toString() {
        StringBuffer stringBuffer = new StringBuffer("<!ENTITY ");
        if (this.name.startsWith("%")) {
            stringBuffer.append("% ");
            stringBuffer.append(this.name.substring(1));
        } else {
            stringBuffer.append(this.name);
        }
        stringBuffer.append(" \"");
        return f.f(stringBuffer, escapeEntityValue(this.value), "\">");
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public InternalEntityDecl(String str, String str2) {
        this.name = str;
        this.value = str2;
    }
}
