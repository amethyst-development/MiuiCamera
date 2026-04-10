package L2;

import A.N2;
import A.b4;
import I2.InterfaceC0884a;
import N0.c;
import Tc.v;
import android.graphics.Color;
import android.os.Parcelable;
import android.view.MotionEvent;
import android.widget.ImageView;
import com.android.camera.R;
import com.android.camera.fragment.top.ExtraAdapter;
import com.android.camera.fragment.watermark.wmSettingV2.preference.WmSignaturePreference;
import com.android.camera.log.Log;
import com.android.camera.log.LogU;
import com.google.android.gms.tasks.Continuation;
import com.google.android.gms.tasks.OnFailureListener;
import com.google.android.gms.tasks.Task;
import com.google.firebase.crashlytics.internal.concurrency.CrashlyticsWorker;
import com.xiaomi.mimoji.common.module.MimojiVideoModule;
import com.xiaomi.mimoji.mimojifu2.ui.fragment.FragmentFu2Emoticon;
import io.reactivex.MaybeEmitter;
import io.reactivex.SingleEmitter;
import io.reactivex.SingleOnSubscribe;
import java.util.concurrent.Callable;
import lc.C2901c;
import miuix.visual.check.VisualCheckBox;
import miuix.visual.check.VisualCheckGroup;
import n9.C3012E;
import xc.C3634a;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class i implements VisualCheckGroup.b, z.e, Continuation, c.a, SingleOnSubscribe, C2901c.b, OnFailureListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Object f4636a;

    /* JADX DEBUG: Marked for inline */
    /* JADX DEBUG: Method not inlined, still used in: [Tc.j.accept(java.lang.Object):void, X0.d.subscribe(io.reactivex.MaybeEmitter):void, com.android.camera.fragment.top.a.run():void, com.android.camera.fragment.watermark.wmSettingV2.preference.WmSignaturePreference.onBindViewHolder(androidx.preference.PreferenceViewHolder):void, com.google.android.exoplayer2.util.a.run():void, com.google.firebase.crashlytics.internal.concurrency.CrashlyticsWorker.submitTask(java.util.concurrent.Callable<com.google.android.gms.tasks.Task<T>>):com.google.android.gms.tasks.Task<T>, com.xiaomi.mimoji.common.module.MimojiVideoModule.addViewForGestureRecognize():void, rb.b.b.onSuccess(com.xiaomi.continuity.netbus.RegisterServiceResultData):void] */
    public /* synthetic */ i(Object obj) {
        this.f4636a = obj;
    }

    @Override // miuix.visual.check.VisualCheckGroup.b
    public void c(VisualCheckGroup visualCheckGroup, int i10) {
        String strSubstring;
        com.xiaomi.cam.watermark.b bVarA;
        C3634a c3634a;
        ImageView imageView;
        C3634a c3634a2;
        ImageView imageView2;
        C3634a c3634a3;
        ImageView imageView3;
        WmSignaturePreference wmSignaturePreference = (WmSignaturePreference) this.f4636a;
        if (i10 == R.id.wm_signature_off) {
            LogU.i("WmSignaturePreference", "click close signature");
            VisualCheckBox visualCheckBox = wmSignaturePreference.f15255f;
            if (visualCheckBox == null || visualCheckBox.getId() != i10) {
                com.xiaomi.cam.watermark.b bVarA2 = C3012E.f26691a.a();
                kotlin.jvm.internal.l.c(bVarA2);
                if (!bVarA2.E()) {
                    b4.c(wmSignaturePreference.getContext(), R.string.gjz, false);
                    VisualCheckBox visualCheckBox2 = wmSignaturePreference.f15255f;
                    if (visualCheckBox2 != null) {
                        visualCheckBox2.setChecked(true);
                        return;
                    }
                    return;
                }
            }
            VisualCheckBox visualCheckBox3 = (VisualCheckBox) visualCheckGroup.findViewById(i10);
            VisualCheckBox visualCheckBox4 = wmSignaturePreference.f15255f;
            if (visualCheckBox4 != null && (imageView3 = (ImageView) visualCheckBox4.findViewById(R.id.watermark_signature_item_delete_icon)) != null) {
                imageView3.setVisibility(4);
            }
            wmSignaturePreference.f15255f = visualCheckBox3;
            C3012E c3012e = C3012E.f26691a;
            com.xiaomi.cam.watermark.b bVarA3 = c3012e.a();
            if (bVarA3 != null) {
                bVarA3.e(false);
            }
            com.xiaomi.cam.watermark.b bVarA4 = c3012e.a();
            if (bVarA4 != null) {
                bVarA4.L(null, false);
            }
            com.xiaomi.cam.watermark.b bVarA5 = c3012e.a();
            if (bVarA5 != null && (c3634a3 = bVarA5.l().f28812c) != null) {
                G4.a.h("signature_off", c3634a3.a());
            }
        } else if (i10 == R.id.wm_signature_default) {
            LogU.i("WmSignaturePreference", "click default signature");
            VisualCheckBox visualCheckBox5 = (VisualCheckBox) visualCheckGroup.findViewById(i10);
            VisualCheckBox visualCheckBox6 = wmSignaturePreference.f15255f;
            if (visualCheckBox6 != null && (imageView2 = (ImageView) visualCheckBox6.findViewById(R.id.watermark_signature_item_delete_icon)) != null) {
                imageView2.setVisibility(4);
            }
            wmSignaturePreference.f15255f = visualCheckBox5;
            C3012E c3012e2 = C3012E.f26691a;
            com.xiaomi.cam.watermark.b bVarA6 = c3012e2.a();
            if (bVarA6 == null || Color.parseColor(bVarA6.q()) != -16777216) {
                com.xiaomi.cam.watermark.b bVarA7 = c3012e2.a();
                if (bVarA7 != null) {
                    com.xiaomi.cam.watermark.b bVarA8 = c3012e2.a();
                    bVarA7.L(bVarA8 != null ? bVarA8.s(true) : null, false);
                }
            } else {
                com.xiaomi.cam.watermark.b bVarA9 = c3012e2.a();
                if (bVarA9 != null) {
                    com.xiaomi.cam.watermark.b bVarA10 = c3012e2.a();
                    bVarA9.L(bVarA10 != null ? bVarA10.s(false) : null, false);
                }
            }
            com.xiaomi.cam.watermark.b bVarA11 = c3012e2.a();
            if (bVarA11 != null) {
                bVarA11.e(true);
            }
            com.xiaomi.cam.watermark.b bVarA12 = c3012e2.a();
            if (bVarA12 != null && (c3634a2 = bVarA12.l().f28812c) != null) {
                G4.a.h("signature_default", c3634a2.a());
            }
        } else if (wmSignaturePreference.f15257h.contains(Integer.valueOf(i10))) {
            int iIndexOf = wmSignaturePreference.f15257h.indexOf(Integer.valueOf(i10));
            VisualCheckBox visualCheckBox7 = (VisualCheckBox) visualCheckGroup.findViewById(i10);
            VisualCheckBox visualCheckBox8 = wmSignaturePreference.f15255f;
            if (visualCheckBox8 != null && (imageView = (ImageView) visualCheckBox8.findViewById(R.id.watermark_signature_item_delete_icon)) != null) {
                imageView.setVisibility(4);
            }
            ((ImageView) visualCheckBox7.findViewById(R.id.watermark_signature_item_delete_icon)).setVisibility(0);
            wmSignaturePreference.f15255f = visualCheckBox7;
            Object tag = visualCheckBox7.getTag();
            String str = tag instanceof String ? (String) tag : null;
            if (str != null) {
                strSubstring = str.substring(Cg.p.a0(str, '/', 0, 6) + 1);
                kotlin.jvm.internal.l.e(strSubstring, "substring(...)");
            } else {
                strSubstring = null;
            }
            C3012E c3012e3 = C3012E.f26691a;
            com.xiaomi.cam.watermark.b bVarA13 = c3012e3.a();
            if (bVarA13 != null) {
                bVarA13.e(true);
            }
            com.xiaomi.cam.watermark.b bVarA14 = c3012e3.a();
            Integer numValueOf = bVarA14 != null ? Integer.valueOf(Color.parseColor(bVarA14.q())) : null;
            if (numValueOf != null && -16777216 == numValueOf.intValue()) {
                if (strSubstring != null) {
                    strN = Cg.m.N(strSubstring, "white", "black");
                }
            } else if (strSubstring != null) {
                strN = Cg.m.N(strSubstring, "black", "white");
            }
            com.xiaomi.cam.watermark.b bVarA15 = c3012e3.a();
            if (bVarA15 != null) {
                bVarA15.L("userData/current/signature/" + strN, false);
            }
            com.xiaomi.cam.watermark.b bVarA16 = c3012e3.a();
            if (bVarA16 != null) {
                bVarA16.H();
            }
            LogU.i("WmSignaturePreference", "click custom signature item , fileName: " + strN);
            if (i10 != R.id.wm_signature_add && (bVarA = c3012e3.a()) != null && (c3634a = bVarA.l().f28812c) != null) {
                G4.a.h("signature_customize_" + (iIndexOf + 1), c3634a.a());
            }
        }
        InterfaceC0884a interfaceC0884a = wmSignaturePreference.f15259j;
        if (interfaceC0884a != null) {
            interfaceC0884a.T4(true);
        }
    }

    @Override // z.e
    public Object d(z.b bVar) {
        ((ExtraAdapter) this.f4636a).getClass();
        return Y.a.e(Y.a.f10219f.f(R.color.white), false);
    }

    /* JADX DEBUG: Multi-variable search result rejected for r1v0, resolved type: android.os.Parcelable */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // lc.C2901c.b
    public void e(Parcelable parcelable) {
        ((rb.c) this.f4636a).onSuccess((Void) parcelable);
    }

    @Override // N0.c.a
    public boolean n(MotionEvent motionEvent) {
        return MimojiVideoModule.lambda$addViewForGestureRecognize$10((v) this.f4636a, motionEvent);
    }

    @Override // com.google.android.gms.tasks.OnFailureListener
    public void onFailure(Exception it) {
        kotlin.jvm.internal.l.f(it, "it");
        Log.d("MlkitWrapper", N2.g("scan: failed, ", it.getMessage()), new Object[0]);
        ((MaybeEmitter) this.f4636a).onComplete();
    }

    @Override // io.reactivex.SingleOnSubscribe
    public void subscribe(SingleEmitter singleEmitter) throws Throwable {
        FragmentFu2Emoticon.wc((FragmentFu2Emoticon) this.f4636a, singleEmitter);
    }

    @Override // com.google.android.gms.tasks.Continuation
    public Object then(Task task) {
        return CrashlyticsWorker.lambda$submitTask$2((Callable) this.f4636a, task);
    }
}
