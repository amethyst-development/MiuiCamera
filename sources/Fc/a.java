package Fc;

import A.O0;
import V3.InterfaceC1092r0;
import android.os.Bundle;
import android.view.View;
import androidx.core.view.inputmethod.InputConnectionCompat;
import androidx.core.view.inputmethod.InputContentInfoCompat;
import androidx.view.result.ActivityResultCallback;
import androidx.view.result.ActivityResultCallerKt;
import com.android.camera.R;
import com.android.camera.data.data.w;
import com.android.camera.features.mode.polaroid.ImagePrinterManger;
import com.android.camera.fragment.beauty.BaseImageTextAdapter;
import com.android.camera.fragment.beauty.TemplateMakeupsFragment;
import com.android.camera.fragment.bottom.FragmentBottomPopupTips;
import com.android.camera.log.LogU;
import com.android.camera.preferences.MoreModeTypePreference;
import com.faceunity.core.faceunity.FURenderKit;
import com.faceunity.core.faceunity.FUSceneKit;
import com.faceunity.core.listener.OnExecuteListener;
import com.google.android.gms.tasks.Continuation;
import com.google.android.gms.tasks.Task;
import com.google.firebase.crashlytics.internal.common.SessionReportingCoordinator;
import com.hannto.avocado.lib.ConnectUsbDeviceCallback;
import com.xiaomi.microfilm.milive.FragmentLiveReview;
import e0.p;
import e0.q;
import io.reactivex.ObservableEmitter;
import io.reactivex.ObservableOnSubscribe;
import io.reactivex.functions.Predicate;
import miuix.visual.check.VisualCheckGroup;
import r2.C3211a;
import r2.g;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class a implements ObservableOnSubscribe, ConnectUsbDeviceCallback, VisualCheckGroup.b, Predicate, ActivityResultCallback, InputConnectionCompat.OnCommitContentListener, OnExecuteListener, BaseImageTextAdapter.a, Continuation, g.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f2846a;
    public final /* synthetic */ Object b;

    public /* synthetic */ a(Object obj, int i10) {
        this.f2846a = i10;
        this.b = obj;
    }

    @Override // miuix.visual.check.VisualCheckGroup.b
    public void c(VisualCheckGroup visualCheckGroup, int i10) {
        MoreModeTypePreference moreModeTypePreference = (MoreModeTypePreference) this.b;
        if (i10 == R.id.preference_more_mode_tab_check_box) {
            moreModeTypePreference.i();
            LogU.i("MoreModeStylePreference", "click tab");
        } else if (i10 == R.id.preference_more_mode_popup_check_box) {
            moreModeTypePreference.h();
            LogU.i("MoreModeStylePreference", "click popup");
        }
        moreModeTypePreference.persistString(String.valueOf(moreModeTypePreference.f15851g));
        int i11 = moreModeTypePreference.f15851g;
        if (com.android.camera.data.data.h.C() != i11) {
            q qVarF = Z.a.f();
            qVarF.f();
            qVarF.o(i11, "pref_open_more_mode_type");
            qVarF.b();
            Z.a.f().t(p.class).ifPresent(new O0(i11, 1));
            Z.a.f().Y(163);
        }
        G4.a.b(String.valueOf(moreModeTypePreference.f15851g), "attr_more_mode");
    }

    @Override // com.android.camera.fragment.beauty.BaseImageTextAdapter.a
    public void d1(int i10, boolean z4, View view) {
        TemplateMakeupsFragment templateMakeupsFragment = (TemplateMakeupsFragment) this.b;
        templateMakeupsFragment.getClass();
        Object tag = view.getTag();
        if (tag instanceof w) {
            w wVar = (w) tag;
            InterfaceC1092r0 interfaceC1092r0A = InterfaceC1092r0.a();
            if (interfaceC1092r0A != null) {
                interfaceC1092r0A.z1(wVar.b, templateMakeupsFragment.ah(), wVar.f12825c, true);
            }
        }
    }

    @Override // androidx.view.result.ActivityResultCallback
    public void onActivityResult(Object obj) {
        ActivityResultCallerKt.registerForActivityResult$lambda$1((lf.l) this.b, obj);
    }

    /* JADX DEBUG: Class process forced to load method for inline: androidx.core.view.inputmethod.InputConnectionCompat.a(android.view.View, androidx.core.view.inputmethod.InputContentInfoCompat, int, android.os.Bundle):boolean */
    @Override // androidx.core.view.inputmethod.InputConnectionCompat.OnCommitContentListener
    public boolean onCommitContent(InputContentInfoCompat inputContentInfoCompat, int i10, Bundle bundle) {
        return InputConnectionCompat.lambda$createOnCommitContentListenerUsingPerformReceiveContent$0((View) this.b, inputContentInfoCompat, i10, bundle);
    }

    @Override // com.faceunity.core.listener.OnExecuteListener
    public void onCompleted() {
        int i10 = this.f2846a;
        Object obj = this.b;
        switch (i10) {
            case 6:
                ce.n nVar = (ce.n) obj;
                nVar.getClass();
                FUSceneKit sceneManager = FURenderKit.getInstance().getSceneManager();
                ce.q qVar = nVar.f11823a;
                sceneManager.setCurrentScene(qVar.d, false);
                qVar.d.addAvatar(ce.q.a(qVar.f11832j), new b(nVar, 4), false);
                break;
            default:
                ((nd.e) obj).h();
                break;
        }
    }

    @Override // com.hannto.avocado.lib.ConnectUsbDeviceCallback
    public void onConnect(boolean z4, String str) {
        ImagePrinterManger imagePrinterManger = ((Ja.d) this.b).b;
        if (imagePrinterManger != null) {
            imagePrinterManger.i("USB连接, connected " + z4 + ", message: " + str);
        }
    }

    @Override // io.reactivex.ObservableOnSubscribe
    public void subscribe(ObservableEmitter observableEmitter) {
        ((FragmentLiveReview) this.b).f18783i0 = observableEmitter;
    }

    @Override // io.reactivex.functions.Predicate
    public boolean test(Object obj) {
        return ((FragmentBottomPopupTips) this.b).Cf((p2.g) obj);
    }

    @Override // com.google.android.gms.tasks.Continuation
    public Object then(Task task) {
        return Boolean.valueOf(((SessionReportingCoordinator) this.b).onReportSendComplete(task));
    }

    @Override // r2.g.b
    public C3211a updateResource(int i10) {
        C3211a c3211a = new C3211a();
        c3211a.f27802a = 0;
        c3211a.b = 0;
        c3211a.f27803c = -1;
        c3211a.f27804f = null;
        c3211a.f27805g = false;
        c3211a.f27806h = true;
        c3211a.f27807i = (d0.h) this.b;
        c3211a.d = -1;
        c3211a.e = null;
        c3211a.f27808j = false;
        c3211a.f27809k = true;
        return c3211a;
    }
}
