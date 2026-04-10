package c1;

import V3.B;
import V3.c1;
import V3.e1;
import com.android.camera2.compat.theme.custom.mm.top.MainTopBar;
import java.util.function.Consumer;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class f implements Consumer {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f11616a;
    public final /* synthetic */ int b;

    public /* synthetic */ f(int i10, int i11) {
        this.f11616a = i11;
        this.b = i10;
    }

    /* JADX DEBUG: Class process forced to load method for inline: com.android.camera2.compat.theme.custom.cv.widget.MiuiWidgetUtil.c(int, V3.B):void */
    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        switch (this.f11616a) {
            case 0:
                ((B) obj).B1(271, String.valueOf(this.b));
                break;
            case 1:
                ((e1) obj).updateConfigItem(this.b);
                break;
            case 2:
                ((B) obj).Rg(this.b);
                break;
            default:
                MainTopBar.lambda$onFlashClick$0(this.b, (c1) obj);
                break;
        }
    }
}
