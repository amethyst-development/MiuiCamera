package za;

import A.C0564g2;
import A.C0574i2;
import A.N2;
import Bg.m;
import E2.q;
import O1.u;
import We.n;
import android.R;
import android.content.ActivityNotFoundException;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import androidx.preference.CheckBoxPreference;
import com.android.camera.log.Log;
import com.android.camera.log.LogU;
import com.android.camera2.compat.theme.custom.mm.top.X0;
import com.xiaomi.camera.rx.CameraSchedulers;
import io.reactivex.Single;
import io.reactivex.disposables.Disposable;
import j6.C2802g;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.l;
import miuix.appcompat.app.AlertDialog;
import p9.C3149c;
import w7.C3594c;
import wa.C3597a;

/* JADX INFO: loaded from: classes5.dex */
public final class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final CheckBoxPreference f30674a;
    public final n b;

    public e(CheckBoxPreference pref) {
        l.f(pref, "pref");
        this.f30674a = pref;
        this.b = Ag.a.w(new m(this, 5));
    }

    public final void a() {
        Context context = this.f30674a.getContext();
        l.e(context, "getContext(...)");
        if (Ag.c.x(context, "com.xiaomi.scanner")) {
            return;
        }
        if (C3594c.f29867m && C2802g.c()) {
            return;
        }
        final C3770d c3770d = (C3770d) this.b.getValue();
        final X0 x02 = new X0(this, 3);
        c3770d.getClass();
        Context context2 = c3770d.f30672a;
        if (!Ag.c.x(context2, "com.xiaomi.scanner") && c3770d.b == null) {
            LogU.i("MiScannerHelper", "requireScannerInstalled: show installing dialog");
            DialogInterface.OnClickListener onClickListener = new DialogInterface.OnClickListener() { // from class: za.b
                @Override // android.content.DialogInterface.OnClickListener
                public final void onClick(DialogInterface dialogInterface, int i10) {
                    X0 x03 = x02;
                    if (i10 == -2) {
                        LogU.i("MiScannerHelper", "requireScannerInstalled: dialog onClick negative");
                        x03.invoke(Boolean.FALSE);
                        return;
                    }
                    if (i10 != -1) {
                        return;
                    }
                    LogU.i("MiScannerHelper", "requireScannerInstalled: dialog onClick positive");
                    C3770d c3770d2 = c3770d;
                    Object obj = null;
                    if (!C3594c.f29867m) {
                        Disposable disposable = c3770d2.f30673c;
                        if (disposable != null) {
                            Disposable disposable2 = disposable.isDisposed() ? null : disposable;
                            if (disposable2 != null) {
                                disposable2.dispose();
                            }
                        }
                        c3770d2.f30673c = Single.create(new C0564g2(c3770d2, 11)).subscribeOn(CameraSchedulers.sCameraWorkScheduler).observeOn(CameraSchedulers.sMainThreadScheduler).onTerminateDetach().subscribe(new C0574i2(new K2.c(2, x03, c3770d2), 7), new q(new u(3), 9));
                        return;
                    }
                    List<String> list = C3149c.f27473a;
                    Context context3 = c3770d2.f30672a;
                    Iterator<T> it = C3149c.f27473a.iterator();
                    while (true) {
                        if (!it.hasNext()) {
                            break;
                        }
                        Object next = it.next();
                        if (Ag.c.x(context3, (String) next)) {
                            obj = next;
                            break;
                        }
                    }
                    String str = (String) obj;
                    if (str == null) {
                        Log.e("SystemSettingUtil", "goToDeletedSysAppsSetting: no launcher package found!", new Object[0]);
                        return;
                    }
                    try {
                        Intent intent = new Intent("com.miui.home.settings.action.DELETED_SYSTEM_APPS_SETTINGS");
                        intent.setPackage(str);
                        context3.startActivity(intent);
                    } catch (ActivityNotFoundException e) {
                        Log.e("SystemSettingUtil", N2.g("goToDeletedSysAppsSetting: ", e.getMessage()), new Object[0]);
                    }
                }
            };
            AlertDialog.a aVar = new AlertDialog.a(context2);
            aVar.H(C3597a.confirm_install_scanner_title);
            aVar.n(C3597a.confirm_install_scanner_message);
            aVar.B(C3597a.install_confirmed, onClickListener);
            aVar.s(R.string.cancel, onClickListener);
            aVar.w(new DialogInterface.OnCancelListener() { // from class: za.c
                @Override // android.content.DialogInterface.OnCancelListener
                public final void onCancel(DialogInterface dialogInterface) {
                    LogU.i("MiScannerHelper", "requireScannerInstalled: dialog onCancel");
                    x02.invoke(Boolean.FALSE);
                }
            });
            aVar.x(new com.android.camera2.compat.theme.custom.mm.cinemaster.q(c3770d, 3));
            c3770d.b = aVar.L();
        }
    }
}
