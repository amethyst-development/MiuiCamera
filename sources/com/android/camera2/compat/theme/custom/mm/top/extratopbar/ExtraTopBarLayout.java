package com.android.camera2.compat.theme.custom.mm.top.extratopbar;

import A.K0;
import A3.C0712n1;
import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.FrameLayout;
import com.android.camera.fragment.top.C1528o;
import com.android.camera2.compat.theme.custom.mm.top.StrikethroughImageView;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.function.Consumer;
import r2.g;

/* JADX INFO: loaded from: classes2.dex */
public class ExtraTopBarLayout extends FrameLayout {
    private IExtraTopBarLayout[] mExtraTopBar;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public ExtraTopBarLayout(Context context) {
        this(context, null);
    }

    private void handleExtraTopBar(Consumer<IExtraTopBarLayout> consumer) {
        Arrays.stream(this.mExtraTopBar).forEach(consumer);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$initView$0(IExtraTopBarLayout iExtraTopBarLayout) {
        iExtraTopBarLayout.initView(this);
    }

    public List<StrikethroughImageView> getViews() {
        ArrayList arrayList = new ArrayList();
        handleExtraTopBar(new com.android.camera2.compat.theme.custom.mm.cinemaster.a(1, arrayList));
        return arrayList;
    }

    public void initView() {
        handleExtraTopBar(new K0(this, 26));
    }

    public void notifyExtraTopBarItemChanged(int i10) {
        handleExtraTopBar(new C0712n1(i10, 4));
    }

    public void notifyThemeChanged() {
        handleExtraTopBar(new C1528o(7));
    }

    public void updateDatas(final int i10, final List<g> list, final View.OnClickListener onClickListener, final IExtraTopBarUIConfig iExtraTopBarUIConfig) {
        handleExtraTopBar(new Consumer() { // from class: com.android.camera2.compat.theme.custom.mm.top.extratopbar.a
            @Override // java.util.function.Consumer
            public final void accept(Object obj) {
                ((IExtraTopBarLayout) obj).updateData(i10, list, onClickListener, iExtraTopBarUIConfig);
            }
        });
    }

    public void updateLayout() {
        handleExtraTopBar(new Y1.d(21));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public ExtraTopBarLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.mExtraTopBar = new IExtraTopBarLayout[]{new StartExtraTopBarFirstPartLayout(), new StartExtraTopBarSecondPartLayout(), new EndExtraTopBarLayout()};
    }
}
