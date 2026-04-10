package A;

import I2.InterfaceC0884a;
import android.os.Parcelable;
import androidx.fragment.app.FragmentActivity;
import com.android.camera.R;
import com.android.camera.fragment.watermark.wmSettingV2.preference.WmLayoutTypePreference;
import com.android.camera.log.Log;
import com.google.android.datatransport.runtime.scheduling.persistence.EventStore;
import com.google.android.datatransport.runtime.synchronization.SynchronizationGuard;
import com.google.android.gms.tasks.Continuation;
import com.google.android.gms.tasks.Task;
import com.google.firebase.crashlytics.internal.concurrency.CrashlyticsWorker;
import com.xiaomi.continuity.netbus.RegisterServiceResultData;
import f0.C2291D;
import io.reactivex.FlowableEmitter;
import io.reactivex.FlowableOnSubscribe;
import io.reactivex.SingleEmitter;
import io.reactivex.SingleOnSubscribe;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.Callable;
import lc.C2901c;
import lc.InterfaceC2902d;
import miuix.visual.check.VisualCheckBox;
import miuix.visual.check.VisualCheckGroup;
import n9.C3012E;
import r2.C3211a;
import r2.g;
import xc.C3634a;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class T1 implements VisualCheckGroup.b, FlowableOnSubscribe, SingleOnSubscribe, SynchronizationGuard.CriticalSection, Continuation, C2901c.b, g.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Object f154a;

    /* JADX DEBUG: Marked for inline */
    /* JADX DEBUG: Method not inlined, still used in: [M.g.<init>():void, com.android.camera.Camera.ac(com.android.camera.module.loader.base.StartControl):void, com.google.android.datatransport.runtime.scheduling.jobscheduling.Uploader.lambda$upload$1(com.google.android.datatransport.runtime.TransportContext, int, java.lang.Runnable):void, com.google.firebase.crashlytics.internal.concurrency.CrashlyticsWorker.submit(java.util.concurrent.Callable<T>):com.google.android.gms.tasks.Task<T>, miuix.appcompat.internal.view.menu.action.a.e(android.content.Context):android.view.View] */
    public /* synthetic */ T1(Object obj) {
        this.f154a = obj;
    }

    @Override // miuix.visual.check.VisualCheckGroup.b
    public void c(VisualCheckGroup visualCheckGroup, int i10) {
        C3634a c3634a;
        WmLayoutTypePreference wmLayoutTypePreference = (WmLayoutTypePreference) this.f154a;
        Set<Map.Entry<Integer, VisualCheckBox>> setEntrySet = wmLayoutTypePreference.d.entrySet();
        kotlin.jvm.internal.l.e(setEntrySet, "<get-entries>(...)");
        Iterator it = Xe.u.x0(Xe.u.s0(setEntrySet)).iterator();
        while (true) {
            Xe.B b = (Xe.B) it;
            if (!b.f10149a.hasNext()) {
                return;
            }
            Xe.z zVar = (Xe.z) b.next();
            T t10 = zVar.b;
            kotlin.jvm.internal.l.e(t10, "component2(...)");
            Map.Entry entry = (Map.Entry) t10;
            int id2 = ((VisualCheckBox) entry.getValue()).getId();
            LinkedHashMap<Integer, VisualCheckBox> linkedHashMap = wmLayoutTypePreference.d;
            int i11 = zVar.f10171a;
            if (id2 == i10) {
                ((VisualCheckBox) entry.getValue()).setChecked(true);
                Object value = entry.getValue();
                kotlin.jvm.internal.l.e(value, "<get-value>(...)");
                wmLayoutTypePreference.h((VisualCheckBox) value, linkedHashMap.size(), i11, true);
                Object value2 = entry.getValue();
                kotlin.jvm.internal.l.e(value2, "<get-value>(...)");
                wmLayoutTypePreference.i((VisualCheckBox) value2, true);
                wmLayoutTypePreference.f15243j = wmLayoutTypePreference.f15239f.get(i11);
                if (wmLayoutTypePreference.f15242i == null) {
                    com.xiaomi.cam.watermark.b bVarA = C3012E.f26691a.a();
                    if (bVarA != null) {
                        bVarA.O(wmLayoutTypePreference.f15243j);
                    }
                } else {
                    com.xiaomi.cam.watermark.b bVarA2 = C3012E.f26691a.a();
                    if (bVarA2 != null) {
                        bVarA2.O(wmLayoutTypePreference.f15242i + "_" + wmLayoutTypePreference.f15243j);
                    }
                }
                com.xiaomi.cam.watermark.b bVarA3 = C3012E.f26691a.a();
                if (bVarA3 != null && (c3634a = bVarA3.l().f28812c) != null) {
                    G4.a.h("layout_" + wmLayoutTypePreference.f15243j, c3634a.a());
                }
                Log.d("WmLayoutTypePreference", N.g("checkHorizontalGroup->verticalType:", wmLayoutTypePreference.f15242i, ",horizontalType:", wmLayoutTypePreference.f15243j), new Object[0]);
                InterfaceC0884a interfaceC0884a = wmLayoutTypePreference.f15244k;
                if (interfaceC0884a != null) {
                    interfaceC0884a.T4(true);
                }
            } else {
                ((VisualCheckBox) entry.getValue()).setChecked(false);
                Object value3 = entry.getValue();
                kotlin.jvm.internal.l.e(value3, "<get-value>(...)");
                wmLayoutTypePreference.h((VisualCheckBox) value3, linkedHashMap.size(), i11, false);
                Object value4 = entry.getValue();
                kotlin.jvm.internal.l.e(value4, "<get-value>(...)");
                wmLayoutTypePreference.i((VisualCheckBox) value4, false);
            }
        }
    }

    @Override // lc.C2901c.b
    public void e(Parcelable parcelable) {
        ((InterfaceC2902d) this.f154a).onSuccess((RegisterServiceResultData) parcelable);
    }

    @Override // com.google.android.datatransport.runtime.synchronization.SynchronizationGuard.CriticalSection
    public Object execute() {
        return Integer.valueOf(((EventStore) this.f154a).cleanUp());
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // io.reactivex.SingleOnSubscribe
    public void subscribe(SingleEmitter emitter) {
        kotlin.jvm.internal.l.f(emitter, "emitter");
        FragmentActivity fragmentActivity = ((X0.e) this.f154a).f10013a;
        emitter.onError(new IllegalStateException("Failed to invoke preload app installation!"));
    }

    @Override // com.google.android.gms.tasks.Continuation
    public Object then(Task task) {
        return CrashlyticsWorker.lambda$submit$0((Callable) this.f154a, task);
    }

    @Override // r2.g.b
    public C3211a updateResource(int i10) {
        C2291D c2291d = (C2291D) this.f154a;
        boolean zIsSwitchOn = c2291d.isSwitchOn(i10);
        int selectedTopMenuDrawable = c2291d.getSelectedTopMenuDrawable(i10);
        int i11 = c2291d.i(i10);
        C3211a c3211a = new C3211a();
        c3211a.f27802a = selectedTopMenuDrawable;
        c3211a.b = 0;
        c3211a.f27803c = R.string.fdh;
        c3211a.f27804f = null;
        c3211a.f27805g = zIsSwitchOn;
        c3211a.f27806h = true;
        c3211a.f27807i = null;
        c3211a.d = i11;
        c3211a.e = null;
        c3211a.f27808j = false;
        c3211a.f27809k = true;
        return c3211a;
    }

    @Override // io.reactivex.FlowableOnSubscribe
    public void subscribe(FlowableEmitter flowableEmitter) {
        M.g gVar = (M.g) this.f154a;
        gVar.getClass();
        gVar.e = flowableEmitter.serialize();
    }
}
