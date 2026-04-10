package com.android.camera.ui;

import A.E3;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.View;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.core.content.ContextCompat;
import com.android.camera.R;

/* JADX INFO: loaded from: classes2.dex */
public class WatermarkItemView extends RelativeLayout {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f16766a;
    public final Drawable b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f16767c;
    public final float d;
    public final int e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f16768f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final ImageView f16769g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final TextView f16770h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final ImageView f16771i;

    public WatermarkItemView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        this.f16766a = context;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, E3.WatermarkItemView);
        try {
            this.b = typedArrayObtainStyledAttributes.getDrawable(1);
            this.f16767c = typedArrayObtainStyledAttributes.getString(2);
            this.d = typedArrayObtainStyledAttributes.getDimension(4, 16.0f);
            this.e = typedArrayObtainStyledAttributes.getColor(3, context.getColor(R.color.white));
            this.f16768f = typedArrayObtainStyledAttributes.getBoolean(0, false);
            typedArrayObtainStyledAttributes.recycle();
            View.inflate(context, R.layout.enn, this);
            this.f16769g = (ImageView) findViewById(R.id.show_westcoast_mark_image_view);
            this.f16770h = (TextView) findViewById(R.id.show_westcoast_mark_text_view);
            this.f16771i = (ImageView) findViewById(R.id.show_westcoast_mark_check_view);
            this.f16769g.setImageDrawable(this.b);
            this.f16770h.setText(this.f16767c);
            this.f16770h.setTextColor(this.e);
            this.f16770h.setTextSize(0, this.d);
            this.f16769g.setContentDescription(this.f16767c);
            setChecked(this.f16768f);
        } catch (Throwable th2) {
            typedArrayObtainStyledAttributes.recycle();
            throw th2;
        }
    }

    public void setChecked(boolean z4) {
        if (z4) {
            this.f16771i.setVisibility(0);
            this.f16770h.setTextColor(ContextCompat.getColor(this.f16766a, R.color.white));
        } else {
            this.f16771i.setVisibility(8);
            this.f16770h.setTextColor(ContextCompat.getColor(this.f16766a, R.color.text_normal));
        }
        this.f16768f = z4;
    }
}
