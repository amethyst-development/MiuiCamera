package Yg;

import A.C0594m2;
import android.content.res.ColorStateList;
import android.text.TextUtils;
import kotlin.jvm.internal.l;

/* JADX INFO: loaded from: classes6.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public String f10390a;
    public int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public ColorStateList f10391c;
    public float d;
    public String e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f10392f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f10393g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f10394h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f10395i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f10396j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public TextUtils.TruncateAt f10397k;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public c() {
        this(0);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c)) {
            return false;
        }
        c cVar = (c) obj;
        return l.a(this.f10390a, cVar.f10390a) && this.b == cVar.b && l.a(this.f10391c, cVar.f10391c) && Float.compare(this.d, cVar.d) == 0 && l.a(this.e, cVar.e) && this.f10392f == cVar.f10392f && this.f10393g == cVar.f10393g && this.f10394h == cVar.f10394h && this.f10395i == cVar.f10395i && this.f10396j == cVar.f10396j && this.f10397k == cVar.f10397k;
    }

    public final int hashCode() {
        String str = this.f10390a;
        int iA = C0594m2.a(this.b, (str == null ? 0 : str.hashCode()) * 31, 31);
        ColorStateList colorStateList = this.f10391c;
        int iHashCode = (Float.hashCode(this.d) + ((iA + (colorStateList == null ? 0 : colorStateList.hashCode())) * 31)) * 31;
        String str2 = this.e;
        int iA2 = C0594m2.a(this.f10396j, C0594m2.a(this.f10395i, C0594m2.a(this.f10394h, C0594m2.a(this.f10393g, C0594m2.a(this.f10392f, (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31, 31), 31), 31), 31), 31);
        TextUtils.TruncateAt truncateAt = this.f10397k;
        return iA2 + (truncateAt != null ? truncateAt.hashCode() : 0);
    }

    public final String toString() {
        return "TextViewAttributes(text=" + this.f10390a + ", textColor=" + this.b + ", colorStateList=" + this.f10391c + ", textSize=" + this.d + ", textFontFamily=" + this.e + ", textFontWeight=" + this.f10392f + ", maxLines=" + this.f10393g + ", autoSizeMaxTextSize=" + this.f10394h + ", autoSizeMinTextSize=" + this.f10395i + ", autoSizePresetSizeId=" + this.f10396j + ", ellipsize=" + this.f10397k + ')';
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public c(int i10) {
        this.f10390a = "";
        this.b = 0;
        this.f10391c = null;
        this.d = 0.0f;
        this.e = "";
        this.f10392f = 0;
        this.f10393g = 0;
        this.f10394h = 0;
        this.f10395i = 0;
        this.f10396j = 0;
        this.f10397k = null;
    }
}
