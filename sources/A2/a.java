package A2;

import F3.n;
import O1.C0968b;
import b0.C1309l0;
import c0.C1409a;
import com.android.camera.fragment.subtitle.FragmentSubtitle;
import com.android.camera2.compat.theme.custom.mm.top.TopConfigItemUtil;
import f0.h0;
import f0.q0;
import java.util.function.Function;
import lf.l;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class a implements Function {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f434a;
    public final /* synthetic */ Object b;

    public /* synthetic */ a(Object obj, int i10) {
        this.f434a = i10;
        this.b = obj;
    }

    /* JADX DEBUG: Class process forced to load method for inline: c0.a.g(c0.a, f0.q0):java.lang.Float */
    /* JADX DEBUG: Class process forced to load method for inline: com.android.camera.fragment.subtitle.FragmentSubtitle.wc(com.android.camera.fragment.subtitle.FragmentSubtitle, f0.h0):java.lang.Boolean */
    @Override // java.util.function.Function
    public final Object apply(Object obj) {
        switch (this.f434a) {
            case 0:
                return Boolean.valueOf(((h0) obj).isSwitchOn(((FragmentSubtitle) this.b).mCurrentMode));
            case 1:
                return Float.valueOf(Float.parseFloat(((C1309l0) obj).getComponentValue(((n) this.b).d)));
            case 2:
                return Float.valueOf(Float.parseFloat(((q0) obj).getComponentValue(((C1409a) this.b).mCurrentMode)));
            case 3:
                return TopConfigItemUtil.getLiveShotItemBuilder$lambda$201$lambda$198((l) this.b, obj);
            case 4:
                return TopConfigItemUtil.getRawItemBuilder$lambda$324((C0968b) this.b, obj);
            default:
                return (Boolean) ((C0968b) this.b).invoke(obj);
        }
    }
}
