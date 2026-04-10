package com.xiaomi.camera.features.ocr.ui.utils;

import android.graphics.Rect;
import android.os.Bundle;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.view.accessibility.AccessibilityNodeInfoCompat;
import androidx.customview.widget.ExploreByTouchHelper;
import com.android.camera.jacoco.JacocoForceIgnore;
import com.xiaomi.camera.features.ocr.ui.widgets.OCRContentView;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import pa.f;
import ra.C3233a;

/* JADX INFO: loaded from: classes5.dex */
public class OCRContentAccessHelper extends ExploreByTouchHelper {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final C3233a f18397a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final ArrayList f18398c;
    public final Rect d;

    public OCRContentAccessHelper(@NonNull OCRContentView oCRContentView, C3233a c3233a) {
        super(oCRContentView);
        this.f18398c = new ArrayList();
        this.d = new Rect();
        this.f18397a = c3233a;
        this.b = oCRContentView.getContext().getString(f.msg_toast_doc4_text_not_found);
    }

    @Override // androidx.customview.widget.ExploreByTouchHelper
    public final int getVirtualViewAt(float f10, float f11) {
        int i10 = this.f18397a.i(f10, f11).f27905a;
        if (i10 < 0) {
            return Integer.MIN_VALUE;
        }
        return i10;
    }

    @Override // androidx.customview.widget.ExploreByTouchHelper
    public final void getVisibleVirtualViews(List<Integer> list) {
        List listUnmodifiableList = Collections.unmodifiableList(this.f18397a.f27889a);
        for (int i10 = 0; i10 < listUnmodifiableList.size(); i10++) {
            list.add(Integer.valueOf(i10));
        }
        if (list.isEmpty()) {
            list.add(0);
        }
    }

    @Override // androidx.customview.widget.ExploreByTouchHelper
    @JacocoForceIgnore
    public final boolean onPerformActionForVirtualView(int i10, int i11, @Nullable Bundle bundle) {
        return false;
    }

    @Override // androidx.customview.widget.ExploreByTouchHelper
    public final void onPopulateNodeForVirtualView(int i10, @NonNull AccessibilityNodeInfoCompat accessibilityNodeInfoCompat) {
        List listUnmodifiableList = Collections.unmodifiableList(this.f18397a.f27889a);
        ArrayList arrayList = this.f18398c;
        if (arrayList.isEmpty() || arrayList.size() != listUnmodifiableList.size()) {
            accessibilityNodeInfoCompat.setContentDescription(this.b);
            accessibilityNodeInfoCompat.setBoundsInParent(this.d);
        } else {
            accessibilityNodeInfoCompat.setContentDescription(((C3233a.d) listUnmodifiableList.get(i10)).f27903c);
            accessibilityNodeInfoCompat.setBoundsInParent((Rect) arrayList.get(i10));
        }
    }
}
