package org.openxmlformats.schemas.spreadsheetml.x2006.main;

import org.apache.xmlbeans.StringEnumAbstractBase;

/* JADX INFO: loaded from: classes8.dex */
public final class STUpdateLinks$Enum extends StringEnumAbstractBase {
    static final int INT_ALWAYS = 3;
    static final int INT_NEVER = 2;
    static final int INT_USER_SET = 1;
    private static final long serialVersionUID = 1;
    public static final StringEnumAbstractBase.Table table = new StringEnumAbstractBase.Table(new STUpdateLinks$Enum[]{new STUpdateLinks$Enum("userSet", 1), new STUpdateLinks$Enum("never", 2), new STUpdateLinks$Enum("always", 3)});

    private STUpdateLinks$Enum(String str, int i10) {
        super(str, i10);
    }

    public static STUpdateLinks$Enum forInt(int i10) {
        return (STUpdateLinks$Enum) table.forInt(i10);
    }

    public static STUpdateLinks$Enum forString(String str) {
        return (STUpdateLinks$Enum) table.forString(str);
    }

    private Object readResolve() {
        return forInt(intValue());
    }
}
