package com.bumptech.glide.load.engine.bitmap_recycle;

import androidx.constraintlayout.core.a;
import java.util.Map;
import java.util.TreeMap;
import org.apache.xmlbeans.impl.common.NameUtil;

/* JADX INFO: loaded from: classes2.dex */
class PrettyPrintTreeMap<K, V> extends TreeMap<K, V> {
    @Override // java.util.AbstractMap
    public String toString() {
        StringBuilder sbG = a.g("( ");
        for (Map.Entry<K, V> entry : entrySet()) {
            sbG.append('{');
            sbG.append(entry.getKey());
            sbG.append(NameUtil.COLON);
            sbG.append(entry.getValue());
            sbG.append("}, ");
        }
        if (!isEmpty()) {
            sbG.replace(sbG.length() - 2, sbG.length(), "");
        }
        sbG.append(" )");
        return sbG.toString();
    }
}
