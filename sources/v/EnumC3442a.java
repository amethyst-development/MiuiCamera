package v;

import com.iqiyi.android.qigsaw.core.common.SplitConstants;

/* JADX INFO: renamed from: v.a, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public enum EnumC3442a {
    JSON(SplitConstants.DOT_JSON),
    ZIP(SplitConstants.DOT_ZIP);


    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f28924a;

    EnumC3442a(String str) {
        this.f28924a = str;
    }

    @Override // java.lang.Enum
    public final String toString() {
        return this.f28924a;
    }
}
