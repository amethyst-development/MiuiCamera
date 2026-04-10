package Vb;

import A.C0574i2;
import A.N;
import A.N2;
import A.Q;
import A.T1;
import A.Y0;
import A3.H2;
import Sa.h;
import X0.d;
import X0.e;
import X0.f;
import Xb.p;
import android.content.DialogInterface;
import android.text.TextUtils;
import androidx.fragment.app.FragmentActivity;
import com.android.camera.log.Log;
import com.android.camera.log.LogU;
import com.xiaomi.camera.rx.CameraSchedulers;
import com.xiaomi.camera.upgrade.fragment.UpdateDialogFragment;
import io.reactivex.Single;
import io.reactivex.SingleOnSubscribe;
import io.reactivex.disposables.Disposable;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.l;
import p9.C3149c;
import w7.C3594c;

/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class a implements DialogInterface.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f9035a;
    public final /* synthetic */ Object b;

    public /* synthetic */ a(Object obj, int i10) {
        this.f9035a = i10;
        this.b = obj;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i10) {
        SingleOnSubscribe n5;
        String string;
        int i11 = 5;
        Object obj = this.b;
        int i12 = 0;
        switch (this.f9035a) {
            case 0:
                UpdateDialogFragment updateDialogFragment = (UpdateDialogFragment) obj;
                updateDialogFragment.Ma();
                Iterator<UpdateDialogFragment.a> it = updateDialogFragment.b.iterator();
                l.e(it, "iterator(...)");
                while (it.hasNext()) {
                    UpdateDialogFragment.a next = it.next();
                    l.e(next, "next(...)");
                    next.a(7);
                }
                Ti.b.l();
                break;
            default:
                e eVar = (e) obj;
                if (i10 == -2) {
                    LogU.i("MediaEditorHelper", "requireEditorInstalled: dialog onClick negative");
                    f fVar = eVar.e;
                    if (fVar != null) {
                        fVar.d(false);
                    }
                    eVar.e = null;
                    break;
                } else if (i10 == -1) {
                    LogU.i("MediaEditorHelper", "requireEditorInstalled: dialog onClick positive");
                    FragmentActivity fragmentActivity = eVar.f10013a;
                    eVar.f10014c = p.a(fragmentActivity, 0, false, fragmentActivity.getString(h.msg_installing));
                    Disposable disposable = eVar.d;
                    if (disposable != null) {
                        if (disposable.isDisposed()) {
                            disposable = null;
                        }
                        if (disposable != null) {
                            disposable.dispose();
                        }
                    }
                    List<String> list = C3149c.f27473a;
                    String str = "";
                    try {
                        Object objInvoke = Class.forName("miui.os.MiuiInit").getMethod("getMiuiPreinstallAppPath", String.class).invoke(null, "com.miui.mediaeditor");
                        if (objInvoke == null || (string = objInvoke.toString()) == null) {
                            string = "";
                        }
                        Log.d("SystemSettingUtil", "getMiuiPreinstallAppPath: apk path is ".concat(string), new Object[0]);
                        str = string;
                    } catch (Exception e) {
                        Log.e("SystemSettingUtil", N2.g("getMiuiPreinstallAppPath: ", e.getMessage()), new Object[0]);
                    }
                    if (TextUtils.isEmpty(str) || !H2.l(str)) {
                        Log.d("MediaEditorHelper", Q.e("installTask: srcFile with path ", str, " not exist."), new Object[0]);
                        n5 = new N(5);
                    } else {
                        n5 = C3594c.f29867m ? new d(i12, str, eVar) : new T1(eVar);
                    }
                    eVar.d = Single.create(n5).subscribeOn(CameraSchedulers.sCameraWorkScheduler).observeOn(CameraSchedulers.sMainThreadScheduler).onTerminateDetach().subscribe(new Y0(new X0.c(eVar, i12), i11), new C0574i2(new Cg.f(eVar, 2), 3));
                    break;
                }
                break;
        }
    }
}
