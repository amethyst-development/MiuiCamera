package com.android.camera.fragment.dialog;

import Ib.g;
import Ib.i;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.os.Bundle;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.DialogFragment;
import com.android.camera.R;
import com.xiaomi.camera.videocast.VideoCastService;
import java.util.LinkedHashMap;
import miuix.appcompat.app.AlertDialog;

/* JADX INFO: loaded from: classes2.dex */
public class VideoCastExitDialogFragment extends DialogFragment {

    public class a implements DialogInterface.OnClickListener {
        public a() {
        }

        @Override // android.content.DialogInterface.OnClickListener
        public final void onClick(DialogInterface dialogInterface, int i10) {
            VideoCastExitDialogFragment.this.dismiss();
        }
    }

    public class b implements DialogInterface.OnClickListener {
        public b() {
        }

        @Override // android.content.DialogInterface.OnClickListener
        public final void onClick(DialogInterface dialogInterface, int i10) {
            i iVar = new i();
            iVar.f3746a = "key_video_cast";
            g gVar = new g();
            gVar.f3742a = new LinkedHashMap();
            gVar.b = new LinkedHashMap();
            gVar.e = new LinkedHashMap();
            iVar.b = gVar;
            iVar.c("exit", "attr_vic_activity");
            iVar.d();
            VideoCastExitDialogFragment videoCastExitDialogFragment = VideoCastExitDialogFragment.this;
            Context context = videoCastExitDialogFragment.getContext();
            String str = VideoCastService.f18592l;
            Intent intent = new Intent(context, (Class<?>) VideoCastService.class);
            intent.setAction("com.xiaomi.camera.videocast.action.FORCE_DISCONNECT");
            intent.putExtra("args", (Bundle) null);
            context.startForegroundService(intent);
            videoCastExitDialogFragment.requireActivity().finish();
        }
    }

    @Override // androidx.fragment.app.DialogFragment
    @NonNull
    public final Dialog onCreateDialog(@Nullable Bundle bundle) {
        AlertDialog.a aVar = new AlertDialog.a(requireActivity());
        aVar.H(R.string.gum);
        aVar.n(R.string.gun);
        aVar.B(R.string.ffq, new b());
        aVar.s(R.string.ffo, new a());
        aVar.d(false);
        return aVar.a();
    }
}
