package com.android.camera.fragment.manually.adapter;

import A.C0542c0;
import android.graphics.Bitmap;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import androidx.core.math.MathUtils;
import b0.U0;
import com.android.camera.R;
import com.android.camera.jacoco.JacocoIgnore;
import com.android.camera.module.LongExposureModule;
import com.google.android.exoplayer2.PlaybackException;
import java.util.Arrays;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.stream.Collectors;
import miuix.animation.internal.AnimTask;
import w7.C3593b;

/* JADX INFO: loaded from: classes2.dex */
public final class m extends a {

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final int f14363l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final int f14364m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static final int f14365n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public static final int f14366o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public static final int[] f14367p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public static final HashMap<Integer, Drawable> f14368q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public static final HashMap<Integer, Boolean> f14369r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public static final List<Integer> f14370s;

    static {
        int iS0 = U0.f11229c;
        if (iS0 <= 0) {
            iS0 = C3593b.C0436b.f29857a.e.s0();
        }
        f14363l = iS0;
        int i10 = iS0 == 200 ? LongExposureModule.NEXT_UPDATE_DELAY : iS0;
        f14364m = i10;
        int i11 = AnimTask.MAX_MAIN_THREAD_TASK_SIZE / iS0;
        f14365n = i11;
        int i12 = (2000 / i10) + i11 + 1;
        f14366o = i12;
        f14367p = new int[i12];
        f14368q = new HashMap<>();
        f14369r = new HashMap<>();
        for (int i13 = 0; i13 < f14366o; i13++) {
            int i14 = f14365n;
            if (i13 < i14) {
                f14367p[i13] = (f14363l * i13) + 2000;
            } else {
                f14367p[i13] = C0542c0.e(i13, i14, f14364m, PlaybackException.ERROR_CODE_DRM_UNSPECIFIED);
            }
        }
        f14370s = (List) Arrays.stream(f14367p).boxed().collect(Collectors.toList());
    }

    @Override // com.android.camera.fragment.manually.adapter.a
    public final void d() {
        int i10 = f14366o;
        this.f14341g = 100.0f / (i10 - 1);
        com.android.camera.data.data.c cVar = this.b;
        int i11 = this.f14339c;
        this.f14340f = String.valueOf(((U0) cVar).g(i11));
        boolean zI = U0.i(cVar.getComponentValue(i11));
        int i12 = 0;
        while (true) {
            int[] iArr = f14367p;
            if (i12 >= iArr.length) {
                break;
            }
            if (zI && Integer.parseInt(this.f14340f) == iArr[i12]) {
                this.f14342h = i12 + 1;
            }
            i12++;
        }
        if (String.valueOf(1).equals(cVar.getComponentValue(i11))) {
            this.f14342h = 0;
        }
        HashMap<Integer, Drawable> map = f14368q;
        map.put(0, this.f14338a.getDrawable(R.drawable.ic_manually_extra_scale_auto));
        int i13 = f14363l;
        int i14 = (800 / i13) + 1;
        map.put(Integer.valueOf(i14), this.f14338a.getDrawable(R.drawable.ic_manually_extra_scale_wb_incandescent));
        int i15 = (2000 / i13) + 1;
        map.put(Integer.valueOf(i15), this.f14338a.getDrawable(R.drawable.ic_manually_extra_scale_wb_fluorescent));
        int i16 = (3600 / i13) + 1;
        map.put(Integer.valueOf(i16), this.f14338a.getDrawable(R.drawable.ic_manually_extra_scale_wb_daylight));
        int i17 = (LongExposureModule.NEXT_UPDATE_DELAY / f14364m) + f14365n + 1;
        map.put(Integer.valueOf(i17), this.f14338a.getDrawable(R.drawable.ic_manually_extra_scale_wb_cloudy_daylight));
        HashMap<Integer, Boolean> map2 = f14369r;
        Boolean bool = Boolean.TRUE;
        map2.put(0, bool);
        map2.put(1, bool);
        map2.put(Integer.valueOf(i14), bool);
        map2.put(Integer.valueOf(i15), bool);
        map2.put(Integer.valueOf(i16), bool);
        map2.put(Integer.valueOf(i17), bool);
        map2.put(Integer.valueOf(i10), bool);
    }

    @Override // com.android.camera.fragment.manually.adapter.a
    public final String e(float f10) {
        float fAbs = Math.abs(f10);
        if (fAbs <= 10.0f) {
            this.f14342h = 0;
            return String.valueOf(1);
        }
        int iClamp = MathUtils.clamp(Math.round(((fAbs - 20.0f) / 100.0f) * (r0 - 1)) + 1, 1, f14366o);
        this.f14342h = iClamp;
        return String.valueOf(f14370s.get(iClamp - 1));
    }

    @Override // com.android.camera.fragment.manually.adapter.a
    public final void f(float f10, int i10) {
        this.mRotateAngle = f10;
        this.e = f10;
        int i11 = this.f14342h;
        String strE = e(f10);
        int i12 = this.f14342h;
        boolean zEquals = strE.equals(String.valueOf(1));
        int i13 = this.f14339c;
        com.android.camera.data.data.c cVar = this.b;
        if (zEquals) {
            cVar.reset(i13);
            this.d.onManuallyDataChanged(this.b, this.f14340f, strE, false, this.f14339c, i10);
            g(i11, i12);
            this.f14340f = strE;
            return;
        }
        if (!strE.equals(this.f14340f)) {
            ((U0) cVar).j(i13, Integer.parseInt(strE));
            this.d.onManuallyDataChanged(this.b, this.f14340f, strE, true, this.f14339c, i10);
            g(i11, i12);
        }
        if (i10 == 1) {
            Ib.i iVar = new Ib.i();
            iVar.f3746a = "key_common";
            Ib.g gVar = new Ib.g();
            gVar.f3742a = new LinkedHashMap();
            gVar.b = new LinkedHashMap();
            gVar.e = new LinkedHashMap();
            iVar.b = gVar;
            iVar.a(new H4.f("awb", strE, 1));
            iVar.d();
        }
        this.f14340f = strE;
    }

    @Override // com.android.camera.fragment.manually.adapter.a, com.android.camera2.compat.theme.custom.mm.zoom.BaseScaleZoomView.BaseScaleZoomDrawAdapter
    public final Drawable getDrawable(int i10) {
        return f14368q.get(Integer.valueOf(i10));
    }

    @Override // com.android.camera.fragment.manually.adapter.a, com.android.camera2.compat.theme.custom.mm.zoom.BaseScaleZoomView.BaseScaleZoomDrawAdapter
    public final Rect getDrawableDestRect(int i10) {
        return null;
    }

    @Override // com.android.camera.fragment.manually.adapter.a, com.android.camera2.compat.theme.custom.mm.zoom.BaseScaleZoomView.BaseScaleZoomDrawAdapter
    public final Rect getDrawableSrcRect(int i10) {
        return null;
    }

    @Override // com.android.camera.fragment.manually.adapter.a, com.android.camera2.compat.theme.custom.mm.zoom.BaseScaleZoomView.BaseScaleZoomDrawAdapter
    public final Bitmap getDrawableView(int i10) {
        return null;
    }

    @Override // com.android.camera.fragment.manually.adapter.a, com.android.camera2.compat.theme.custom.mm.zoom.BaseScaleZoomView.BaseScaleZoomDrawAdapter
    public final int getItemCount() {
        return f14366o + 1;
    }

    @Override // com.android.camera.fragment.manually.adapter.a, com.android.camera2.compat.theme.custom.mm.zoom.BaseScaleZoomView.BaseScaleZoomDrawAdapter
    public final float getRotateAngle() {
        if (this.f14342h == 0) {
            this.e = 0.0f;
        } else {
            this.e = -(((r0 - 1) * this.f14341g) + 20.0f);
        }
        return this.e;
    }

    @Override // com.android.camera.fragment.manually.adapter.a, com.android.camera2.compat.theme.custom.mm.zoom.BaseScaleZoomView.BaseScaleZoomDrawAdapter
    public final String getScaleTextValue(int i10) {
        if (1 == i10) {
            return "2000";
        }
        if (f14366o == i10) {
            return "8000";
        }
        return null;
    }

    @Override // com.android.camera2.compat.theme.custom.mm.zoom.BaseScaleZoomView.BaseScaleZoomDrawAdapter
    public final boolean isEnable() {
        return false;
    }

    @Override // com.android.camera2.compat.theme.custom.mm.zoom.BaseScaleZoomView.BaseScaleZoomDrawAdapter
    public final boolean isStopPoint(int i10) {
        HashMap<Integer, Boolean> map = f14369r;
        return map.get(Integer.valueOf(i10)) != null && Boolean.TRUE.equals(map.get(Integer.valueOf(i10)));
    }

    @Override // com.android.camera.fragment.manually.adapter.a, com.android.camera2.compat.theme.custom.mm.zoom.BaseScaleZoomView.BaseScaleZoomDrawAdapter
    @JacocoIgnore(ignore = false, key = "isSupportMiHandle", type = 0)
    public final void onCustomWheelScroll(boolean z4) {
        d();
        int i10 = this.f14342h;
        String strValueOf = String.valueOf(1);
        int i11 = this.f14342h;
        int iClamp = MathUtils.clamp(z4 ? i11 + 1 : i11 - 1, 0, f14366o);
        if (iClamp != 0) {
            strValueOf = String.valueOf(f14370s.get(iClamp - 1));
        }
        this.f14342h = iClamp;
        boolean zEquals = strValueOf.equals(String.valueOf(1));
        int i12 = this.f14339c;
        com.android.camera.data.data.c cVar = this.b;
        if (zEquals) {
            cVar.reset(i12);
            this.d.onManuallyDataChanged(this.b, this.f14340f, strValueOf, false, this.f14339c, 1);
            g(i10, iClamp);
        } else {
            if (!strValueOf.equals(this.f14340f)) {
                ((U0) cVar).j(i12, Integer.parseInt(strValueOf));
                this.d.onManuallyDataChanged(this.b, this.f14340f, strValueOf, true, this.f14339c, 8);
                g(i10, iClamp);
            }
            this.f14340f = strValueOf;
        }
    }
}
