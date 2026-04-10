package org.apache.xmlbeans.impl.piccolo.xml;

import org.apache.xmlbeans.impl.piccolo.util.IntStack;
import org.apache.xmlbeans.impl.piccolo.util.StringStack;

/* JADX INFO: loaded from: classes7.dex */
public class FastNamespaceSupport {
    public static final String XMLNS = "http://www.w3.org/XML/1998/namespace";
    private String defaultURI;
    private int defaultURIContexts;
    private int prefixCount;
    private int prefixPos;
    private String[] prefixes = new String[20];
    private String[] uris = new String[20];
    private StringStack defaultURIs = new StringStack(20);
    private IntStack contextPrefixCounts = new IntStack(20);
    private IntStack defaultURIContextCounts = new IntStack(20);

    public FastNamespaceSupport() {
        reset();
    }

    public void declarePrefix(String str, String str2) {
        if (str.length() == 0) {
            int i10 = this.defaultURIContexts - 1;
            this.defaultURIContexts = i10;
            this.defaultURIContextCounts.push(i10);
            this.defaultURIs.push(this.defaultURI);
            this.defaultURIContexts = 0;
            this.defaultURI = str2;
            return;
        }
        int i11 = 0;
        while (true) {
            int i12 = this.prefixCount;
            if (i11 >= i12) {
                int i13 = this.prefixPos + 1;
                this.prefixPos = i13;
                this.prefixCount = i12 + 1;
                String[] strArr = this.prefixes;
                if (i13 >= strArr.length) {
                    int length = strArr.length;
                    int i14 = length * 2;
                    String[] strArr2 = new String[i14];
                    String[] strArr3 = new String[i14];
                    System.arraycopy(strArr, 0, strArr2, 0, length);
                    System.arraycopy(this.uris, 0, strArr3, 0, length);
                    this.prefixes = strArr2;
                    this.uris = strArr3;
                }
                String[] strArr4 = this.prefixes;
                int i15 = this.prefixPos;
                strArr4[i15] = str;
                this.uris[i15] = str2;
                return;
            }
            String[] strArr5 = this.prefixes;
            int i16 = this.prefixPos;
            if (str == strArr5[i16 - i11]) {
                this.uris[i16 - i11] = str2;
                return;
            }
            i11++;
        }
    }

    public String getContextPrefix(int i10) {
        return (i10 == this.prefixCount && this.defaultURIContexts == 0 && this.defaultURI != "") ? "" : this.prefixes[this.prefixPos - i10];
    }

    public int getContextSize() {
        return this.prefixCount + ((this.defaultURIContexts != 0 || this.defaultURI == "") ? 0 : 1);
    }

    public String getContextURI(int i10) {
        String str;
        return (i10 == this.prefixCount && this.defaultURIContexts == 0 && (str = this.defaultURI) != "") ? str : this.uris[this.prefixPos - i10];
    }

    public String getDefaultURI() {
        return this.defaultURI;
    }

    public String getURI(String str) {
        if (str == null || str.length() == 0) {
            return this.defaultURI;
        }
        if (str == "xml") {
            return "http://www.w3.org/XML/1998/namespace";
        }
        for (int i10 = this.prefixPos; i10 >= 0; i10--) {
            if (str == this.prefixes[i10]) {
                return this.uris[i10];
            }
        }
        return "";
    }

    public void popContext() {
        int i10 = this.defaultURIContexts;
        if (i10 <= 0) {
            this.defaultURIContexts = this.defaultURIContextCounts.pop();
            this.defaultURI = this.defaultURIs.pop();
        } else {
            this.defaultURIContexts = i10 - 1;
        }
        this.prefixPos -= this.prefixCount;
        this.prefixCount = this.contextPrefixCounts.pop();
    }

    public String[] processName(String str, String[] strArr, boolean z4) {
        int iIndexOf = str.indexOf(58);
        strArr[2] = str;
        if (iIndexOf < 0) {
            strArr[1] = str;
            if (z4) {
                strArr[0] = "";
            } else {
                strArr[0] = this.defaultURI;
            }
            return strArr;
        }
        String strSubstring = str.substring(0, iIndexOf);
        strArr[1] = str.substring(iIndexOf + 1);
        String uri = getURI(strSubstring);
        strArr[0] = uri;
        if (uri == "") {
            return null;
        }
        return strArr;
    }

    public void pushContext() {
        this.defaultURIContexts++;
        this.contextPrefixCounts.push(this.prefixCount);
        this.prefixCount = 0;
    }

    public void reset() {
        this.defaultURIs.clear();
        this.contextPrefixCounts.clear();
        this.defaultURIContextCounts.clear();
        this.prefixPos = -1;
        this.defaultURI = "";
        this.prefixCount = 0;
        this.defaultURIContexts = 0;
    }
}
