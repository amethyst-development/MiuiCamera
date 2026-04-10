package J;

import A.G;
import A.H;
import A3.C0668c;
import A3.C0736w;
import V3.InterfaceC1058a;
import android.graphics.Rect;
import android.location.Location;
import android.text.TextUtils;
import android.util.Size;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import com.android.camera.R;
import com.android.camera.log.Log;
import e0.q;
import java.util.Locale;
import q3.b;
import s0.C3290b;
import s0.C3294f;

/* JADX INFO: loaded from: classes.dex */
public final class k extends n {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public boolean f3844j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public H.m f3845k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final a f3846l;

    public class a implements b.a {
        public a() {
        }

        @Override // q3.b.a
        public final void a() {
        }

        @Override // q3.b.a
        public final void b(Location location) {
            InterfaceC1058a.impl().ifPresent(new C0736w(this, 3));
        }
    }

    public k(ViewGroup viewGroup, View.OnTouchListener onTouchListener) {
        super(viewGroup, onTouchListener);
        this.f3846l = new a();
    }

    @Override // J.e
    public final void a(H.m mVar) {
        View view = this.f3848a;
        TextView textView = (TextView) view.findViewById(R.id.longitude);
        TextView textView2 = (TextView) view.findViewById(R.id.latitude);
        this.f3845k = mVar;
        Location locationB = q3.b.j().f27599a.b();
        if (locationB == null) {
            this.f3844j = false;
            if (N3.d.c()) {
                InterfaceC1058a.impl().ifPresent(new G(23));
                q3.b.j().d(this.f3846l);
                return;
            }
            return;
        }
        this.f3844j = true;
        String strL = null;
        if (locationB.hasAltitude()) {
            String str = String.format(Locale.ENGLISH, "%.1f", Double.valueOf(locationB.getAltitude()));
            q qVarF = Z.a.f();
            qVarF.f();
            qVarF.q("altitude", str);
            qVarF.b();
        } else {
            strL = Z.a.f().l("altitude", null);
        }
        this.f3845k.f3237p = true ^ TextUtils.isEmpty(strL);
        if (!TextUtils.isEmpty(strL)) {
            k((TextView) view.findViewById(R.id.altitude), strL + "m");
        }
        double longitude = locationB.getLongitude();
        String str2 = longitude > 0.0d ? "°E" : "°W";
        double dAbs = Math.abs(longitude);
        Locale locale = Locale.ENGLISH;
        k(textView, String.format(locale, "%.3f", Double.valueOf(dAbs)).concat(str2));
        double latitude = locationB.getLatitude();
        k(textView2, String.format(locale, "%.3f", Double.valueOf(Math.abs(latitude))).concat(latitude > 0.0d ? "°N" : "°S"));
    }

    @Override // J.n, J.e
    public final FrameLayout.LayoutParams b(float f10, int i10, H.m mVar, Rect rect) {
        View view = this.f3848a;
        ViewGroup viewGroup = (ViewGroup) view.findViewById(R.id.altitude_group);
        viewGroup.setVisibility(0);
        if (mVar.f3237p) {
            Log.d("TextItemLayout", "hasAltitude = true", new Object[0]);
            if (viewGroup.getVisibility() != 0) {
                viewGroup.setVisibility(0);
            }
        } else {
            Log.d("TextItemLayout", "hasAltitude = false", new Object[0]);
            if (viewGroup.getVisibility() == 0) {
                viewGroup.setVisibility(8);
            }
        }
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-2, -2);
        if (C3290b.U()) {
            if (C3294f.f28108n) {
                layoutParams.bottomMargin = view.getResources().getDimensionPixelSize(R.dimen.d4x);
            } else {
                layoutParams.bottomMargin = view.getResources().getDimensionPixelSize(R.dimen.d6j);
            }
        }
        if (i10 == 90) {
            layoutParams.gravity = 8388627;
        } else if (i10 == 180) {
            layoutParams.gravity = 1;
        } else if (i10 != 270) {
            layoutParams.gravity = 81;
        } else {
            layoutParams.gravity = 8388629;
        }
        return layoutParams;
    }

    @Override // J.e
    public final int d() {
        return R.id.longitude_latitude_watermark;
    }

    @Override // J.n, J.e
    public final void e(H.m mVar, float f10, int i10, boolean z4) {
        mVar.b(z4 ? this.f3848a : null, f10, this.d.width(), this.d.height(), -i10);
    }

    @Override // J.e
    public final int getId() {
        return R.id.eg8;
    }

    @Override // J.n, J.e
    public final boolean i() {
        if (this.f3844j) {
            InterfaceC1058a.impl().ifPresent(new H(20));
            return true;
        }
        if (N3.d.c()) {
            return false;
        }
        InterfaceC1058a.impl().ifPresent(new C0668c(20));
        return false;
    }

    @Override // J.n
    public final void l(int i10, Rect rect, Size size) {
        if (!C3290b.U()) {
            super.l(i10, rect, size);
            return;
        }
        boolean z4 = C3294f.f28108n;
        View view = this.f3848a;
        if (z4) {
            this.d.bottom = rect.height() - view.getResources().getDimensionPixelSize(R.dimen.d4x);
        } else {
            this.d.bottom = rect.height() - view.getResources().getDimensionPixelSize(R.dimen.d6j);
        }
        Rect rect2 = this.d;
        rect2.top = rect2.bottom - size.getHeight();
        this.d.left = Math.round((rect.width() - size.getWidth()) / 2.0f);
        Rect rect3 = this.d;
        rect3.right = size.getWidth() + rect3.left;
    }

    @Override // J.e
    public final void release() {
        q3.b.j().g(this.f3846l);
    }
}
