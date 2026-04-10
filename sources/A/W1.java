package A;

import P5.AbstractC0984a;
import P5.C0996g;
import V3.InterfaceC1065d0;
import V3.InterfaceC1095t;
import android.net.Uri;
import android.os.Bundle;
import android.view.View;
import androidx.fragment.app.FragmentActivity;
import com.android.camera.Camera;
import com.android.camera.fragment.diraudio.FragmentAudioGain;
import com.android.camera.fragment.top.FragmentTopAlert;
import com.android.camera.module.loader.base.StartControl;
import com.android.camera2.compat.theme.custom.mm.top.C1612h0;
import com.xiaomi.mimoji.common.module.MimojiModule;
import java.util.ArrayList;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.function.Consumer;
import v3.C3450B;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class W1 implements Consumer {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f181a;
    public final /* synthetic */ Object b;

    public /* synthetic */ W1(Object obj, int i10) {
        this.f181a = i10;
        this.b = obj;
    }

    /* JADX DEBUG: Class process forced to load method for inline: com.android.camera.fragment.diraudio.FragmentAudioGain.Cf(com.android.camera.fragment.diraudio.FragmentAudioGain, V3.c1):void */
    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        Object obj2 = this.b;
        switch (this.f181a) {
            case 0:
                AtomicBoolean atomicBoolean = Camera.f12073b2;
                ((V3.M0) obj).S3(((Camera) obj2).f11995o);
                break;
            case 1:
                V3.e1 e1Var = (V3.e1) obj;
                e1Var.setTipsExtra("mutex_hdr_quality", (Bundle) obj2);
                e1Var.setTipsState("mutex_hdr_quality", true);
                break;
            case 2:
                ((Me.t) obj).f5555a = ((boolean[]) obj2)[0];
                break;
            case 3:
                ((InterfaceC1065d0) obj).B3(StartControl.needReset(((F3.n) obj2).e));
                break;
            case 4:
                ((u3.h) obj).b((ArrayList) obj2);
                break;
            case 5:
                ((R3.m) obj2).f8156c.getClass();
                ((InterfaceC1095t) obj).notifySpecifyDataSetChange(O9.f.pref_camera_iso_title_abbr);
                break;
            case 6:
                FragmentAudioGain.Cf((FragmentAudioGain) obj2, (V3.c1) obj);
                break;
            case 7:
                ((K2.f) obj2).invoke(obj);
                break;
            case 8:
                ((FragmentTopAlert) obj2).lambda$onClick$22((V3.B) obj);
                break;
            case 9:
                ((AbstractC0984a) obj).f0((C0996g) obj2);
                break;
            case 10:
                ((V3.B) obj).M6((float[]) obj2);
                break;
            case 11:
                ((V3.e1) obj).onclickCclock((View) obj2);
                break;
            case 12:
                ((K2.f) obj2).invoke(obj);
                break;
            case 13:
                ((C1612h0) obj2).invoke(obj);
                break;
            case 14:
                ((K2.f) obj2).invoke(obj);
                break;
            case 15:
                ((com.android.camera2.compat.theme.custom.mm.top.N0) obj2).invoke(obj);
                break;
            case 16:
                ((Bg.p) obj2).invoke(obj);
                break;
            case 17:
                ((C1612h0) obj2).invoke(obj);
                break;
            case 18:
                ((K2.f) obj2).invoke(obj);
                break;
            case 19:
                ((MimojiModule) obj2).lambda$onReviewDoneClicked$14((FragmentActivity) obj);
                break;
            case 20:
                ((com.android.camera.module.K) obj2).H9((Uri) obj, true);
                break;
            default:
                ((C3450B) obj2).invoke(obj);
                break;
        }
    }
}
