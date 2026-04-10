package Bg;

import A.N2;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import com.android.camera.base.activity.BaseActivity;
import com.android.camera.log.Log;
import com.google.firebase.sessions.ProcessDataManagerImpl;
import lf.InterfaceC2906a;
import miuix.appcompat.app.AlertDialog;
import yd.e;
import za.C3770d;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class m implements InterfaceC2906a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f1264a;
    public final /* synthetic */ Object b;

    public /* synthetic */ m(Object obj, int i10) {
        this.f1264a = i10;
        this.b = obj;
    }

    @Override // lf.InterfaceC2906a
    public final Object invoke() {
        Object obj = this.b;
        switch (this.f1264a) {
            case 0:
                return obj;
            case 1:
                return ((K4.q) obj).invoke("pref_camera_handle_wheel");
            case 2:
                int i10 = BaseActivity.f12764j;
                final BaseActivity baseActivity = (BaseActivity) obj;
                DialogInterface.OnClickListener onClickListener = new DialogInterface.OnClickListener() { // from class: R.b
                    @Override // android.content.DialogInterface.OnClickListener
                    public final void onClick(DialogInterface dialogInterface, int i11) {
                        int i12 = BaseActivity.f12764j;
                        BaseActivity baseActivity2 = baseActivity;
                        if (i11 == -2) {
                            baseActivity2.finish();
                        } else {
                            if (i11 != -1) {
                                return;
                            }
                            try {
                                baseActivity2.startActivity(new Intent("miui.intent.action.GARBAGE_DEEPCLEAN"));
                            } catch (Exception e) {
                                Log.e("BaseActivity", N2.g("call GARBAGE_CLEANUP error , ", e.getMessage()), new Object[0]);
                            }
                            baseActivity2.finish();
                        }
                    }
                };
                AlertDialog.a aVar = new AlertDialog.a(baseActivity);
                aVar.s(t9.c.no_storage_exit, onClickListener);
                aVar.B(t9.c.no_storage_clear, onClickListener);
                aVar.d(false);
                return aVar.a();
            case 3:
                return ProcessDataManagerImpl.myProcessName_delegate$lambda$0((ProcessDataManagerImpl) obj);
            case 4:
                return new e.b((yd.e) obj);
            default:
                Context context = ((za.e) obj).f30674a.getContext();
                kotlin.jvm.internal.l.e(context, "getContext(...)");
                return new C3770d(context);
        }
    }
}
