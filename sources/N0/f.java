package N0;

import L0.EnumC0933z;
import L0.InterfaceC0915g;
import Q0.n;
import V3.InterfaceC1098u0;
import android.graphics.Rect;
import android.util.Range;
import android.widget.SeekBar;
import b0.C1336z0;
import b1.InterfaceC1337a;
import com.android.camera.module.BaseModule;
import com.xiaomi.mimoji.common.bean.MimojiFilterItem;
import com.xiaomi.mimoji.common.fragment.bottomlist.FragmentMimojiBottomList;
import j6.C2797b;
import java.util.ArrayList;
import java.util.function.Consumer;
import miui.hardware.display.DisplayFeatureManager;
import v3.C3449A;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class f implements Consumer {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f5586a;
    public final /* synthetic */ int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f5587c;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public /* synthetic */ f(int i10, Rect rect) {
        this.f5586a = 0;
        this.b = i10;
        this.f5587c = rect;
    }

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        switch (this.f5586a) {
            case 0:
                for (InterfaceC0915g interfaceC0915g : (ArrayList) obj) {
                    int i10 = this.b;
                    if ((i10 == 1 && interfaceC0915g.c() == EnumC0933z.b) || (i10 == 2 && interfaceC0915g.c() == EnumC0933z.f4625a)) {
                        n nVarT = interfaceC0915g.t();
                        if (nVarT != null) {
                            ((Rect) this.f5587c).set(nVarT.b);
                            break;
                        }
                    }
                }
                break;
            case 1:
                ((Yc.b) obj).Eh((MimojiFilterItem) ((FragmentMimojiBottomList) this.f5587c).f19386j.mList.get(this.b));
                break;
            case 2:
                ((InterfaceC1098u0) obj).q6((C1336z0) this.f5587c, this.b, false);
                break;
            case 3:
                BaseModule baseModule = (BaseModule) obj;
                Range<Float> rangeF = baseModule.getZoomManager().F();
                baseModule.getZoomManager().c0(((Float) rangeF.getLower()).floatValue() + (((((Float) rangeF.getUpper()).floatValue() - ((Float) rangeF.getLower()).floatValue()) / ((SeekBar) this.f5587c).getMax()) * this.b), 8);
                break;
            default:
                InterfaceC1337a interfaceC1337a = (InterfaceC1337a) obj;
                C3449A c3449a = (C3449A) this.f5587c;
                c3449a.getClass();
                c3449a.b = interfaceC1337a.Q5();
                interfaceC1337a.Ac(this.b);
                if ("lcd".equals(C2797b.f22999o)) {
                    try {
                        DisplayFeatureManager.getInstance().setScreenEffect(7, 1);
                    } catch (Throwable unused) {
                        return;
                    }
                }
                break;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public /* synthetic */ f(Object obj, int i10, int i11) {
        this.f5586a = i11;
        this.f5587c = obj;
        this.b = i10;
    }
}
