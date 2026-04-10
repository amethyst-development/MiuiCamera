package org.openxmlformats.schemas.spreadsheetml.x2006.main;

import com.google.android.exoplayer2.text.ttml.TtmlNode;
import org.apache.xmlbeans.StringEnumAbstractBase;

/* JADX INFO: loaded from: classes8.dex */
public final class STPhoneticAlignment$Enum extends StringEnumAbstractBase {
    static final int INT_CENTER = 3;
    static final int INT_DISTRIBUTED = 4;
    static final int INT_LEFT = 2;
    static final int INT_NO_CONTROL = 1;
    private static final long serialVersionUID = 1;
    public static final StringEnumAbstractBase.Table table = new StringEnumAbstractBase.Table(new STPhoneticAlignment$Enum[]{new STPhoneticAlignment$Enum("noControl", 1), new STPhoneticAlignment$Enum(TtmlNode.LEFT, 2), new STPhoneticAlignment$Enum(TtmlNode.CENTER, 3), new STPhoneticAlignment$Enum("distributed", 4)});

    private STPhoneticAlignment$Enum(String str, int i10) {
        super(str, i10);
    }

    public static STPhoneticAlignment$Enum forInt(int i10) {
        return (STPhoneticAlignment$Enum) table.forInt(i10);
    }

    public static STPhoneticAlignment$Enum forString(String str) {
        return (STPhoneticAlignment$Enum) table.forString(str);
    }

    private Object readResolve() {
        return forInt(intValue());
    }
}
