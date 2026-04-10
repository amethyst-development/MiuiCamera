package Sc;

import Zh.h;
import android.graphics.Canvas;
import android.os.Bundle;
import android.view.View;
import androidx.core.view.OnApplyWindowInsetsListener;
import androidx.core.view.WindowInsetsCompat;
import androidx.fragment.app.FragmentKt;
import androidx.fragment.app.FragmentResultListener;
import com.android.camera.fragment.ambilight.FragmentAmbilight;
import com.android.camera.fragment.beauty.BaseImageTextAdapter;
import com.google.android.material.canvas.CanvasCompat;
import com.google.android.material.carousel.MaskableFrameLayout;
import com.google.android.material.search.SearchView;
import com.xiaomi.milive.ui.FragmentLiveSpeed;
import java.util.ArrayList;
import lf.p;
import miuix.appcompat.app.GroupButtonsPanel;
import o3.r;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class f implements BaseImageTextAdapter.a, FragmentResultListener, CanvasCompat.CanvasOperation, OnApplyWindowInsetsListener, h.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f8408a;
    public final /* synthetic */ Object b;

    public /* synthetic */ f(Object obj, int i10) {
        this.f8408a = i10;
        this.b = obj;
    }

    public void a(r rVar) {
        o3.l lVar = (o3.l) this.b;
        lVar.getClass();
        if (rVar.isEmpty()) {
            ((ArrayList) lVar.f27088f.f22313a).remove(rVar);
            return;
        }
        ArrayList arrayList = (ArrayList) lVar.f27088f.f22313a;
        if (arrayList.contains(rVar)) {
            return;
        }
        arrayList.add(rVar);
    }

    @Override // com.android.camera.fragment.beauty.BaseImageTextAdapter.a
    public void d1(int i10, boolean z4, View view) {
        switch (this.f8408a) {
            case 0:
                FragmentLiveSpeed.Cf((FragmentLiveSpeed) this.b, i10);
                break;
            default:
                ((FragmentAmbilight) this.b).Cf(i10, view);
                break;
        }
    }

    @Override // androidx.core.view.OnApplyWindowInsetsListener
    public WindowInsetsCompat onApplyWindowInsets(View view, WindowInsetsCompat windowInsetsCompat) {
        switch (this.f8408a) {
            case 4:
                return ((SearchView) this.b).lambda$setUpStatusBarSpacerInsetListener$5(view, windowInsetsCompat);
            default:
                GroupButtonsPanel groupButtonsPanel = (GroupButtonsPanel) this.b;
                if (groupButtonsPanel.f24609i) {
                    groupButtonsPanel.post(groupButtonsPanel.f24608h);
                }
                return windowInsetsCompat;
        }
    }

    /* JADX DEBUG: Class process forced to load method for inline: androidx.fragment.app.FragmentKt.a(lf.p, java.lang.String, android.os.Bundle):void */
    @Override // androidx.fragment.app.FragmentResultListener
    public void onFragmentResult(String str, Bundle bundle) {
        FragmentKt.setFragmentResultListener$lambda$0((p) this.b, str, bundle);
    }

    @Override // com.google.android.material.canvas.CanvasCompat.CanvasOperation
    public void run(Canvas canvas) {
        ((MaskableFrameLayout) this.b).lambda$dispatchDraw$1(canvas);
    }
}
