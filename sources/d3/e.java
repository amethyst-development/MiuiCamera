package d3;

import V3.B;
import V3.InterfaceC1065d0;
import android.graphics.Canvas;
import com.android.camera.fragment.smartComposition.SmartCompositionPipView;
import com.android.camera.log.Log;
import com.xiaomi.camera.base.ui.fragments.BaseFragmentV2;
import com.xiaomi.mimoji.gif.FragmentGifEdit;
import f0.C2299a;
import gd.C2643b;
import java.util.function.Consumer;
import net.majorkernelpanic.streaming.io.ArrayByteBufferPool;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class e implements Consumer {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f20649a;
    public final /* synthetic */ Object b;

    public /* synthetic */ e(Object obj, int i10) {
        this.f20649a = i10;
        this.b = obj;
    }

    /* JADX DEBUG: Class process forced to load method for inline: com.xiaomi.mimoji.gif.FragmentGifEdit.Gd(com.xiaomi.mimoji.gif.FragmentGifEdit):java.lang.String */
    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        switch (this.f20649a) {
            case 0:
                ((V2.e) this.b).invoke(obj);
                break;
            case 1:
                Log.d(((BaseFragmentV2) FragmentGifEdit.this).TAG, "back to gif preview", new Object[0]);
                InterfaceC1065d0.impl().ifPresent(new C2643b(0));
                break;
            case 2:
                ((ArrayByteBufferPool) this.b).releaseMemory(((Boolean) obj).booleanValue());
                break;
            case 3:
                ((Bg.n) this.b).invoke(obj);
                break;
            case 4:
                ((B) obj).O3(String.valueOf(((C2299a) this.b).b));
                break;
            default:
                SmartCompositionPipView.a.C0211a c0211a = (SmartCompositionPipView.a.C0211a) obj;
                ((Canvas) this.b).drawRect(c0211a.f14627a, c0211a.b);
                break;
        }
    }
}
