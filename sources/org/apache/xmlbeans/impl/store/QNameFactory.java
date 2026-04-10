package org.apache.xmlbeans.impl.store;

import javax.xml.namespace.QName;

/* JADX INFO: loaded from: classes7.dex */
public interface QNameFactory {
    QName getQName(String str, String str2);

    QName getQName(String str, String str2, String str3);

    QName getQName(char[] cArr, int i10, int i11, char[] cArr2, int i12, int i13);

    QName getQName(char[] cArr, int i10, int i11, char[] cArr2, int i12, int i13, char[] cArr3, int i14, int i15);
}
