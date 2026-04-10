package com.android.camera2.compat.theme.custom.mm.top;

import android.graphics.ColorFilter;
import com.android.camera.ui.ColorImageView;
import java.util.function.Consumer;

/* JADX INFO: renamed from: com.android.camera2.compat.theme.custom.mm.top.c, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C1599c implements Consumer {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f17382a;
    public final /* synthetic */ ColorFilter b;

    public /* synthetic */ C1599c(ColorFilter colorFilter, int i10) {
        this.f17382a = i10;
        this.b = colorFilter;
    }

    /* JADX DEBUG: Class process forced to load method for inline: com.android.camera2.compat.theme.custom.mm.top.LiveVideoQualityImageView.c(android.graphics.ColorFilter, com.android.camera.ui.ColorImageView):void */
    /* JADX DEBUG: Class process forced to load method for inline: com.android.camera2.compat.theme.custom.mm.top.VideoQualityImageView.b(android.graphics.ColorFilter, com.android.camera.ui.ColorImageView):void */
    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        int i10 = this.f17382a;
        ColorFilter colorFilter = this.b;
        ColorImageView colorImageView = (ColorImageView) obj;
        switch (i10) {
            case 0:
                colorImageView.setColorFilter(colorFilter);
                break;
            default:
                colorImageView.setColorFilter(colorFilter);
                break;
        }
    }
}
