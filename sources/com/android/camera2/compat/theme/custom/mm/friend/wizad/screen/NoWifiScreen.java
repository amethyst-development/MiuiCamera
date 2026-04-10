package com.android.camera2.compat.theme.custom.mm.friend.wizad.screen;

import Ib.g;
import Ib.i;
import W5.a;
import android.view.View;
import android.widget.TextView;
import com.android.camera.R;
import com.android.camera.log.Log;
import com.android.camera2.compat.theme.custom.mm.friend.wizad.FriendWizardFragment;
import com.android.camera2.compat.theme.custom.mm.friend.wizad.FriendWizardScreen;
import java.util.LinkedHashMap;
import w7.C3594c;

/* JADX INFO: loaded from: classes2.dex */
public class NoWifiScreen extends FriendWizardScreen {
    private static final String TAG = "NoWifiScreen";
    private boolean isCancel;

    public NoWifiScreen(FriendWizardFragment friendWizardFragment, View view) {
        super(friendWizardFragment, view);
        this.isCancel = false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$onResume$0(View view) {
        this.isCancel = true;
        getFriendShotWizard().cancelFriendShotService();
    }

    @Override // com.android.camera2.compat.theme.custom.mm.friend.wizad.FriendWizardScreen
    public void onPause() {
        if (this.isCancel) {
            return;
        }
        Log.d(TAG, "onPause: ", new Object[0]);
        getFriendShotWizard().cancelFriendShotService();
    }

    @Override // com.android.camera2.compat.theme.custom.mm.friend.wizad.FriendWizardScreen
    public void onResume() {
        this.isCancel = false;
        Log.d(TAG, "onResume: ", new Object[0]);
        setAlertDialogTitle(R.string.fnj);
        setAlertDialogTipsIconVisible(0);
        getAlertDialogButton(-2).setVisibility(8);
        getAlertDialogButton(-1).setVisibility(0);
        getAlertDialogButton(-1).setText(R.string.ffs);
        getAlertDialogButton(-1).setOnClickListener(new a(this, 0));
        i iVar = new i();
        iVar.f3746a = "key_multi_link_click";
        g gVar = new g();
        gVar.f3742a = new LinkedHashMap();
        gVar.b = new LinkedHashMap();
        gVar.e = new LinkedHashMap();
        iVar.b = gVar;
        iVar.c("tips_network_not_connected", "attr_feature_name");
        iVar.d();
    }

    @Override // com.android.camera2.compat.theme.custom.mm.friend.wizad.FriendWizardScreen
    public void setupViews() {
    }

    public void updateText() {
        ((TextView) this.mSetupWizardView.findViewById(R.id.tv_wizard_no_wifi)).setText(C3594c.f29867m ? R.string.fn9 : R.string.fn_);
    }
}
