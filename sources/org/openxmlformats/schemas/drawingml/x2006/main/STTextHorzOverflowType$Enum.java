package org.openxmlformats.schemas.drawingml.x2006.main;

import org.apache.xmlbeans.StringEnumAbstractBase;

/* JADX INFO: loaded from: classes6.dex */
public final class STTextHorzOverflowType$Enum extends StringEnumAbstractBase {
    static final int INT_CLIP = 2;
    static final int INT_OVERFLOW = 1;
    private static final long serialVersionUID = 1;
    public static final StringEnumAbstractBase.Table table = new StringEnumAbstractBase.Table(new STTextHorzOverflowType$Enum[]{new STTextHorzOverflowType$Enum("overflow", 1), new STTextHorzOverflowType$Enum("clip", 2)});

    private STTextHorzOverflowType$Enum(String str, int i10) {
        super(str, i10);
    }

    public static STTextHorzOverflowType$Enum forInt(int i10) {
        return (STTextHorzOverflowType$Enum) table.forInt(i10);
    }

    public static STTextHorzOverflowType$Enum forString(String str) {
        return (STTextHorzOverflowType$Enum) table.forString(str);
    }

    private Object readResolve() {
        return forInt(intValue());
    }
}
