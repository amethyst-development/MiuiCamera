package org.xml.sax.helpers;

import java.util.Vector;
import org.xml.sax.AttributeList;

/* JADX INFO: loaded from: classes8.dex */
public class AttributeListImpl implements AttributeList {
    Vector names = new Vector();
    Vector types = new Vector();
    Vector values = new Vector();

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public AttributeListImpl() {
    }

    public void addAttribute(String str, String str2, String str3) {
        this.names.addElement(str);
        this.types.addElement(str2);
        this.values.addElement(str3);
    }

    public void clear() {
        this.names.removeAllElements();
        this.types.removeAllElements();
        this.values.removeAllElements();
    }

    @Override // org.xml.sax.AttributeList
    public int getLength() {
        return this.names.size();
    }

    @Override // org.xml.sax.AttributeList
    public String getName(int i10) {
        if (i10 < 0) {
            return null;
        }
        try {
            return (String) this.names.elementAt(i10);
        } catch (ArrayIndexOutOfBoundsException unused) {
            return null;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // org.xml.sax.AttributeList
    public String getType(int i10) {
        if (i10 < 0) {
            return null;
        }
        try {
            return (String) this.types.elementAt(i10);
        } catch (ArrayIndexOutOfBoundsException unused) {
            return null;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // org.xml.sax.AttributeList
    public String getValue(int i10) {
        if (i10 < 0) {
            return null;
        }
        try {
            return (String) this.values.elementAt(i10);
        } catch (ArrayIndexOutOfBoundsException unused) {
            return null;
        }
    }

    public void removeAttribute(String str) {
        int iIndexOf = this.names.indexOf(str);
        if (iIndexOf >= 0) {
            this.names.removeElementAt(iIndexOf);
            this.types.removeElementAt(iIndexOf);
            this.values.removeElementAt(iIndexOf);
        }
    }

    public void setAttributeList(AttributeList attributeList) {
        int length = attributeList.getLength();
        clear();
        for (int i10 = 0; i10 < length; i10++) {
            addAttribute(attributeList.getName(i10), attributeList.getType(i10), attributeList.getValue(i10));
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public AttributeListImpl(AttributeList attributeList) {
        setAttributeList(attributeList);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    @Override // org.xml.sax.AttributeList
    public String getType(String str) {
        return getType(this.names.indexOf(str));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    @Override // org.xml.sax.AttributeList
    public String getValue(String str) {
        return getValue(this.names.indexOf(str));
    }
}
