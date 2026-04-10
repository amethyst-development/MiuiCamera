package org.openxmlformats.schemas.wordprocessingml.x2006.main;

import com.google.android.exoplayer2.text.ttml.TtmlNode;
import org.apache.xmlbeans.StringEnumAbstractBase;

/* JADX INFO: loaded from: classes8.dex */
public final class STHeightRule$Enum extends StringEnumAbstractBase {
    static final int INT_AT_LEAST = 3;
    static final int INT_AUTO = 1;
    static final int INT_EXACT = 2;
    private static final long serialVersionUID = 1;
    public static final StringEnumAbstractBase.Table table = new StringEnumAbstractBase.Table(new STHeightRule$Enum[]{new STHeightRule$Enum(TtmlNode.TEXT_EMPHASIS_AUTO, 1), new STHeightRule$Enum("exact", 2), new STHeightRule$Enum("atLeast", 3)});

    private STHeightRule$Enum(String str, int i10) {
        super(str, i10);
    }

    public static STHeightRule$Enum forInt(int i10) {
        return (STHeightRule$Enum) table.forInt(i10);
    }

    public static STHeightRule$Enum forString(String str) {
        return (STHeightRule$Enum) table.forString(str);
    }

    private Object readResolve() {
        return forInt(intValue());
    }
}
