package org.apache.xmlbeans.impl.soap;

import java.util.Iterator;
import java.util.Vector;

/* JADX INFO: loaded from: classes7.dex */
public class MimeHeaders {
    protected Vector headers = new Vector();

    public class MatchingIterator implements Iterator {
        private Iterator iterator;
        private boolean match;
        private String[] names;
        private Object nextHeader;

        public MatchingIterator(String[] strArr, boolean z4) {
            this.match = z4;
            this.names = strArr;
            this.iterator = MimeHeaders.this.headers.iterator();
        }

        private Object nextMatch() {
            while (this.iterator.hasNext()) {
                MimeHeader mimeHeader = (MimeHeader) this.iterator.next();
                if (this.names == null) {
                    if (this.match) {
                        return null;
                    }
                    return mimeHeader;
                }
                int i10 = 0;
                while (true) {
                    if (i10 < this.names.length) {
                        if (!mimeHeader.getName().equalsIgnoreCase(this.names[i10])) {
                            i10++;
                        } else if (this.match) {
                            return mimeHeader;
                        }
                    } else if (!this.match) {
                        return mimeHeader;
                    }
                }
            }
            return null;
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            if (this.nextHeader == null) {
                this.nextHeader = nextMatch();
            }
            return this.nextHeader != null;
        }

        @Override // java.util.Iterator
        public Object next() {
            Object obj = this.nextHeader;
            if (obj != null) {
                this.nextHeader = null;
                return obj;
            }
            if (hasNext()) {
                return this.nextHeader;
            }
            return null;
        }

        @Override // java.util.Iterator
        public void remove() {
            this.iterator.remove();
        }
    }

    public void addHeader(String str, String str2) {
        if (str == null || str.equals("")) {
            throw new IllegalArgumentException("Illegal MimeHeader name");
        }
        for (int size = this.headers.size() - 1; size >= 0; size--) {
            if (((MimeHeader) this.headers.elementAt(size)).getName().equalsIgnoreCase(str)) {
                this.headers.insertElementAt(new MimeHeader(str, str2), size + 1);
                return;
            }
        }
        this.headers.addElement(new MimeHeader(str, str2));
    }

    public Iterator getAllHeaders() {
        return this.headers.iterator();
    }

    public String[] getHeader(String str) {
        Vector vector = new Vector();
        for (int i10 = 0; i10 < this.headers.size(); i10++) {
            MimeHeader mimeHeader = (MimeHeader) this.headers.elementAt(i10);
            if (mimeHeader.getName().equalsIgnoreCase(str) && mimeHeader.getValue() != null) {
                vector.addElement(mimeHeader.getValue());
            }
        }
        if (vector.size() == 0) {
            return null;
        }
        String[] strArr = new String[vector.size()];
        vector.copyInto(strArr);
        return strArr;
    }

    public Iterator getMatchingHeaders(String[] strArr) {
        return new MatchingIterator(strArr, true);
    }

    public Iterator getNonMatchingHeaders(String[] strArr) {
        return new MatchingIterator(strArr, false);
    }

    public void removeAllHeaders() {
        this.headers.removeAllElements();
    }

    public void removeHeader(String str) {
        int i10 = 0;
        while (i10 < this.headers.size()) {
            if (((MimeHeader) this.headers.elementAt(i10)).getName().equalsIgnoreCase(str)) {
                this.headers.removeElementAt(i10);
                i10--;
            }
            i10++;
        }
    }

    public void setHeader(String str, String str2) {
        if (str == null || str.equals("")) {
            throw new IllegalArgumentException("Illegal MimeHeader name");
        }
        int i10 = 0;
        boolean z4 = false;
        while (i10 < this.headers.size()) {
            MimeHeader mimeHeader = (MimeHeader) this.headers.elementAt(i10);
            if (mimeHeader.getName().equalsIgnoreCase(str)) {
                if (z4) {
                    this.headers.removeElementAt(i10);
                    i10--;
                } else {
                    this.headers.setElementAt(new MimeHeader(mimeHeader.getName(), str2), i10);
                    z4 = true;
                }
            }
            i10++;
        }
        if (z4) {
            return;
        }
        addHeader(str, str2);
    }
}
