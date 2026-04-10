package org.apache.xmlbeans.soap;

import A.S;
import A3.H2;
import com.xiaomi.camera.cloudfilter.entity.CloudFilterItem;
import java.util.ArrayList;
import java.util.Iterator;
import javax.xml.namespace.QName;
import org.apache.xmlbeans.impl.common.PrefixResolver;
import org.apache.xmlbeans.impl.common.QNameHelper;
import org.apache.xmlbeans.impl.common.XmlWhitespace;
import org.apache.xmlbeans.impl.values.XmlValueOutOfRangeException;

/* JADX INFO: loaded from: classes7.dex */
public final class SOAPArrayType {
    private static int[] EMPTY_INT_ARRAY = new int[0];
    private int[] _dimensions;
    private int[] _ranks;
    private QName _type;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public SOAPArrayType(String str, PrefixResolver prefixResolver) {
        int iIndexOf = str.indexOf(91);
        if (iIndexOf < 0) {
            throw new XmlValueOutOfRangeException();
        }
        String strCollapse = XmlWhitespace.collapse(str.substring(0, iIndexOf), 3);
        int iIndexOf2 = strCollapse.indexOf(58);
        String namespaceForPrefix = prefixResolver.getNamespaceForPrefix(iIndexOf2 >= 0 ? strCollapse.substring(0, iIndexOf2) : "");
        if (namespaceForPrefix == null) {
            throw new XmlValueOutOfRangeException();
        }
        this._type = QNameHelper.forLNS(strCollapse.substring(iIndexOf2 + 1), namespaceForPrefix);
        initDimensions(str, iIndexOf);
    }

    private void initDimensions(String str, int i10) {
        ArrayList arrayList = new ArrayList();
        int iIndexOf = -1;
        while (i10 >= 0) {
            iIndexOf = str.indexOf(93, i10);
            if (iIndexOf < 0) {
                throw new XmlValueOutOfRangeException();
            }
            arrayList.add(str.substring(i10 + 1, iIndexOf));
            i10 = str.indexOf(91, iIndexOf);
        }
        if (!XmlWhitespace.isAllSpace(str.substring(iIndexOf + 1))) {
            throw new XmlValueOutOfRangeException();
        }
        this._ranks = new int[arrayList.size() - 1];
        for (int i11 = 0; i11 < this._ranks.length; i11++) {
            String str2 = (String) arrayList.get(i11);
            int i12 = 0;
            for (int i13 = 0; i13 < str2.length(); i13++) {
                char cCharAt = str2.charAt(i13);
                if (cCharAt == ',') {
                    i12++;
                } else if (!XmlWhitespace.isSpace(cCharAt)) {
                    throw new XmlValueOutOfRangeException();
                }
            }
            this._ranks[i11] = i12 + 1;
        }
        this._dimensions = internalParseCommaIntString((String) H2.f(1, arrayList));
    }

    private static int[] internalParseCommaIntString(String str) {
        ArrayList arrayList = new ArrayList();
        int i10 = 0;
        int i11 = 0;
        while (true) {
            int iIndexOf = str.indexOf(44, i11);
            if (iIndexOf < 0) {
                break;
            }
            arrayList.add(str.substring(i11, iIndexOf));
            i11 = iIndexOf + 1;
        }
        arrayList.add(str.substring(i11));
        int[] iArr = new int[arrayList.size()];
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            String strCollapse = XmlWhitespace.collapse((String) it.next(), 3);
            if (strCollapse.equals(CloudFilterItem.FILTER_TYPE_ALL) || strCollapse.equals("")) {
                iArr[i10] = -1;
            } else {
                try {
                    iArr[i10] = Integer.parseInt(strCollapse);
                } catch (Exception unused) {
                    throw new XmlValueOutOfRangeException("Malformed integer in SOAP array index");
                }
            }
            i10++;
        }
        return iArr;
    }

    public static SOAPArrayType newSoap12Array(QName qName, String str) {
        int[] iArr = EMPTY_INT_ARRAY;
        String[] strArrSplit = XmlWhitespace.collapse(str, 3).split(" ");
        int[] iArr2 = new int[strArrSplit.length];
        for (int i10 = 0; i10 < strArrSplit.length; i10++) {
            String str2 = strArrSplit[i10];
            if (i10 == 0 && str2.equals(CloudFilterItem.FILTER_TYPE_ALL)) {
                iArr2[i10] = -1;
            } else {
                try {
                    iArr2[i10] = Integer.parseInt(strArrSplit[i10]);
                } catch (Exception unused) {
                    throw new XmlValueOutOfRangeException();
                }
            }
        }
        SOAPArrayType sOAPArrayType = new SOAPArrayType();
        sOAPArrayType._ranks = iArr;
        sOAPArrayType._type = qName;
        sOAPArrayType._dimensions = iArr2;
        return sOAPArrayType;
    }

    public static int[] parseSoap11Index(String str) {
        String strCollapse = XmlWhitespace.collapse(str, 3);
        if (strCollapse.startsWith("[") && strCollapse.endsWith("]")) {
            return internalParseCommaIntString(S.i(strCollapse, 1, 1));
        }
        throw new IllegalArgumentException("Misformed SOAP 1.1 index: must be contained in braces []");
    }

    public boolean containsNestedArrays() {
        return this._ranks.length > 0;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!obj.getClass().equals(SOAPArrayType.class)) {
            return false;
        }
        SOAPArrayType sOAPArrayType = (SOAPArrayType) obj;
        if (!this._type.equals(sOAPArrayType._type) || this._ranks.length != sOAPArrayType._ranks.length || this._dimensions.length != sOAPArrayType._dimensions.length) {
            return false;
        }
        int i10 = 0;
        while (true) {
            int[] iArr = this._ranks;
            if (i10 >= iArr.length) {
                int i11 = 0;
                while (true) {
                    int[] iArr2 = this._dimensions;
                    if (i11 >= iArr2.length) {
                        return true;
                    }
                    if (iArr2[i11] != sOAPArrayType._dimensions[i11]) {
                        return false;
                    }
                    i11++;
                }
            } else {
                if (iArr[i10] != sOAPArrayType._ranks[i10]) {
                    return false;
                }
                i10++;
            }
        }
    }

    public int[] getDimensions() {
        int[] iArr = this._dimensions;
        int length = iArr.length;
        int[] iArr2 = new int[length];
        System.arraycopy(iArr, 0, iArr2, 0, length);
        return iArr2;
    }

    public QName getQName() {
        return this._type;
    }

    public int[] getRanks() {
        int[] iArr = this._ranks;
        int length = iArr.length;
        int[] iArr2 = new int[length];
        System.arraycopy(iArr, 0, iArr2, 0, length);
        return iArr2;
    }

    public int hashCode() {
        int iHashCode = this._type.hashCode();
        int[] iArr = this._dimensions;
        return iHashCode + iArr.length + this._ranks.length + (iArr.length != 0 ? iArr[0] : 0);
    }

    public boolean isSameRankAs(SOAPArrayType sOAPArrayType) {
        if (this._ranks.length != sOAPArrayType._ranks.length) {
            return false;
        }
        int i10 = 0;
        while (true) {
            int[] iArr = this._ranks;
            if (i10 >= iArr.length) {
                return this._dimensions.length == sOAPArrayType._dimensions.length;
            }
            if (iArr[i10] != sOAPArrayType._ranks[i10]) {
                return false;
            }
            i10++;
        }
    }

    public SOAPArrayType nestedArrayType() {
        if (!containsNestedArrays()) {
            throw new IllegalStateException();
        }
        SOAPArrayType sOAPArrayType = new SOAPArrayType();
        sOAPArrayType._type = this._type;
        int[] iArr = new int[this._ranks.length - 1];
        sOAPArrayType._ranks = iArr;
        int i10 = 0;
        System.arraycopy(this._ranks, 0, iArr, 0, iArr.length);
        sOAPArrayType._dimensions = new int[this._ranks[r5.length - 1]];
        while (true) {
            int[] iArr2 = sOAPArrayType._dimensions;
            if (i10 >= iArr2.length) {
                return sOAPArrayType;
            }
            iArr2[i10] = -1;
            i10++;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public String soap11DimensionString() {
        return soap11DimensionString(this._dimensions);
    }

    public String soap12DimensionString(int[] iArr) {
        StringBuffer stringBuffer = new StringBuffer();
        for (int i10 = 0; i10 < iArr.length; i10++) {
            if (i10 > 0) {
                stringBuffer.append(' ');
            }
            int i11 = iArr[i10];
            if (i11 >= 0) {
                stringBuffer.append(i11);
            }
        }
        return stringBuffer.toString();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public String soap11DimensionString(int[] iArr) {
        StringBuffer stringBuffer = new StringBuffer();
        for (int i10 = 0; i10 < this._ranks.length; i10++) {
            stringBuffer.append('[');
            for (int i11 = 1; i11 < this._ranks[i10]; i11++) {
                stringBuffer.append(',');
            }
            stringBuffer.append(']');
        }
        stringBuffer.append('[');
        for (int i12 = 0; i12 < iArr.length; i12++) {
            if (i12 > 0) {
                stringBuffer.append(',');
            }
            int i13 = iArr[i12];
            if (i13 >= 0) {
                stringBuffer.append(i13);
            }
        }
        stringBuffer.append(']');
        return stringBuffer.toString();
    }

    public SOAPArrayType(QName qName, String str) {
        int iIndexOf = str.indexOf(91);
        if (iIndexOf < 0) {
            this._type = qName;
            this._ranks = EMPTY_INT_ARRAY;
            String[] strArrSplit = XmlWhitespace.collapse(str, 3).split(" ");
            for (int i10 = 0; i10 < strArrSplit.length; i10++) {
                if (strArrSplit[i10].equals(CloudFilterItem.FILTER_TYPE_ALL)) {
                    this._dimensions[i10] = -1;
                } else {
                    try {
                        this._dimensions[i10] = Integer.parseInt(strArrSplit[i10]);
                    } catch (Exception unused) {
                        throw new XmlValueOutOfRangeException();
                    }
                }
            }
            return;
        }
        this._type = qName;
        initDimensions(str, iIndexOf);
    }

    public SOAPArrayType(SOAPArrayType sOAPArrayType, int[] iArr) {
        this._type = sOAPArrayType._type;
        int[] iArr2 = new int[sOAPArrayType._ranks.length + 1];
        this._ranks = iArr2;
        int[] iArr3 = sOAPArrayType._ranks;
        System.arraycopy(iArr2, 0, iArr3, 0, iArr3.length);
        this._ranks[r0.length - 1] = sOAPArrayType._dimensions.length;
        int[] iArr4 = new int[iArr.length];
        this._dimensions = iArr4;
        System.arraycopy(iArr, 0, iArr4, 0, iArr.length);
    }

    private SOAPArrayType() {
    }
}
