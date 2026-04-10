package com.android.camera.features.mode.polaroid.ui;

import android.content.Context;
import android.content.res.Configuration;
import android.util.AttributeSet;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.android.camera.features.mode.polaroid.ImagePrinterManger;
import com.android.camera.jacoco.JacocoIgnore;
import com.android.camera.log.Log;
import kotlin.Metadata;
import kotlin.jvm.internal.l;
import s0.C3294f;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0016\u0018\u00002\u00020\u0001B\u0011\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005B\u001b\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\u0004\u0010\bB#\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\u0006\u0010\t\u001a\u00020\n¢\u0006\u0004\b\u0004\u0010\u000bJ\u0012\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u000fH\u0015¨\u0006\u0010"}, d2 = {"Lcom/android/camera/features/mode/polaroid/ui/ResultImageBgView;", "Landroidx/constraintlayout/widget/ConstraintLayout;", "context", "Landroid/content/Context;", "<init>", "(Landroid/content/Context;)V", "attrs", "Landroid/util/AttributeSet;", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "defStyleAttr", "", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "onConfigurationChanged", "", "newConfig", "Landroid/content/res/Configuration;", "app_globalRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
public class ResultImageBgView extends ConstraintLayout {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ResultImageBgView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        l.f(context, "context");
    }

    @Override // android.view.View
    @JacocoIgnore(ignore = false, key = "isFlipPhone", type = 0)
    public final void onConfigurationChanged(Configuration newConfig) {
        super.onConfigurationChanged(newConfig);
        Log.d("ResultImageBgView", "onConfigurationChanged " + getContext(), new Object[0]);
        if (C3294f.t() && (getContext() instanceof ActivityInstantPhoto)) {
            ImagePrinterManger.f13154a.getClass();
            FragmentPolaroidReview fragmentPolaroidReview = ImagePrinterManger.f13161k;
            if (fragmentPolaroidReview != null) {
                fragmentPolaroidReview.updateView(fragmentPolaroidReview.getView(), fragmentPolaroidReview.getArguments());
            }
        }
    }
}
