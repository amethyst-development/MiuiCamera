package org.apache.xmlbeans.impl.common;

import org.apache.xmlbeans.SimpleValue;
import org.apache.xmlbeans.XmlObject;

/* JADX INFO: loaded from: classes7.dex */
public class XmlObjectList {
    private final XmlObject[] _objects;

    public XmlObjectList(int i10) {
        this._objects = new XmlObject[i10];
    }

    private static String prettytrim(String str) {
        int length = str.length();
        while (length > 0 && XMLChar.isSpace(str.charAt(length - 1))) {
            length--;
        }
        int i10 = 0;
        while (i10 < length && XMLChar.isSpace(str.charAt(i10))) {
            i10++;
        }
        return str.substring(i10, length);
    }

    public boolean equals(Object obj) {
        XmlObject xmlObject;
        if (!(obj instanceof XmlObjectList)) {
            return false;
        }
        XmlObjectList xmlObjectList = (XmlObjectList) obj;
        if (xmlObjectList._objects.length != this._objects.length) {
            return false;
        }
        int i10 = 0;
        while (true) {
            XmlObject[] xmlObjectArr = this._objects;
            if (i10 >= xmlObjectArr.length) {
                return true;
            }
            XmlObject xmlObject2 = xmlObjectArr[i10];
            if (xmlObject2 == null || (xmlObject = xmlObjectList._objects[i10]) == null || !xmlObject2.valueEquals(xmlObject)) {
                return false;
            }
            i10++;
        }
        return false;
    }

    public boolean filled() {
        int i10 = 0;
        while (true) {
            XmlObject[] xmlObjectArr = this._objects;
            if (i10 >= xmlObjectArr.length) {
                return true;
            }
            if (xmlObjectArr[i10] == null) {
                return false;
            }
            i10++;
        }
    }

    public int hashCode() {
        int i10 = 0;
        int iValueHashCode = 0;
        while (true) {
            XmlObject[] xmlObjectArr = this._objects;
            if (i10 >= xmlObjectArr.length) {
                return iValueHashCode;
            }
            XmlObject xmlObject = xmlObjectArr[i10];
            if (xmlObject != null) {
                iValueHashCode = xmlObject.valueHashCode() + (iValueHashCode * 31);
            }
            i10++;
        }
    }

    public boolean set(XmlObject xmlObject, int i10) {
        XmlObject[] xmlObjectArr = this._objects;
        if (xmlObjectArr[i10] != null) {
            return false;
        }
        xmlObjectArr[i10] = xmlObject;
        return true;
    }

    public String toString() {
        StringBuffer stringBuffer = new StringBuffer();
        for (int i10 = 0; i10 < this._objects.length; i10++) {
            if (i10 != 0) {
                stringBuffer.append(" ");
            }
            stringBuffer.append(prettytrim(((SimpleValue) this._objects[i10]).stringValue()));
        }
        return stringBuffer.toString();
    }

    public int unfilled() {
        int i10 = 0;
        while (true) {
            XmlObject[] xmlObjectArr = this._objects;
            if (i10 >= xmlObjectArr.length) {
                return -1;
            }
            if (xmlObjectArr[i10] == null) {
                return i10;
            }
            i10++;
        }
    }
}
