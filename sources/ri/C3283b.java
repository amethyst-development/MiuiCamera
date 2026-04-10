package ri;

import A.N;
import android.graphics.Rect;
import androidx.annotation.NonNull;

/* JADX INFO: renamed from: ri.b, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes6.dex */
public final class C3283b implements Cloneable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f28064a;
    public int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f28065c;
    public int d;
    public int e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f28066f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f28067g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f28068h;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f28070j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f28071k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public boolean f28072l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public boolean f28073m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public int[][] f28074n;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public Rect f28078r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public int f28079s;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f28069i = 8388693;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public Rect f28075o = new Rect();

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public Rect f28076p = new Rect();

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public Rect f28077q = new Rect();

    /* JADX DEBUG: Method merged with bridge method: clone()Ljava/lang/Object; */
    @NonNull
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final C3283b clone() {
        try {
            C3283b c3283b = (C3283b) super.clone();
            c3283b.f28064a = this.f28064a;
            c3283b.b = this.b;
            c3283b.f28065c = this.f28065c;
            c3283b.d = this.d;
            c3283b.e = this.e;
            c3283b.f28066f = this.f28066f;
            c3283b.f28067g = this.f28067g;
            c3283b.f28068h = this.f28068h;
            c3283b.f28069i = this.f28069i;
            c3283b.f28070j = this.f28070j;
            c3283b.f28071k = this.f28071k;
            c3283b.f28072l = this.f28072l;
            c3283b.f28073m = this.f28073m;
            c3283b.f28074n = this.f28074n;
            Rect rect = this.f28075o;
            c3283b.f28075o = new Rect(rect.left, rect.top, rect.right, rect.bottom);
            Rect rect2 = this.f28076p;
            c3283b.f28076p = new Rect(rect2.left, rect2.top, rect2.right, rect2.bottom);
            Rect rect3 = this.f28077q;
            c3283b.f28077q = new Rect(rect3.left, rect3.top, rect3.right, rect3.bottom);
            c3283b.f28078r = this.f28078r;
            c3283b.f28079s = this.f28079s;
            return c3283b;
        } catch (CloneNotSupportedException e) {
            throw new RuntimeException(e);
        }
    }

    public final String toString() {
        String string;
        StringBuilder sb2 = new StringBuilder("PopupWindowSpec{mMaxWidth=");
        sb2.append(this.f28064a);
        sb2.append(", mMinWidth=");
        sb2.append(this.b);
        sb2.append(", mMaxHeight=");
        sb2.append(this.f28065c);
        sb2.append(", mMinHeight=");
        sb2.append(this.d);
        sb2.append(", mContentWidth=");
        sb2.append(this.e);
        sb2.append(", mContentHeight=");
        sb2.append(this.f28066f);
        sb2.append(", mFinalPopupWidth=");
        sb2.append(this.f28067g);
        sb2.append(", mFinalPopupHeight=");
        sb2.append(this.f28068h);
        sb2.append(", mGravity=");
        sb2.append(this.f28069i);
        sb2.append(", mUserOffsetX=");
        sb2.append(this.f28070j);
        sb2.append(", mUserOffsetY=");
        sb2.append(this.f28071k);
        sb2.append(", mOffsetXSet=");
        sb2.append(this.f28072l);
        sb2.append(", mOffsetYSet=");
        sb2.append(this.f28073m);
        sb2.append(", mItemViewBounds=");
        int[][] iArr = this.f28074n;
        if (iArr != null) {
            StringBuilder sb3 = new StringBuilder();
            for (int[] iArr2 : iArr) {
                sb3.append(String.format("{%d, %d},", Integer.valueOf(iArr2[0]), Integer.valueOf(iArr2[1])));
            }
            string = sb3.toString();
        } else {
            string = "null";
        }
        sb2.append(string);
        sb2.append(", mDecorViewBounds=");
        sb2.append(this.f28076p.flattenToString());
        sb2.append(", mAnchorViewBounds=");
        sb2.append(this.f28077q.flattenToString());
        sb2.append(", mSafeInsets=");
        sb2.append(this.f28078r.flattenToString());
        sb2.append(", layoutDirection=");
        return N.h(sb2, this.f28079s, '}');
    }
}
