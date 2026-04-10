package org.apache.xmlbeans;

import A.C0542c0;
import javax.xml.namespace.QName;

/* JADX INFO: loaded from: classes7.dex */
public final class QNameCache {
    static final /* synthetic */ boolean $assertionsDisabled;
    private static final float DEFAULT_LOAD = 0.7f;
    static /* synthetic */ Class class$org$apache$xmlbeans$QNameCache;
    private int hashmask;
    private final float loadFactor;
    private int numEntries;
    private QName[] table;
    private int threshold;

    static {
        if (class$org$apache$xmlbeans$QNameCache == null) {
            class$org$apache$xmlbeans$QNameCache = class$("org.apache.xmlbeans.QNameCache");
        }
        $assertionsDisabled = true;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public QNameCache(int i10, float f10) {
        this.numEntries = 0;
        boolean z4 = $assertionsDisabled;
        if (!z4 && i10 <= 0) {
            throw new AssertionError();
        }
        if (!z4 && (f10 <= 0.0f || f10 >= 1.0f)) {
            throw new AssertionError();
        }
        int i11 = 16;
        while (i11 < i10) {
            i11 <<= 1;
        }
        this.loadFactor = f10;
        this.hashmask = i11 - 1;
        this.threshold = (int) (i11 * f10);
        this.table = new QName[i11];
    }

    public static /* synthetic */ Class class$(String str) throws Throwable {
        try {
            return Class.forName(str);
        } catch (ClassNotFoundException e) {
            throw C0542c0.l(e);
        }
    }

    private static boolean equals(QName qName, String str, String str2, String str3) {
        return qName.getLocalPart().equals(str2) && qName.getNamespaceURI().equals(str) && qName.getPrefix().equals(str3);
    }

    private static int hash(String str, String str2, String str3) {
        return str2.hashCode() + (str3.hashCode() << 10) + (str.hashCode() << 5);
    }

    private void rehash() {
        int i10;
        int length = this.table.length * 2;
        QName[] qNameArr = new QName[length];
        int i11 = length - 1;
        int i12 = 0;
        while (true) {
            QName[] qNameArr2 = this.table;
            if (i12 >= qNameArr2.length) {
                this.table = qNameArr;
                this.hashmask = i11;
                this.threshold = (int) (length * this.loadFactor);
                return;
            }
            QName qName = qNameArr2[i12];
            if (qName != null) {
                int iHash = hash(qName.getNamespaceURI(), qName.getLocalPart(), qName.getPrefix());
                while (true) {
                    i10 = iHash & i11;
                    if (qNameArr[i10] == null) {
                        break;
                    } else {
                        iHash = i10 - 1;
                    }
                }
                qNameArr[i10] = qName;
            }
            i12++;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public QName getName(String str, String str2) {
        return getName(str, str2, "");
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public QName getName(String str, String str2, String str3) {
        if (!$assertionsDisabled && str2 == null) {
            throw new AssertionError();
        }
        if (str == null) {
            str = "";
        }
        if (str3 == null) {
            str3 = "";
        }
        int iHash = hash(str, str2, str3);
        int i10 = this.hashmask;
        while (true) {
            int i11 = iHash & i10;
            QName qName = this.table[i11];
            if (qName == null) {
                int i12 = this.numEntries + 1;
                this.numEntries = i12;
                if (i12 >= this.threshold) {
                    rehash();
                }
                QName[] qNameArr = this.table;
                QName qName2 = new QName(str, str2, str3);
                qNameArr[i11] = qName2;
                return qName2;
            }
            if (equals(qName, str, str2, str3)) {
                return qName;
            }
            iHash = i11 - 1;
            i10 = this.hashmask;
        }
    }

    public QNameCache(int i10) {
        this(i10, 0.7f);
    }
}
