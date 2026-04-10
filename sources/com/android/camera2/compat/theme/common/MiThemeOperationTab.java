package com.android.camera2.compat.theme.common;

import A3.H2;
import android.content.Context;
import android.graphics.Paint;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.android.camera.ModeEditorActivity;
import com.android.camera.R;
import com.android.camera.data.data.o;
import com.android.camera.fragment.mode.FragmentMoreModeBase;
import com.android.camera.fragment.mode.ModeItemDecoration;
import com.android.camera.fragment.mode.more.BaseEditCommonModeAdapter;
import com.android.camera.fragment.mode.more.DragMoreModeRecycleView;
import com.android.camera.fragment.mode.more.EditCommonModeAdapter;
import com.android.camera.module.LongExposureModule;
import com.android.camera.ui.StrokeAdaptiveTextView;
import e0.p;
import g6.C2634a;
import java.util.ArrayList;
import java.util.List;
import k2.InterfaceC2832e;

/* JADX INFO: loaded from: classes2.dex */
public class MiThemeOperationTab implements MiThemeOperationTabIf {
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // com.android.camera2.compat.theme.common.MiThemeOperationTabIf
    public /* bridge */ /* synthetic */ BaseEditCommonModeAdapter getAdapter(List list, FragmentMoreModeBase fragmentMoreModeBase, boolean z4) {
        return getAdapter((List<com.android.camera.data.data.d>) list, fragmentMoreModeBase, z4);
    }

    @Override // com.android.camera2.compat.theme.common.MiThemeOperationTabIf
    public float getDragCommonModeBgHeight(Context context, float f10, float f11) {
        return (f11 * 2.0f) + f10;
    }

    @Override // com.android.camera2.compat.theme.common.MiThemeOperationTabIf
    public Paint getDragFloatViewBackgroundPaint(boolean z4) {
        Paint paint = new Paint(1);
        paint.setColor(Y.d.f10231c.a(R.color.more_mode_edit_drag_float_view_bg_color, z4));
        paint.setStyle(Paint.Style.FILL);
        return paint;
    }

    @Override // com.android.camera2.compat.theme.common.MiThemeOperationTabIf
    public float getDragTextBottomMargin(Context context, float f10, float f11) {
        return context.getResources().getDimensionPixelSize(R.dimen.cww);
    }

    @Override // com.android.camera2.compat.theme.common.MiThemeOperationTabIf
    public int getFragmentModeSelectedLayout() {
        return R.layout.ecf;
    }

    @Override // com.android.camera2.compat.theme.common.MiThemeOperationTabIf
    public RecyclerView.ItemDecoration getItemDecoration(Context context, InterfaceC2832e interfaceC2832e) {
        return new ModeItemDecoration(context, interfaceC2832e);
    }

    @Override // com.android.camera2.compat.theme.common.MiThemeOperationTabIf
    public float getModeItemTextAlpha() {
        return 1.0f;
    }

    @Override // com.android.camera2.compat.theme.common.MiThemeOperationTabIf
    public int getResId(int i10) {
        return i10;
    }

    @Override // com.android.camera2.compat.theme.common.MiThemeOperationTabIf
    public void onDragProgress(DragMoreModeRecycleView dragMoreModeRecycleView, int i10, boolean z4, boolean z7) {
    }

    @Override // com.android.camera2.compat.theme.common.MiThemeOperationTabIf
    public void reInitViewBackground(FrameLayout frameLayout, int i10, TextView textView) {
        if (frameLayout == null) {
            return;
        }
        boolean zK = Y.a.f10219f.k();
        if (p.w(i10)) {
            textView.setTextColor(Y.d.f10231c.a(R.color.mode_selected_color, zK));
        } else {
            Y.d.f10231c.c(frameLayout, R.drawable.bg_external_mode_bg_cv, R.color.background_capsule, zK);
        }
    }

    @Override // com.android.camera2.compat.theme.common.MiThemeOperationTabIf
    public void updateTextState(boolean z4, boolean z7, boolean z10, StrokeAdaptiveTextView strokeAdaptiveTextView) {
        strokeAdaptiveTextView.setEnableStroke(!z4);
        if (z10) {
            strokeAdaptiveTextView.setTextColor(o.x());
            C2634a.i(strokeAdaptiveTextView, null, LongExposureModule.NEXT_UPDATE_DELAY);
            strokeAdaptiveTextView.setAlpha(1.0f);
            strokeAdaptiveTextView.invalidate();
        } else {
            strokeAdaptiveTextView.setTextColor(Y.d.f10231c.a(R.color.mode_unselected_color, z4));
            strokeAdaptiveTextView.setAlpha(z7 ? 0.75f : 1.0f);
            C2634a.i(strokeAdaptiveTextView, null, 400);
        }
        strokeAdaptiveTextView.setSelected(z10);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    @Override // com.android.camera2.compat.theme.common.MiThemeOperationTabIf
    public EditCommonModeAdapter getAdapter(List<com.android.camera.data.data.d> list, FragmentMoreModeBase fragmentMoreModeBase, boolean z4) {
        EditCommonModeAdapter editCommonModeAdapter = new EditCommonModeAdapter();
        editCommonModeAdapter.d = null;
        editCommonModeAdapter.e = false;
        if (Integer.parseInt(((com.android.camera.data.data.d) H2.g(1, list)).f12804p) == 254) {
            editCommonModeAdapter.f14396a = new ArrayList(list.subList(0, list.size() - 1));
        } else {
            editCommonModeAdapter.f14396a = new ArrayList(list);
        }
        editCommonModeAdapter.b = fragmentMoreModeBase;
        editCommonModeAdapter.f14397c = fragmentMoreModeBase.getContext();
        if (fragmentMoreModeBase.getActivity() instanceof ModeEditorActivity) {
            editCommonModeAdapter.e = true;
        }
        editCommonModeAdapter.f14398f = z4;
        return editCommonModeAdapter;
    }
}
