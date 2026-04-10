package com.android.camera.features.mode.capture;

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import b0.B0;
import com.android.camera.R;
import com.android.camera.ui.StrokeAdaptiveTextView;
import com.android.camera2.compat.theme.MiThemeCompat;
import g6.C2634a;
import p2.c;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class x implements c.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Context f13063a;
    public final /* synthetic */ int b;

    public /* synthetic */ x(Context context, int i10) {
        this.f13063a = context;
        this.b = i10;
    }

    @Override // p2.c.b
    public final void a(View view) {
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) view.getLayoutParams();
        layoutParams.gravity = 8388691;
        view.setLayoutParams(layoutParams);
        ImageView imageView = (ImageView) view.findViewById(R.id.tip_image);
        Context context = this.f13063a;
        imageView.setContentDescription(context.getResources().getString(R.string.ew8));
        StrokeAdaptiveTextView strokeAdaptiveTextView = (StrokeAdaptiveTextView) view.findViewById(R.id.tip_text);
        Y.a aVar = Y.a.f10219f;
        strokeAdaptiveTextView.setEnableStroke(!aVar.b);
        C2634a.d(strokeAdaptiveTextView, MiThemeCompat.getImpl().getOperationCommon().getCustomFont());
        StrokeAdaptiveTextView strokeAdaptiveTextView2 = (StrokeAdaptiveTextView) view.findViewById(R.id.tip_symbol);
        strokeAdaptiveTextView2.setEnableStroke(!aVar.b);
        MiThemeCompat.getImpl().getOperationNewTopMenu().getEvUpdater(imageView, strokeAdaptiveTextView, strokeAdaptiveTextView2, Float.parseFloat(((B0) Z.a.a().v(B0.class)).getComponentValue(this.b)), context, view);
    }
}
