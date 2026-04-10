package com.android.camera.fragment.watermark.wmSettingV2;

import A.P1;
import A.Q;
import A3.s2;
import I2.k;
import android.content.Context;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.util.AttributeSet;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.preference.Preference;
import androidx.preference.PreferenceViewHolder;
import b3.C1344d;
import com.android.camera.R;
import com.android.camera.fragment.watermark.wmSettingV1.view.WatermarkItemCheckBox;
import com.android.camera.fragment.watermark.wmSettingV2.WmGalleryPreference;
import com.android.camera.log.Log;
import com.xiaomi.cam.watermark.b;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.concurrent.TimeUnit;
import miuix.appcompat.app.AppCompatActivity;
import miuix.recyclerview.widget.RecyclerView;
import n9.C3009B;
import n9.C3012E;
import w7.C3593b;

/* JADX INFO: loaded from: classes2.dex */
public class WmGalleryPreference extends Preference {

    /* JADX INFO: renamed from: V, reason: collision with root package name */
    public int f15103V;

    /* JADX INFO: renamed from: W, reason: collision with root package name */
    public String f15104W;

    /* JADX INFO: renamed from: Y, reason: collision with root package name */
    public String f15105Y;

    /* JADX INFO: renamed from: Z, reason: collision with root package name */
    public boolean f15106Z;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public LinearLayout f15107a;
    public RecyclerView b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Context f15108c;
    public WmGalleryFragment d;
    public PreferenceViewHolder e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f15109f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public View f15110g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public WatermarkItemCheckBox f15111h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public String f15112i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f15113j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f15114k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public ImageView f15115l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public ImageView f15116m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final HashMap f15117n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final HashMap f15118o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final C1344d.a f15119p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final String f15120q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final String f15121r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final Handler f15122s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public Handler f15123t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public Handler f15124u;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public HandlerThread f15125w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public k f15126x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public int f15127y;

    public WmGalleryPreference(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet, 0, R.attr.amj);
        this.f15117n = new HashMap();
        this.f15118o = new HashMap();
        this.f15119p = C1344d.a();
        C3593b c3593b = C3593b.C0436b.f29857a;
        this.f15120q = c3593b.p();
        this.f15121r = c3593b.q();
        this.f15122s = new Handler(Looper.getMainLooper());
        this.f15127y = -1;
        this.f15103V = -1;
        this.f15104W = "";
        this.f15105Y = "";
        this.f15108c = context;
        setLayoutResource(R.layout.enu);
    }

    public static void h(WmGalleryPreference wmGalleryPreference, b bVar, int i10, TimeUnit timeUnit) {
        wmGalleryPreference.getClass();
        if (timeUnit.equals(TimeUnit.SECONDS)) {
            if (wmGalleryPreference.f15127y != i10) {
                bVar.a0(System.currentTimeMillis());
                wmGalleryPreference.l(bVar, true);
                return;
            }
            return;
        }
        if (!timeUnit.equals(TimeUnit.MINUTES) || wmGalleryPreference.f15103V == i10) {
            return;
        }
        bVar.a0(System.currentTimeMillis());
        wmGalleryPreference.l(bVar, true);
    }

    public final void i() {
        LinearLayout linearLayout = this.f15107a;
        if (linearLayout == null) {
            return;
        }
        linearLayout.setAlpha(0.3f);
        List<C3009B> listH = C3012E.f26691a.h();
        if (listH == null || ((ArrayList) listH).isEmpty()) {
            return;
        }
        for (int i10 = 0; i10 < this.f15107a.getChildCount(); i10++) {
            View childAt = this.f15107a.getChildAt(i10);
            if (childAt != null) {
                LinearLayout linearLayout2 = (LinearLayout) childAt.findViewById(R.id.watermark_items_container);
                TextView textView = (TextView) childAt.findViewById(R.id.watermark_group_name);
                if (linearLayout2 != null && textView != null) {
                    for (int i11 = 0; i11 < linearLayout2.getChildCount(); i11++) {
                        View childAt2 = linearLayout2.getChildAt(i11);
                        if (childAt2 != null) {
                            textView.setAlpha(1.0f);
                            childAt2.setAlpha(1.0f);
                        }
                    }
                }
            }
        }
    }

    public final void j() {
        final long jCurrentTimeMillis = System.currentTimeMillis();
        HandlerThread handlerThread = new HandlerThread("WatermarkLoader");
        this.f15125w = handlerThread;
        handlerThread.start();
        Handler handler = new Handler(this.f15125w.getLooper());
        this.f15123t = handler;
        handler.post(new Runnable() { // from class: I2.e
            @Override // java.lang.Runnable
            public final void run() {
                WmGalleryPreference wmGalleryPreference = this.f3662a;
                wmGalleryPreference.getClass();
                C3012E c3012e = C3012E.f26691a;
                if (C3012E.f26701n) {
                    c3012e.r();
                }
                List<C3009B> listH = c3012e.h();
                if (listH != null) {
                    ArrayList arrayList = (ArrayList) listH;
                    if (arrayList.isEmpty()) {
                        return;
                    }
                    arrayList.forEach(new P1(wmGalleryPreference, 2));
                    Log.d("WmGalleryPreference", Q.d(System.currentTimeMillis(), jCurrentTimeMillis, new StringBuilder("loadWatermarksAsync: cost time -> ")), new Object[0]);
                    Handler handler2 = new Handler(Looper.getMainLooper());
                    wmGalleryPreference.f15124u = handler2;
                    handler2.post(new A3.F(wmGalleryPreference, 5));
                }
            }
        });
    }

    public final void k() {
        this.d = null;
        LinearLayout linearLayout = this.f15107a;
        if (linearLayout != null) {
            linearLayout.removeAllViews();
            this.f15107a = null;
        }
        Handler handler = this.f15123t;
        if (handler != null) {
            handler.removeCallbacksAndMessages(null);
        }
        Handler handler2 = this.f15124u;
        if (handler2 != null) {
            handler2.removeCallbacksAndMessages(null);
        }
        HandlerThread handlerThread = this.f15125w;
        if (handlerThread != null) {
            handlerThread.quitSafely();
        }
    }

    public final void l(b bVar, boolean z4) {
        View view = (View) this.f15118o.get(bVar.z());
        if (view == null) {
            return;
        }
        ImageView imageView = (ImageView) view.findViewById(R.id.watermark_style_item_image);
        if (!z4 || imageView == null) {
            return;
        }
        imageView.setImageBitmap(bVar.t(this.f15108c));
    }

    @Override // androidx.preference.Preference
    public final void onBindViewHolder(@NonNull PreferenceViewHolder preferenceViewHolder) {
        this.e = preferenceViewHolder;
        if (this.f15109f) {
            return;
        }
        this.f15109f = true;
        super.onBindViewHolder(preferenceViewHolder);
        this.f15106Z = s2.n(this.f15108c);
        this.f15107a = (LinearLayout) this.e.itemView;
        this.f15117n.clear();
        this.f15118o.clear();
        LinearLayout linearLayout = this.f15107a;
        if (linearLayout != null) {
            linearLayout.setVisibility(4);
            Context context = this.f15108c;
            if (context instanceof AppCompatActivity) {
                ((AppCompatActivity) context).b.getActionBar().hide();
            }
        }
        j();
    }

    @Override // androidx.preference.Preference
    public final void onDetached() {
        super.onDetached();
        k();
    }
}
