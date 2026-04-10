package androidx.constraintlayout.core.state;

import P5.AbstractC0984a;
import P5.Z;
import android.media.Image;
import android.widget.TextView;
import b0.C1288b;
import b0.U;
import ba.d;
import com.android.camera.fragment.BaseFilterItemAdapter;
import com.android.camera.fragment.FragmentMasterFilter;
import com.android.camera.log.Log;
import com.android.camera.module.Camera2Module;
import com.google.android.gms.tasks.Continuation;
import com.google.android.gms.tasks.OnCanceledListener;
import com.google.android.gms.tasks.Task;
import com.google.firebase.crashlytics.internal.concurrency.CrashlyticsWorker;
import com.xiaomi.microfilm.dualcam.mode.DualVideoModuleBase;
import e0.q;
import io.reactivex.MaybeEmitter;
import io.reactivex.SingleEmitter;
import io.reactivex.SingleOnSubscribe;
import java.util.Arrays;
import java.util.concurrent.Callable;
import lc.C2901c;
import r2.C3211a;
import r2.g;
import rb.c;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class a implements Interpolator, BaseFilterItemAdapter.b, AbstractC0984a.j, Continuation, SingleOnSubscribe, C2901c.a, g.b, OnCanceledListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Object f11015a;

    /* JADX DEBUG: Marked for inline */
    /* JADX DEBUG: Method not inlined, still used in: [X0.d.subscribe(io.reactivex.MaybeEmitter):void, androidx.constraintlayout.core.state.Transition.getInterpolator(int, java.lang.String):androidx.constraintlayout.core.state.Interpolator, com.android.camera.fragment.FragmentMasterFilter.Eg(int):void, com.android.camera.module.AmbilightModule.startSaveTask(byte[]):void, com.android.camera.module.Camera2Module.updateDecodePreview():void, com.google.firebase.crashlytics.internal.concurrency.CrashlyticsWorker.submitTask(java.util.concurrent.Callable<com.google.android.gms.tasks.Task<T>>, com.google.android.gms.tasks.Continuation<T, com.google.android.gms.tasks.Task<R>>):com.google.android.gms.tasks.Task<R>, com.xiaomi.microfilm.dualcam.mode.DualVideoModuleBase.registerRenderManager():void, e1.a.c():V1.f, r2.e.b():r2.g$a, rb.b.b.onSuccess(com.xiaomi.continuity.netbus.RegisterServiceResultData):void] */
    public /* synthetic */ a(Object obj) {
        this.f11015a = obj;
    }

    @Override // lc.C2901c.a
    public void b(int i10, String str) {
        ((c) this.f11015a).b(i10, str);
    }

    @Override // com.android.camera.fragment.BaseFilterItemAdapter.b
    public void c(String str) {
        TextView textView = ((FragmentMasterFilter) this.f11015a).d;
        if (textView != null) {
            textView.setText(str);
        }
    }

    @Override // androidx.constraintlayout.core.state.Interpolator
    public float getInterpolation(float f10) {
        return Transition.lambda$getInterpolator$0((String) this.f11015a, f10);
    }

    @Override // com.google.android.gms.tasks.OnCanceledListener
    public void onCanceled() {
        Log.d("MlkitWrapper", "scan: canceled", new Object[0]);
        ((MaybeEmitter) this.f11015a).onComplete();
    }

    @Override // P5.AbstractC0984a.j
    public boolean onPreviewFrame(Image image, AbstractC0984a abstractC0984a, int i10) {
        return Camera2Module.lambda$updateDecodePreview$37((d) this.f11015a, image, (Z) abstractC0984a, i10);
    }

    @Override // io.reactivex.SingleOnSubscribe
    public void subscribe(SingleEmitter singleEmitter) throws Exception {
        ((DualVideoModuleBase) this.f11015a).lambda$registerRenderManager$7(singleEmitter);
    }

    /* JADX DEBUG: Class process forced to load method for inline: com.google.firebase.crashlytics.internal.concurrency.CrashlyticsWorker.a(java.util.concurrent.Callable, com.google.android.gms.tasks.Task):com.google.android.gms.tasks.Task */
    @Override // com.google.android.gms.tasks.Continuation
    public Object then(Task task) {
        return CrashlyticsWorker.lambda$submitTask$3((Callable) this.f11015a, task);
    }

    @Override // r2.g.b
    public C3211a updateResource(int i10) {
        U u10 = (U) this.f11015a;
        for (com.android.camera.data.data.d dVar : u10.getItems()) {
            if (Arrays.asList(C1288b.f11254a).contains(dVar.f12804p)) {
                dVar.f12807s = Z.a.g().f20609l;
            }
        }
        q qVarF = Z.a.f();
        int valueDisplayString = u10.getValueDisplayString(qVarF.B(qVarF.f21573r));
        int valueContentDescription = u10.getValueContentDescription(i10);
        int valueSelectedDrawable = u10.getValueSelectedDrawable(i10);
        C3211a c3211a = new C3211a();
        c3211a.f27802a = valueSelectedDrawable;
        c3211a.b = 0;
        c3211a.f27803c = valueDisplayString;
        c3211a.f27804f = null;
        c3211a.f27805g = false;
        c3211a.f27806h = true;
        c3211a.f27807i = null;
        c3211a.d = valueContentDescription;
        c3211a.e = null;
        c3211a.f27808j = false;
        c3211a.f27809k = true;
        return c3211a;
    }
}
