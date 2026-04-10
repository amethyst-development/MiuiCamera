package A;

import android.os.Bundle;
import android.util.Size;
import android.util.SparseArray;
import com.android.camera.R;
import com.android.camera.log.Log;
import com.android.camera2.compat.theme.custom.mm.top.TopConfigItemUtil;
import com.google.android.exoplayer2.Bundleable;
import com.google.android.exoplayer2.MediaItem;
import com.google.android.exoplayer2.metadata.id3.Id3Decoder;
import com.google.android.exoplayer2.source.ads.AdPlaybackState;
import io.reactivex.functions.Predicate;
import java.util.List;
import javax.xml.namespace.QName;
import miuix.flexible.view.HyperCellLayout;
import miuix.preference.SingleChoicePreferenceCategory;
import org.apache.xmlbeans.impl.values.TypeStore;
import r2.C3211a;
import r2.g;

/* JADX INFO: renamed from: A.w3, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C0644w3 implements Predicate, g.b, Bundleable.Creator, Id3Decoder.FramePredicate, u2.h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f419a;

    /* JADX DEBUG: Marked for inline */
    /* JADX DEBUG: Method not inlined, still used in: [com.android.camera.module.BaseModule.initializeMetaDataCallback(M extends com.android.camera.module.BaseModule):void, com.android.camera2.compat.theme.custom.mm.top.TopConfigItemUtil.getMotionCaptureItemBuilder():r2.g$a, com.android.camera2.compat.theme.custom.mm.top.TopConfigItemUtil.getTimerItemBuilder():r2.g$a, com.google.android.exoplayer2.MediaItem.LiveConfiguration.<clinit>():void, com.google.android.exoplayer2.metadata.id3.Id3Decoder.<clinit>():void, com.google.android.exoplayer2.source.ads.AdPlaybackState.AdGroup.<clinit>():void] */
    public /* synthetic */ C0644w3(int i10) {
        this.f419a = i10;
    }

    public static final boolean b(int i10, int i11) {
        return (c(i10) & i11) != 0;
    }

    public static final int c(int i10) {
        return 1 << t.i.a(i10);
    }

    public static /* synthetic */ int d(int i10) {
        if (i10 == 1) {
            return 65281;
        }
        if (i10 == 2) {
            return 65282;
        }
        if (i10 == 3) {
            return 65283;
        }
        throw null;
    }

    public static int f(int i10, int i11, TypeStore typeStore, QName qName, int i12, int i13) {
        typeStore.remove_element(qName, i10 - i11);
        return i12 + i13;
    }

    public static SparseArray g(SparseArray sparseArray, int i10, HyperCellLayout.a aVar) {
        sparseArray.put(i10, aVar);
        return new SparseArray();
    }

    public static String h(int i10, String str) {
        StringBuilder sb2 = new StringBuilder(i10);
        sb2.append(str);
        return sb2.toString();
    }

    public static String i(String str, int i10) {
        return str + i10;
    }

    public static String j(String str, Size size) {
        return str + size;
    }

    public static String k(StringBuilder sb2, int i10, String str, int i11, String str2) {
        sb2.append(i10);
        sb2.append(str);
        sb2.append(i11);
        sb2.append(str2);
        return sb2.toString();
    }

    public static String l(StringBuilder sb2, String str, String str2, String str3, String str4) {
        sb2.append(str);
        sb2.append(str2);
        sb2.append(str3);
        sb2.append(str4);
        return sb2.toString();
    }

    public static void m(StringBuffer stringBuffer, String str, String str2, String str3, String str4) {
        stringBuffer.append(str);
        stringBuffer.append(str2);
        stringBuffer.append(str3);
        stringBuffer.append(str4);
    }

    /* JADX DEBUG: Can't inline method, not implemented redirect type for insn: ?: TERNARY null = ((r1v0 int) != (1 int)) ? (wrap:java.lang.String:?: TERNARY null = ((r1v0 int) != (2 int)) ? (wrap:java.lang.String:?: TERNARY null = ((r1v0 int) != (3 int)) ? ("null") : ("TIMER_TYPE_RESET_STATE")) : ("TIMER_TYPE_CANCEL_CONNECTION")) : ("TIMER_TYPE_CANCEL_DISCOVERY") */
    public static /* synthetic */ String n(int i10) {
        return i10 != 1 ? i10 != 2 ? i10 != 3 ? "null" : "TIMER_TYPE_RESET_STATE" : "TIMER_TYPE_CANCEL_CONNECTION" : "TIMER_TYPE_CANCEL_DISCOVERY";
    }

    @Override // u2.h
    public void a(SingleChoicePreferenceCategory preference) {
        kotlin.jvm.internal.l.f(preference, "preference");
        f0.k0 k0Var = (f0.k0) Z.a.i().v(f0.k0.class);
        e0.q qVarF = Z.a.f();
        int iB = qVarF.B(qVarF.f21573r);
        kotlin.jvm.internal.l.c(k0Var);
        if (k0Var.n(iB) && Z.a.f().I()) {
            com.android.camera.data.data.v.s0(k0Var.k(preference.d.toString()), iB);
        }
    }

    public void e(String str) {
        Log.i("DownloadRequest", str, new Object[0]);
    }

    /* JADX DEBUG: Class process forced to load method for inline: com.google.android.exoplayer2.metadata.id3.Id3Decoder.a(int, int, int, int, int):boolean */
    @Override // com.google.android.exoplayer2.metadata.id3.Id3Decoder.FramePredicate
    public boolean evaluate(int i10, int i11, int i12, int i13, int i14) {
        return Id3Decoder.lambda$static$0(i10, i11, i12, i13, i14);
    }

    @Override // com.google.android.exoplayer2.Bundleable.Creator
    public Bundleable fromBundle(Bundle bundle) {
        switch (this.f419a) {
            case 10:
                return MediaItem.LiveConfiguration.lambda$static$0(bundle);
            default:
                return AdPlaybackState.AdGroup.fromBundle(bundle);
        }
    }

    @Override // io.reactivex.functions.Predicate
    public boolean test(Object obj) {
        return !((List) obj).isEmpty();
    }

    @Override // r2.g.b
    public C3211a updateResource(int i10) {
        switch (this.f419a) {
            case 8:
                return TopConfigItemUtil.getMotionCaptureItemBuilder$lambda$263(i10);
            case 9:
                return TopConfigItemUtil.getTimerItemBuilder$lambda$408(i10);
            default:
                boolean zL = com.android.camera.data.data.o.L();
                C3211a c3211a = new C3211a();
                c3211a.f27802a = R.drawable.ic_config_hand_gesture_top_mm;
                c3211a.b = 0;
                c3211a.f27803c = R.string.fny;
                c3211a.f27804f = null;
                c3211a.f27805g = zL;
                c3211a.f27806h = true;
                c3211a.f27807i = null;
                c3211a.d = -1;
                c3211a.e = null;
                c3211a.f27808j = false;
                c3211a.f27809k = true;
                return c3211a;
        }
    }
}
