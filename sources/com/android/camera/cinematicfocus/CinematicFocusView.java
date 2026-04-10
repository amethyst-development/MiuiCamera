package com.android.camera.cinematicfocus;

import V.b;
import Wb.f;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.os.Looper;
import android.util.AttributeSet;
import android.view.View;
import androidx.annotation.Nullable;
import com.android.camera.R;
import com.android.camera.jacoco.JacocoForceIgnore;
import com.android.camera.log.Log;
import java.util.ArrayList;
import java.util.HashMap;

/* JADX INFO: loaded from: classes.dex */
public class CinematicFocusView extends View {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final b f12777a;
    public ArrayList b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f12778c;
    public boolean d;

    public CinematicFocusView(Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        this.b = new ArrayList();
        this.f12778c = true;
        b bVar = new b();
        bVar.f8836a = new ArrayList();
        bVar.f8839g = new HashMap<>();
        bVar.f8840h = new HashMap<>();
        bVar.f8841i = 1.0f;
        bVar.f8842j = 0.0f;
        bVar.f8843k = 0.0f;
        bVar.f8844l = 24;
        bVar.f8845m = 0;
        bVar.b = context;
        Paint paint = new Paint();
        bVar.f8837c = paint;
        paint.setColor(context.getColor(R.color.white_alpha_30));
        Paint.Style style = Paint.Style.STROKE;
        paint.setStyle(style);
        paint.setStrokeWidth(4.0f);
        Paint paint2 = new Paint();
        bVar.d = paint2;
        paint2.setColor(context.getColor(R.color.white));
        paint2.setStyle(style);
        paint2.setStrokeWidth(4.0f);
        Paint paint3 = new Paint();
        bVar.e = paint3;
        paint3.setColor(context.getColor(R.color.main_yellow));
        paint3.setStyle(style);
        paint3.setStrokeWidth(4.0f);
        Paint paint4 = new Paint();
        bVar.f8838f = paint4;
        paint4.setTextSize(40.0f);
        paint4.setStyle(Paint.Style.FILL);
        bVar.f8845m = f.e("camera_debug_cinematic", 0);
        this.f12777a = bVar;
    }

    @JacocoForceIgnore
    public final void a() {
        this.b = null;
        Log.d("CinematicFocusView", "clear", new Object[0]);
        if (Looper.myLooper() == Looper.getMainLooper()) {
            setVisibility(8);
        } else {
            postInvalidate();
        }
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        if (this.d || this.b == null) {
            return;
        }
        super.onDraw(canvas);
        b bVar = this.f12777a;
        bVar.f8836a = this.b;
        bVar.draw(canvas);
    }

    public void setEnableUpdate(boolean z4) {
        this.f12778c = z4;
    }

    public void setSkipDraw(boolean z4) {
        this.d = z4;
        a();
        Log.d("CinematicFocusView", "setSkipDraw " + z4, new Object[0]);
    }
}
