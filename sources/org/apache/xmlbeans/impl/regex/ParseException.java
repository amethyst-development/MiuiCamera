package org.apache.xmlbeans.impl.regex;

/* JADX INFO: loaded from: classes7.dex */
public class ParseException extends RuntimeException {
    int location;

    public ParseException(String str, int i10) {
        super(str);
        this.location = i10;
    }

    public int getLocation() {
        return this.location;
    }
}
