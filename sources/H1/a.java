package H1;

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import com.android.camera.R;
import com.android.camera.data.data.v;
import com.android.camera.features.mode.capture.A;
import com.android.camera.ui.StrokeAdaptiveTextView;
import com.android.camera2.compat.theme.MiThemeCompat;
import com.android.camera2.compat.theme.common.MiThemeOperationNewTopMenuInterface;
import e0.q;
import f0.C2292E;
import g6.C2634a;
import p2.c;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class a implements c.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f3257a;
    public final /* synthetic */ Context b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f3258c;

    public /* synthetic */ a(int i10, Context context, int i11) {
        this.f3257a = i10;
        this.b = context;
        this.f3258c = i11;
    }

    @Override // p2.c.b
    public final void a(View view) {
        boolean z4;
        boolean zA;
        ((FrameLayout.LayoutParams) view.getLayoutParams()).gravity = 8388691;
        ImageView imageView = (ImageView) view.findViewById(R.id.tip_image);
        StrokeAdaptiveTextView strokeAdaptiveTextView = (StrokeAdaptiveTextView) view.findViewById(R.id.tip_text);
        C2634a.f(strokeAdaptiveTextView, MiThemeCompat.getImpl().getOperationCommon().getCustomFont(), 700);
        strokeAdaptiveTextView.setEnableStroke(!Y.a.f10219f.b);
        int i10 = this.f3257a;
        if (i10 == 162) {
            zA = com.android.camera.data.data.h.e1();
        } else if (i10 == 180) {
            zA = v.A();
        } else {
            if (i10 != 171) {
                z4 = true;
                MiThemeOperationNewTopMenuInterface operationNewTopMenu = MiThemeCompat.getImpl().getOperationNewTopMenu();
                Context context = this.b;
                operationNewTopMenu.updateCustomViewEntranceItemCvlensFour(view, imageView, strokeAdaptiveTextView, context, z4);
                imageView.setContentDescription(context.getResources().getString(this.f3258c));
                A.e(view);
            }
            q qVarF = Z.a.f();
            int iB = qVarF.B(qVarF.f21573r);
            C2292E c2292e = (C2292E) Z.a.i().v(C2292E.class);
            zA = !(c2292e != null && c2292e.i(iB));
        }
        z4 = zA;
        MiThemeOperationNewTopMenuInterface operationNewTopMenu2 = MiThemeCompat.getImpl().getOperationNewTopMenu();
        Context context2 = this.b;
        operationNewTopMenu2.updateCustomViewEntranceItemCvlensFour(view, imageView, strokeAdaptiveTextView, context2, z4);
        imageView.setContentDescription(context2.getResources().getString(this.f3258c));
        A.e(view);
    }
}
