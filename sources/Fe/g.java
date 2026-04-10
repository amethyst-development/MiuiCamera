package Fe;

import A.C0644w3;
import androidx.annotation.NonNull;
import java.util.Locale;

/* JADX INFO: loaded from: classes6.dex */
public final class g extends A5.a {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public String f2940c;
    public boolean d;
    public int e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f2941f;

    @Override // A5.a
    @NonNull
    public final String toString() {
        Locale locale = Locale.ENGLISH;
        String str = this.f2940c;
        boolean z4 = this.d;
        int i10 = this.f2941f;
        int i11 = this.e;
        StringBuilder sb2 = new StringBuilder("[SoftLightRingRendererAttribute] mLookupTableName:(");
        sb2.append(str);
        sb2.append("),mNeedFlip:(");
        sb2.append(z4);
        sb2.append("),mDisplayHeight:(");
        return C0644w3.k(sb2, i10, "),mBottomHeight:(", i11, ")");
    }
}
