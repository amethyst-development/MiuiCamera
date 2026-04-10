package miuix.appcompat.app;

import A.Q;
import androidx.annotation.NonNull;

/* JADX INFO: loaded from: classes6.dex */
public final class o {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f24717a;
    public int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f24718c;
    public int d;
    public boolean e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f24719f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f24720g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f24721h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public boolean f24722i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public boolean f24723j;

    @NonNull
    public final String toString() {
        StringBuilder sb2 = new StringBuilder("ButtonScrollSpec{mButtonFVHeight=");
        sb2.append(this.f24717a);
        sb2.append(", mButtonPanelHeight=");
        sb2.append(this.b);
        sb2.append(", mWindowHeight=");
        sb2.append(this.f24718c);
        sb2.append(", mTopPanelHeight=");
        sb2.append(this.d);
        sb2.append(", mIsFlipTiny=");
        sb2.append(this.e);
        sb2.append(", mWindowOrientation=");
        sb2.append(this.f24719f);
        sb2.append(", mVisibleButtonCount=");
        sb2.append(this.f24720g);
        sb2.append(", mRootViewSizeYDp=");
        sb2.append(this.f24721h);
        sb2.append(", mIsLargeFont=");
        sb2.append(this.f24722i);
        sb2.append(", mHasListView = ");
        return Q.g(sb2, this.f24723j, '}');
    }
}
