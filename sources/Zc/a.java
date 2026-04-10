package Zc;

import V3.InterfaceC1070g;
import V3.InterfaceC1075i0;
import java.util.function.Consumer;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class a implements Consumer {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f10554a;
    public final /* synthetic */ int b;

    public /* synthetic */ a(int i10, int i11) {
        this.f10554a = i11;
        this.b = i10;
    }

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        switch (this.f10554a) {
            case 0:
                ((InterfaceC1075i0) obj).N9(this.b);
                break;
            default:
                ((InterfaceC1070g) obj).I2(this.b, Aa.c.spaceIsLow_content_timerburst_infinity_storage_priority_immediately);
                break;
        }
    }
}
