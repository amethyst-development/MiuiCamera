package V1;

import V1.C1051b;
import android.content.Context;
import android.widget.RelativeLayout;
import com.android.camera.R;

/* JADX INFO: loaded from: classes2.dex */
public final class n extends C1051b {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f8933c;
    public boolean d;
    public boolean e;

    public static class a extends C1051b.a {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public boolean f8934c;
        public boolean d;

        public a() {
            this.b = 195;
        }

        public final n a() {
            n nVar = new n(this);
            nVar.f8933c = this.b;
            nVar.d = this.d;
            nVar.e = this.f8934c;
            return nVar;
        }
    }

    @Override // V1.C1051b
    public final RelativeLayout.LayoutParams a(Context context, int i10, boolean z4) {
        return C1054e.b(context, i10, this.d);
    }

    @Override // V1.C1051b
    public final float b(Context context) {
        return -context.getResources().getDimensionPixelSize(R.dimen.dsh);
    }
}
