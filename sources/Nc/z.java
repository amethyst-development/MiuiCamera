package Nc;

import A.K2;
import Xb.C1116f;
import Xb.I;
import android.content.DialogInterface;
import com.android.camera.R;
import com.xiaomi.camera.basic.Global;
import com.xiaomi.microfilm.vlogpro.vp.VPWorkspaceActivity;
import com.xiaomi.microfilm.vlogpro.vp.VPWorkspaceAdapter;
import java.nio.charset.Charset;

/* JADX INFO: loaded from: classes6.dex */
public final class z implements DialogInterface.OnShowListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f5793a;
    public final /* synthetic */ VPWorkspaceAdapter b;

    /* JADX DEBUG: Incorrect args count in method signature: ()V */
    public z(VPWorkspaceAdapter vPWorkspaceAdapter, int i10) {
        this.b = vPWorkspaceAdapter;
        this.f5793a = i10;
    }

    @Override // android.content.DialogInterface.OnShowListener
    public final void onShow(DialogInterface dialogInterface) {
        VPWorkspaceAdapter vPWorkspaceAdapter = this.b;
        VPWorkspaceActivity vPWorkspaceActivity = vPWorkspaceAdapter.f19153a;
        if (vPWorkspaceActivity != null && C1116f.n(vPWorkspaceActivity.getIntent())) {
            vPWorkspaceActivity.setShowWhenLocked(true);
        }
        vPWorkspaceAdapter.f19155f.setText(vPWorkspaceAdapter.b.get(this.f5793a).f());
        vPWorkspaceAdapter.f19155f.selectAll();
        if (vPWorkspaceAdapter.e == null) {
            vPWorkspaceAdapter.e = Charset.forName(K2.a());
        }
        vPWorkspaceAdapter.f19156g.setText(Global.getContext().getString(R.string.gwt, Integer.valueOf(Ch.j.j(vPWorkspaceAdapter.f19155f.getText().toString()).getBytes(vPWorkspaceAdapter.e).length), Integer.valueOf(vPWorkspaceAdapter.f19153a.getResources().getInteger(R.integer.e4n))));
        I.f(vPWorkspaceAdapter.f19155f);
    }
}
