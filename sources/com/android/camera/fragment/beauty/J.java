package com.android.camera.fragment.beauty;

import A.E0;
import android.text.TextPaint;
import android.text.style.ClickableSpan;
import android.view.View;
import androidx.annotation.NonNull;
import com.android.camera.fragment.BaseFragment;
import com.android.camera.jacoco.JacocoIgnore;
import java.util.List;
import v4.C3483a;

/* JADX INFO: loaded from: classes2.dex */
public final class J extends ClickableSpan {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ TemplateMakeups2Fragment f13641a;

    public J(TemplateMakeups2Fragment templateMakeups2Fragment) {
        this.f13641a = templateMakeups2Fragment;
    }

    @Override // android.text.style.ClickableSpan
    @JacocoIgnore(ignore = false, key = "isSupportMakeups2", type = 2)
    public final void onClick(@NonNull View view) {
        TemplateMakeups2Fragment templateMakeups2Fragment = this.f13641a;
        K5.a aVar = templateMakeups2Fragment.f13673W;
        if (aVar != null) {
            aVar.cancel();
        }
        C3483a.c(((BaseFragment) templateMakeups2Fragment).mCurrentMode, "attr_portrait_star_close_confirm", "makeup_tab");
        X3.e eVarA = X3.e.a();
        if (eVarA != null) {
            eVarA.cb("19");
        }
        List<com.android.camera.data.data.w> list = templateMakeups2Fragment.f13582s;
        if (list == null || list.isEmpty()) {
            return;
        }
        list.forEach(new E0(templateMakeups2Fragment, 9));
        TemplateMakeupsAdapter templateMakeupsAdapter = templateMakeups2Fragment.f13575l;
        if (templateMakeupsAdapter != null) {
            templateMakeupsAdapter.notifyDataSetChanged();
            View viewFindViewByPosition = templateMakeups2Fragment.f13574k.getLayoutManager().findViewByPosition(templateMakeups2Fragment.f13575l.getNewPos());
            if (viewFindViewByPosition != null) {
                viewFindViewByPosition.performClick();
            }
        }
    }

    @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
    @JacocoIgnore(ignore = false, key = "isSupportMakeups2", type = 2)
    public final void updateDrawState(@NonNull TextPaint textPaint) {
        super.updateDrawState(textPaint);
        textPaint.setUnderlineText(false);
    }
}
