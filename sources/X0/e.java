package X0;

import A.DialogInterfaceOnDismissListenerC0601o;
import A.b4;
import Sa.h;
import android.R;
import android.content.DialogInterface;
import androidx.fragment.app.FragmentActivity;
import com.android.camera.log.Log;
import com.android.camera.log.LogU;
import io.reactivex.disposables.Disposable;
import kotlin.jvm.internal.l;
import miuix.appcompat.app.AlertDialog;
import miuix.appcompat.app.ProgressDialog;

/* JADX INFO: loaded from: classes.dex */
public final class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final FragmentActivity f10013a;
    public AlertDialog b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public ProgressDialog f10014c;
    public Disposable d;
    public f e;

    public e(FragmentActivity context) {
        l.f(context, "context");
        this.f10013a = context;
    }

    public final void a(boolean z4) {
        int i10 = z4 ? h.msg_install_success : h.msg_install_fail;
        FragmentActivity fragmentActivity = this.f10013a;
        String string = fragmentActivity.getString(i10);
        l.e(string, "getString(...)");
        b4.e(fragmentActivity, string, false);
        ProgressDialog progressDialog = this.f10014c;
        if (progressDialog != null) {
            progressDialog.dismiss();
        }
        f fVar = this.e;
        if (fVar != null) {
            fVar.d(z4);
        }
        this.e = null;
        this.f10014c = null;
        this.d = null;
    }

    public final void b(f fVar) {
        this.e = fVar;
        FragmentActivity context = this.f10013a;
        l.f(context, "context");
        if (cb.b.a(context) || Ag.c.x(context, "com.miui.extraphoto")) {
            f fVar2 = this.e;
            if (fVar2 != null) {
                fVar2.d(true);
            }
            this.e = null;
            return;
        }
        if (this.b == null) {
            Log.d("MediaEditorHelper", "requireEditorInstalled: show installing dialog", new Object[0]);
            Vb.a aVar = new Vb.a(this, 1);
            String string = context.getString(h.app_name_media_editor);
            l.e(string, "getString(...)");
            AlertDialog.a aVar2 = new AlertDialog.a(context);
            aVar2.I(context.getString(h.confirm_install_app_title, string));
            aVar2.o(context.getString(h.confirm_install_app_message, string));
            aVar2.B(h.install_confirmed, aVar);
            aVar2.s(R.string.cancel, aVar);
            aVar2.w(new DialogInterface.OnCancelListener() { // from class: X0.b
                @Override // android.content.DialogInterface.OnCancelListener
                public final void onCancel(DialogInterface dialogInterface) {
                    LogU.i("MediaEditorHelper", "requireEditorInstalled: dialog onCancel");
                    e eVar = this.f10009a;
                    f fVar3 = eVar.e;
                    if (fVar3 != null) {
                        fVar3.d(false);
                    }
                    eVar.e = null;
                }
            });
            aVar2.x(new DialogInterfaceOnDismissListenerC0601o(this, 2));
            this.b = aVar2.L();
        }
    }
}
