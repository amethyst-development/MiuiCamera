package com.xiaomi.camera.features.ocr.ui.widgets;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.view.View;
import androidx.annotation.Nullable;
import com.xiaomi.microfilm.vlog.vv.s;
import java.util.ArrayList;
import pa.C3151b;

/* JADX INFO: loaded from: classes5.dex */
public class ParticleAnimView extends View {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ArrayList f18437a;
    public final Paint b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Rect f18438c;
    public final s d;
    public final int e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f18439f;

    public class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public float f18440a;
        public float b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public float f18441c;
        public float d;
        public float e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public float f18442f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public long f18443g;

        public a() {
        }

        public final void a() {
            ParticleAnimView particleAnimView = ParticleAnimView.this;
            double dRandom = Math.random() * ((double) particleAnimView.f18438c.width());
            Rect rect = particleAnimView.f18438c;
            this.e = (float) (dRandom + ((double) rect.left));
            this.f18442f = (float) ((Math.random() * ((double) rect.height())) + ((double) particleAnimView.f18438c.top));
            this.b = (float) ((Math.random() * 0.4000000059604645d) + 0.20000000298023224d);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ParticleAnimView(Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet, 0, 0);
        this.f18437a = new ArrayList();
        Paint paint = new Paint(1);
        this.b = paint;
        this.f18438c = new Rect();
        this.d = new s(this, 10);
        this.e = context.getResources().getDimensionPixelSize(C3151b.particle_anim_point_radius);
        paint.setStyle(Paint.Style.FILL);
        paint.setColor(-1);
        for (int i10 = 0; i10 < 80; i10++) {
            this.f18437a.add(new a());
        }
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        for (a aVar : this.f18437a) {
            int i10 = (int) (aVar.f18441c * 255.0f);
            float f10 = this.e * aVar.d;
            Paint paint = this.b;
            paint.setAlpha(i10);
            canvas.drawCircle(aVar.e, aVar.f18442f, f10, paint);
        }
    }

    public void setBound(Rect rect) {
        this.f18438c.set(rect);
    }
}
