package org.apache.xmlbeans;

import java.util.HashMap;

/* JADX INFO: loaded from: classes7.dex */
public class XmlOptionCharEscapeMap {
    public static final int DECIMAL = 1;
    public static final int HEXADECIMAL = 2;
    public static final int PREDEF_ENTITY = 0;
    private static final HashMap _predefEntities;
    private HashMap _charMap = new HashMap();

    static {
        HashMap map = new HashMap();
        _predefEntities = map;
        map.put(new Character('<'), "&lt;");
        map.put(new Character('>'), "&gt;");
        map.put(new Character('&'), "&amp;");
        map.put(new Character('\''), "&apos;");
        map.put(new Character('\"'), "&quot;");
    }

    public void addMapping(char c6, int i10) throws XmlException {
        Character ch = new Character(c6);
        if (i10 == 0) {
            String str = (String) _predefEntities.get(ch);
            if (str == null) {
                throw new XmlException("XmlOptionCharEscapeMap.addMapping(): the PREDEF_ENTITY mode can only be used for the following characters: <, >, &, \" and '");
            }
            this._charMap.put(ch, str);
            return;
        }
        if (i10 == 1) {
            HashMap map = this._charMap;
            StringBuffer stringBuffer = new StringBuffer("&#");
            stringBuffer.append((int) c6);
            stringBuffer.append(";");
            map.put(ch, stringBuffer.toString());
            return;
        }
        if (i10 != 2) {
            throw new XmlException("XmlOptionCharEscapeMap.addMapping(): mode must be PREDEF_ENTITY, DECIMAL or HEXADECIMAL");
        }
        String hexString = Integer.toHexString(c6);
        HashMap map2 = this._charMap;
        StringBuffer stringBuffer2 = new StringBuffer("&#x");
        stringBuffer2.append(hexString);
        stringBuffer2.append(";");
        map2.put(ch, stringBuffer2.toString());
    }

    public void addMappings(char c6, char c10, int i10) throws XmlException {
        if (c6 > c10) {
            throw new XmlException("XmlOptionCharEscapeMap.addMappings(): ch1 must be <= ch2");
        }
        while (c6 <= c10) {
            addMapping(c6, i10);
            c6 = (char) (c6 + 1);
        }
    }

    public boolean containsChar(char c6) {
        return this._charMap.containsKey(new Character(c6));
    }

    public String getEscapedString(char c6) {
        return (String) this._charMap.get(new Character(c6));
    }
}
