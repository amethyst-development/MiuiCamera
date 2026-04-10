package com.android.camera.description;

import E2.x;
import E5.b;
import E5.c;
import Xb.I;
import android.app.Application;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.view.View;
import com.android.camera.R;
import com.android.camera.data.data.h;
import com.android.camera.data.data.o;
import com.xiaomi.camera.basic.Global;
import ec.e;
import j6.C2797b;
import ja.C2808a;
import ja.C2811d;
import java.util.ArrayList;
import s0.C3294f;
import vc.EnumC3506b;
import w7.C3593b;

/* JADX INFO: loaded from: classes.dex */
@Deprecated
public class FragmentWatermarkDescription extends BaseDescriptionFragment {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public Bitmap f12866f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public Bitmap f12867g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public Bitmap f12868h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public Paint f12869i;

    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final String f12870a;
        public final Bitmap b;

        public a(Bitmap bitmap, String str) {
            this.f12870a = str;
            this.b = bitmap;
        }
    }

    public final Bitmap Ma(Bitmap bitmap, boolean z4, boolean z7) {
        Object obj;
        Bitmap bitmap2;
        Canvas canvas;
        Canvas canvas2;
        Application application = Global.getApplication();
        int dimensionPixelSize = C3294f.f28101g - ((application.getResources().getDimensionPixelSize(R.dimen.bl5) + application.getResources().getDimensionPixelSize(R.dimen.bm8)) * 2);
        float f10 = dimensionPixelSize;
        float width = (1.0f * f10) / bitmap.getWidth();
        int iRound = Math.round(bitmap.getHeight() * width);
        boolean z10 = !I.b(getContext());
        Matrix matrix = new Matrix();
        matrix.postScale(width, width, 0.0f, 0.0f);
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(dimensionPixelSize, iRound, Bitmap.Config.RGB_565);
        Canvas canvas3 = new Canvas(bitmapCreateBitmap);
        canvas3.drawBitmap(bitmap, matrix, this.f12869i);
        boolean z11 = h.m0() && h.Y0();
        e eVarH = o.h(z11);
        e eVarW = o.w(z11);
        if (z4) {
            boolean z12 = C3593b.f29847h;
            C3593b c3593b = C3593b.C0436b.f29857a;
            obj = "WestCoast-II";
            bitmap2 = bitmapCreateBitmap;
            float f11 = iRound;
            canvas3.drawBitmap(new E5.a(dimensionPixelSize, iRound, 90, "", false, z10, eVarH, new c(c3593b.p(), c3593b.q(), C3593b.i1(), C2797b.f23002r.equals("WestCoast-II")), false).f2183m.m(), application.getResources().getDimensionPixelSize(R.dimen.dxv) * width, (f11 - (application.getResources().getDimensionPixelSize(R.dimen.dzh) * width)) - r5.getHeight(), this.f12869i);
            canvas = canvas3;
            canvas.drawBitmap(new b(dimensionPixelSize, iRound, 90, eVarW, x.j(), false, z10, false).f2194n.m(), (f10 - (application.getResources().getDimensionPixelSize(R.dimen.dxv) * width)) - r2.getWidth(), (f11 - (application.getResources().getDimensionPixelSize(R.dimen.dzh) * width)) - r2.getHeight(), this.f12869i);
        } else {
            obj = "WestCoast-II";
            bitmap2 = bitmapCreateBitmap;
            canvas = canvas3;
        }
        if (z7) {
            float f12 = iRound;
            int i10 = (int) (1.5f * f12);
            boolean z13 = C3593b.f29847h;
            C3593b c3593b2 = C3593b.C0436b.f29857a;
            canvas2 = canvas;
            canvas2.drawBitmap(new G5.a(i10, i10, 90, false, z10, 1, new c(c3593b2.p(), c3593b2.q(), C3593b.i1(), C2797b.f23002r.equals(obj))).f3023m.m(), (f10 / 2.0f) - (r2.getWidth() / 2.0f), (f12 - (application.getResources().getDimensionPixelSize(R.dimen.e06) * width)) - (r2.getHeight() * width), this.f12869i);
        } else {
            canvas2 = canvas;
        }
        canvas2.save();
        canvas2.restore();
        return bitmap2;
    }

    @Override // com.android.camera.description.BaseDescriptionFragment
    public final void initView(View view) {
        super.initView(view);
        Context context = view.getContext();
        if (context == null) {
            return;
        }
        Paint paint = new Paint();
        this.f12869i = paint;
        paint.setAntiAlias(true);
        this.f12866f = Ma(BitmapFactory.decodeResource(context.getResources(), R.drawable.watermark_sample_regu), true, false);
        D5.b.a().b.getClass();
        C2808a c2808a = new C2808a(BitmapFactory.decodeResource(context.getResources(), C2811d.watermark_setting_sample_cv), EnumC3506b.d, 0);
        D5.b.a().getClass();
        D5.b.c();
        o.G();
        c2808a.f23040r = o.p0();
        boolean z4 = C3593b.f29847h;
        C3593b.C0436b.f29857a.o();
        this.f12867g = Ma(D5.b.a().g(c2808a), false, false);
        if (C3593b.j1()) {
            this.f12868h = Ma(BitmapFactory.decodeResource(context.getResources(), R.drawable.watermark_sample_disnep), false, true);
        }
        this.b.addItemDecoration(new DescriptionItemDecoration(context));
        Context context2 = getContext();
        ArrayList arrayList = new ArrayList();
        if (this.f12866f != null) {
            arrayList.add(new a(this.f12866f, getString(R.string.gcz)));
        }
        if (this.f12867g != null) {
            D5.b.a().b.getClass();
            arrayList.add(new a(this.f12867g, getString(ja.e.pref_camera_watermark_title_leica)));
        }
        if (this.f12868h != null) {
            arrayList.add(new a(this.f12868h, getString(R.string.gd1)));
        }
        this.b.setAdapter(new WatermarkDescriptionAdapter(context2, arrayList));
    }

    @Override // androidx.fragment.app.Fragment
    public final void onStop() {
        super.onStop();
        Bitmap bitmap = this.f12866f;
        if (bitmap != null && !bitmap.isRecycled()) {
            this.f12866f.recycle();
            this.f12866f = null;
        }
        Bitmap bitmap2 = this.f12867g;
        if (bitmap2 != null && !bitmap2.isRecycled()) {
            this.f12867g.recycle();
            this.f12867g = null;
        }
        Bitmap bitmap3 = this.f12868h;
        if (bitmap3 == null || bitmap3.isRecycled()) {
            return;
        }
        this.f12868h.recycle();
        this.f12868h = null;
    }
}
