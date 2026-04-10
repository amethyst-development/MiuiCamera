package J;

import A.P0;
import V3.InterfaceC1058a;
import Xb.C1115e;
import android.content.Context;
import android.graphics.BitmapFactory;
import android.graphics.Rect;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import android.widget.ImageView;
import com.android.camera.R;
import com.xiaomi.camera.rx.CameraSchedulers;

/* JADX INFO: loaded from: classes.dex */
public abstract class g implements e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ImageView f3840a;
    public final Rect b = new Rect();

    public g(ViewGroup viewGroup, View.OnTouchListener onTouchListener) {
        ImageView imageView = (ImageView) viewGroup.findViewById(d());
        this.f3840a = imageView;
        if (imageView == null) {
            this.f3840a = (ImageView) ((ViewStub) viewGroup.findViewById(0)).inflate();
        }
        if (onTouchListener != null) {
            this.f3840a.setOnTouchListener(onTouchListener);
        }
    }

    @Override // J.e
    public final void a(H.m mVar) {
    }

    @Override // J.e
    public final void c(float f10, int i10, H.m mVar, Rect rect) {
        ImageView imageView = this.f3840a;
        Context context = imageView.getContext();
        int i11 = mVar.d;
        kotlin.jvm.internal.l.f(context, "context");
        imageView.setImageBitmap(C1115e.i(BitmapFactory.decodeResource(context.getResources(), i11), i10, 1.0f, false));
    }

    @Override // J.e
    public final void e(final H.m mVar, final float f10, final int i10, boolean z4) {
        InterfaceC1058a.impl().ifPresent(new P0(22));
        Bg.l.u(CameraSchedulers.sCameraWorkScheduler, new Runnable() { // from class: J.f
            @Override // java.lang.Runnable
            public final void run() {
                g gVar = this.f3838a;
                Rect rect = gVar.b;
                int iWidth = rect.width();
                int iHeight = rect.height();
                int i11 = -i10;
                mVar.b(gVar.f3840a, f10, iWidth, iHeight, i11);
            }
        });
    }

    @Override // J.e
    public final void f(H.m mVar) {
        ImageView imageView = this.f3840a;
        imageView.setContentDescription(imageView.getResources().getString(mVar.f3228g.intValue() != 0 ? mVar.f3228g.intValue() : R.string.fow));
    }

    @Override // J.e
    public final View g() {
        return null;
    }

    @Override // J.e
    public final View getLayout() {
        return this.f3840a;
    }

    @Override // J.e
    public final int[] h(float f10) {
        Rect rect = this.b;
        return new int[]{(int) (rect.left * f10), (int) (rect.top * f10), (int) (rect.right * f10), (int) (rect.bottom * f10)};
    }

    @Override // J.e
    public final boolean i() {
        return true;
    }
}
