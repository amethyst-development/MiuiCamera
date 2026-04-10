package com.android.camera.fragment.dialog;

import I0.c;
import I0.d;
import Ib.g;
import Ib.i;
import V3.Q0;
import Xb.G;
import android.app.Dialog;
import android.content.DialogInterface;
import android.os.Bundle;
import android.util.Log;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.DialogFragment;
import com.android.camera.R;
import java.util.Iterator;
import java.util.LinkedHashMap;
import miuix.appcompat.app.AlertDialog;

/* JADX INFO: loaded from: classes2.dex */
public class RemoteOnlineExitDialogFragment extends DialogFragment {

    public class a implements DialogInterface.OnClickListener {
        public a() {
        }

        @Override // android.content.DialogInterface.OnClickListener
        public final void onClick(DialogInterface dialogInterface, int i10) {
            RemoteOnlineExitDialogFragment.this.dismiss();
        }
    }

    public class b implements DialogInterface.OnClickListener {
        public b() {
        }

        @Override // android.content.DialogInterface.OnClickListener
        public final void onClick(DialogInterface dialogInterface, int i10) {
            c cVar;
            i iVar = new i();
            iVar.f3746a = "key_video_cast";
            g gVar = new g();
            gVar.f3742a = new LinkedHashMap();
            gVar.b = new LinkedHashMap();
            gVar.e = new LinkedHashMap();
            iVar.b = gVar;
            iVar.c("exit", "attr_rol_activity");
            iVar.d();
            String str = d.f3639m;
            d dVar = (d) Q0.a();
            if (dVar != null) {
                dVar.h0();
                synchronized (dVar) {
                    try {
                        G.a();
                        Log.println(3, d.f3639m, "getConnectedRemoteDevice: E");
                        Iterator it = dVar.f3641c.values().iterator();
                        while (true) {
                            if (!it.hasNext()) {
                                cVar = null;
                                break;
                            }
                            cVar = (c) it.next();
                            if (cVar != null && cVar.f3638i == 2) {
                                break;
                            }
                        }
                        Log.println(3, d.f3639m, "getConnectedRemoteDevice: X, " + cVar);
                    } catch (Throwable th2) {
                        throw th2;
                    }
                }
                if (cVar != null) {
                    dVar.n(cVar.f3633a);
                } else {
                    dVar.Z();
                }
            }
            RemoteOnlineExitDialogFragment.this.dismiss();
        }
    }

    @Override // androidx.fragment.app.DialogFragment
    @NonNull
    public final Dialog onCreateDialog(@Nullable Bundle bundle) {
        AlertDialog.a aVar = new AlertDialog.a(requireActivity());
        aVar.n(R.string.gkt);
        aVar.B(R.string.ffq, new b());
        aVar.s(R.string.ffo, new a());
        aVar.d(false);
        return aVar.a();
    }
}
