package miuix.flexible.template;

import android.content.Context;
import android.content.res.Configuration;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import miuix.flexible.view.HyperCellLayout;

/* JADX INFO: loaded from: classes6.dex */
public interface b {
    int getLevel();

    void init(ViewGroup viewGroup, Context context, AttributeSet attributeSet);

    void onAttachedToWindow(ViewGroup viewGroup);

    void onConfigurationChanged(ViewGroup viewGroup, Configuration configuration);

    void onDetachedFromWindow(ViewGroup viewGroup);

    void onFinishInflate(ViewGroup viewGroup);

    void onLayout(ViewGroup viewGroup, boolean z4, int i10, int i11, int i12, int i13);

    int[] onMeasure(ViewGroup viewGroup, int i10, int i11);

    void onViewAdded(ViewGroup viewGroup, View view);

    void onViewRemoved(ViewGroup viewGroup, View view);

    void setLevelCallback(HyperCellLayout.b bVar);
}
