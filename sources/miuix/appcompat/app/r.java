package miuix.appcompat.app;

import A.Q;
import androidx.annotation.NonNull;

/* JADX INFO: loaded from: classes6.dex */
public final class r {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f24739a;
    public boolean b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f24740c;
    public boolean d;
    public int e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f24741f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f24742g;

    @NonNull
    public final String toString() {
        StringBuilder sb2 = new StringBuilder("PanelWidthSpec{mUseLandscapeLayout=");
        sb2.append(this.f24739a);
        sb2.append(", mIsLandscapeWindow=");
        sb2.append(this.b);
        sb2.append(", mIsCarWithScreen=");
        sb2.append(this.f24740c);
        sb2.append(", mMarkLandscapeWindow=");
        sb2.append(this.d);
        sb2.append(", mUsableWindowWidthDp=");
        sb2.append(this.e);
        sb2.append(", mScreenMinorSize=");
        sb2.append(this.f24741f);
        sb2.append(", mIsDebugMode=");
        return Q.g(sb2, this.f24742g, '}');
    }
}
