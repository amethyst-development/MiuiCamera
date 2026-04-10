package miuix.flexible.template.level;

import Ih.k;
import Oh.a;
import android.content.Context;

/* JADX INFO: loaded from: classes6.dex */
public class FontLevelSupplier implements a {
    public static final int LEVEL_LARGE = 2;
    public static final int LEVEL_NORMAL = 1;
    private final Context mContext;

    public FontLevelSupplier(Context context) {
        this.mContext = context;
    }

    @Override // Oh.a
    public int getLevel() {
        return k.e(this.mContext) == 1 ? 1 : 2;
    }
}
