package org.apache.xmlbeans.impl.piccolo.xml;

import A.X;
import androidx.appcompat.widget.a;
import org.xml.sax.AttributeList;
import org.xml.sax.Attributes;
import org.xml.sax.SAXException;

/* JADX INFO: loaded from: classes7.dex */
public final class AttributesHolder implements Attributes, AttributeList {
    protected String[] data;
    protected int length;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public AttributesHolder() {
        this.length = 0;
        this.data = null;
    }

    private void badIndex(int i10) throws ArrayIndexOutOfBoundsException {
        throw new ArrayIndexOutOfBoundsException(a.f("Attempt to modify attribute at illegal index: ", i10));
    }

    private void ensureCapacity(int i10) {
        int length;
        if (i10 <= 0) {
            return;
        }
        String[] strArr = this.data;
        if (strArr == null || strArr.length == 0) {
            length = 25;
        } else if (strArr.length >= i10 * 5) {
            return;
        } else {
            length = strArr.length;
        }
        while (length < i10 * 5) {
            length *= 2;
        }
        String[] strArr2 = new String[length];
        int i11 = this.length;
        if (i11 > 0) {
            System.arraycopy(this.data, 0, strArr2, 0, i11 * 5);
        }
        this.data = strArr2;
    }

    public void addAndCheckAttribute(String str, String str2, String str3, String str4, String str5) throws SAXException {
        for (int i10 = 0; i10 < this.length; i10++) {
            if (this.data[(i10 * 5) + 2] == str3) {
                throw new FatalParsingException(X.i("duplicate attribute '", str3, "'"));
            }
        }
        addAttribute(str, str2, str3, str4, str5);
    }

    public void addAttribute(String str, String str2, String str3, String str4, String str5) {
        ensureCapacity(this.length + 1);
        String[] strArr = this.data;
        int i10 = this.length;
        strArr[i10 * 5] = str;
        strArr[(i10 * 5) + 1] = str2;
        strArr[(i10 * 5) + 2] = str3;
        strArr[(i10 * 5) + 3] = str4;
        strArr[(i10 * 5) + 4] = str5;
        this.length = i10 + 1;
    }

    public void clear() {
        this.length = 0;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // org.xml.sax.Attributes
    public int getIndex(String str, String str2) {
        int i10 = this.length * 5;
        for (int i11 = 0; i11 < i10; i11 += 5) {
            if (this.data[i11].equals(str) && this.data[i11 + 1].equals(str2)) {
                return i11 / 5;
            }
        }
        return -1;
    }

    @Override // org.xml.sax.Attributes, org.xml.sax.AttributeList
    public int getLength() {
        return this.length;
    }

    @Override // org.xml.sax.Attributes
    public String getLocalName(int i10) {
        if (i10 < 0 || i10 >= this.length) {
            return null;
        }
        return this.data[(i10 * 5) + 1];
    }

    @Override // org.xml.sax.AttributeList
    public String getName(int i10) {
        return getQName(i10);
    }

    @Override // org.xml.sax.Attributes
    public String getQName(int i10) {
        if (i10 < 0 || i10 >= this.length) {
            return null;
        }
        return this.data[(i10 * 5) + 2];
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // org.xml.sax.Attributes, org.xml.sax.AttributeList
    public String getType(int i10) {
        if (i10 < 0 || i10 >= this.length) {
            return null;
        }
        return this.data[(i10 * 5) + 3];
    }

    @Override // org.xml.sax.Attributes
    public String getURI(int i10) {
        if (i10 < 0 || i10 >= this.length) {
            return null;
        }
        return this.data[i10 * 5];
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // org.xml.sax.Attributes, org.xml.sax.AttributeList
    public String getValue(int i10) {
        if (i10 < 0 || i10 >= this.length) {
            return null;
        }
        return this.data[(i10 * 5) + 4];
    }

    public void removeAttribute(int i10) {
        int i11;
        if (i10 < 0 || i10 >= (i11 = this.length)) {
            badIndex(i10);
            return;
        }
        String[] strArr = this.data;
        int i12 = i10 * 5;
        strArr[i12] = null;
        strArr[i12 + 1] = null;
        strArr[i12 + 2] = null;
        strArr[i12 + 3] = null;
        strArr[i12 + 4] = null;
        if (i10 < i11 - 1) {
            System.arraycopy(strArr, (i10 + 1) * 5, strArr, i12, ((i11 - i10) - 1) * 5);
        }
        this.length--;
    }

    public void setAttribute(int i10, String str, String str2, String str3, String str4, String str5) {
        if (i10 < 0 || i10 >= this.length) {
            badIndex(i10);
            return;
        }
        String[] strArr = this.data;
        int i11 = i10 * 5;
        strArr[i11] = str;
        strArr[i11 + 1] = str2;
        strArr[i11 + 2] = str3;
        strArr[i11 + 3] = str4;
        strArr[i11 + 4] = str5;
    }

    public void setAttributes(Attributes attributes) {
        clear();
        int length = attributes.getLength();
        this.length = length;
        if (length > 0) {
            this.data = new String[length * 5];
            for (int i10 = 0; i10 < this.length; i10++) {
                int i11 = i10 * 5;
                this.data[i11] = attributes.getURI(i10);
                this.data[i11 + 1] = attributes.getLocalName(i10);
                this.data[i11 + 2] = attributes.getQName(i10);
                this.data[i11 + 3] = attributes.getType(i10);
                this.data[i11 + 4] = attributes.getValue(i10);
            }
        }
    }

    public void setLocalName(int i10, String str) {
        if (i10 < 0 || i10 >= this.length) {
            badIndex(i10);
        } else {
            this.data[(i10 * 5) + 1] = str;
        }
    }

    public void setQName(int i10, String str) {
        if (i10 < 0 || i10 >= this.length) {
            badIndex(i10);
        } else {
            this.data[(i10 * 5) + 2] = str;
        }
    }

    public void setType(int i10, String str) {
        if (i10 < 0 || i10 >= this.length) {
            badIndex(i10);
        } else {
            this.data[(i10 * 5) + 3] = str;
        }
    }

    public void setURI(int i10, String str) {
        if (i10 < 0 || i10 >= this.length) {
            badIndex(i10);
        } else {
            this.data[i10 * 5] = str;
        }
    }

    public void setValue(int i10, String str) {
        if (i10 < 0 || i10 >= this.length) {
            badIndex(i10);
        } else {
            this.data[(i10 * 5) + 4] = str;
        }
    }

    @Override // org.xml.sax.Attributes
    public String getType(String str, String str2) {
        int i10 = this.length * 5;
        for (int i11 = 0; i11 < i10; i11 += 5) {
            if (this.data[i11].equals(str) && this.data[i11 + 1].equals(str2)) {
                return this.data[i11 + 3];
            }
        }
        return null;
    }

    @Override // org.xml.sax.Attributes
    public String getValue(String str, String str2) {
        int i10 = this.length * 5;
        for (int i11 = 0; i11 < i10; i11 += 5) {
            if (this.data[i11].equals(str) && this.data[i11 + 1].equals(str2)) {
                return this.data[i11 + 4];
            }
        }
        return null;
    }

    public AttributesHolder(Attributes attributes) {
        setAttributes(attributes);
    }

    @Override // org.xml.sax.Attributes
    public int getIndex(String str) {
        int i10 = this.length * 5;
        for (int i11 = 0; i11 < i10; i11 += 5) {
            if (this.data[i11 + 2].equals(str)) {
                return i11 / 5;
            }
        }
        return -1;
    }

    @Override // org.xml.sax.Attributes, org.xml.sax.AttributeList
    public String getType(String str) {
        int i10 = this.length * 5;
        for (int i11 = 0; i11 < i10; i11 += 5) {
            if (this.data[i11 + 2].equals(str)) {
                return this.data[i11 + 3];
            }
        }
        return null;
    }

    @Override // org.xml.sax.Attributes, org.xml.sax.AttributeList
    public String getValue(String str) {
        int i10 = this.length * 5;
        for (int i11 = 0; i11 < i10; i11 += 5) {
            if (this.data[i11 + 2].equals(str)) {
                return this.data[i11 + 4];
            }
        }
        return null;
    }
}
