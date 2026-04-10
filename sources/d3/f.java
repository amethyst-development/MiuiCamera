package d3;

import Tg.p;
import com.xiaomi.camera.features.ocr.ui.fragments.FragmentOCRContent;
import java.util.function.Consumer;
import ya.C3712e;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class f implements Consumer {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f20650a;
    public final /* synthetic */ Object b;

    public /* synthetic */ f(Object obj, int i10) {
        this.f20650a = i10;
        this.b = obj;
    }

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        switch (this.f20650a) {
            case 0:
                ((O1.l) this.b).invoke(obj);
                break;
            case 1:
                ((T3.b) obj).za(((FragmentOCRContent) this.b).f18382j);
                break;
            case 2:
                ((p) this.b).invoke(obj);
                break;
            default:
                ((C3712e) this.b).invoke(obj);
                break;
        }
    }
}
