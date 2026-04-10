package com.xiaomi.mimoji.common.mvp.base;

import Ib.g;
import Ib.i;
import V3.Y;
import Wc.c;
import Xb.p;
import android.content.DialogInterface;
import android.view.View;
import com.android.camera.R;
import com.android.camera.fragment.BaseFragment;
import com.android.camera.log.Log;
import java.util.LinkedHashMap;
import miuix.appcompat.app.AlertDialog;

/* JADX INFO: loaded from: classes6.dex */
public abstract class BaseFragmentMimoji extends BaseFragment implements Y, View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public AlertDialog f19442a;

    public static abstract class a implements DialogInterface.OnClickListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public boolean f19443a = false;

        public final boolean a() {
            Log.d("MIMOJI_BaseFragmentMimoji", "isClicked: " + this.f19443a, new Object[0]);
            if (this.f19443a) {
                return true;
            }
            this.f19443a = true;
            return false;
        }
    }

    public class b implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public boolean f19444a = false;

        public final boolean a() {
            Log.d("MIMOJI_BaseFragmentMimoji", "isClicked: " + this.f19444a, new Object[0]);
            if (this.f19444a) {
                return true;
            }
            this.f19444a = true;
            return false;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (this.f19444a) {
                return;
            }
            Log.d("MIMOJI_BaseFragmentMimoji", "showExitConfirm onClick positive", new Object[0]);
            i iVar = new i();
            iVar.f3746a = "key_mimoji_click";
            g gVar = new g();
            gVar.f3742a = new LinkedHashMap();
            gVar.b = new LinkedHashMap();
            gVar.e = new LinkedHashMap();
            iVar.b = gVar;
            iVar.c("mimoji_play_exit", "attr_operate_state");
            iVar.d();
        }
    }

    public final void wc(b bVar) {
        if (this.f19442a != null) {
            return;
        }
        i iVar = new i();
        iVar.f3746a = "key_mimoji_click";
        g gVar = new g();
        gVar.f3742a = new LinkedHashMap();
        gVar.b = new LinkedHashMap();
        gVar.e = new LinkedHashMap();
        iVar.b = gVar;
        iVar.c("exit", "attr_operate_state");
        iVar.d();
        AlertDialog alertDialogB = p.b(getContext(), null, getString(R.string.fp4), getString(R.string.fp3), bVar, null, null, getString(R.string.gm_), new c(1));
        this.f19442a = alertDialogB;
        alertDialogB.setOnDismissListener(new DialogInterface.OnDismissListener() { // from class: Xc.a
            @Override // android.content.DialogInterface.OnDismissListener
            public final void onDismiss(DialogInterface dialogInterface) {
                this.f10145a.f19442a = null;
            }
        });
    }
}
