package com.android.camera2.compat.theme.custom.mm.friend.wizad.screen;

import A.C0622s1;
import C1.b;
import H1.f;
import I0.c;
import Ib.g;
import Ib.i;
import V3.U;
import android.util.Log;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import com.android.camera.R;
import com.android.camera2.compat.theme.custom.mm.friend.wizad.FriendWizard;
import com.android.camera2.compat.theme.custom.mm.friend.wizad.FriendWizardFragment;
import com.android.camera2.compat.theme.custom.mm.friend.wizad.FriendWizardScreen;
import java.util.LinkedHashMap;
import java.util.List;
import miuix.androidbasewidget.widget.ProgressBar;
import ob.q;
import tb.C3377a;
import w7.C3594c;

/* JADX INFO: loaded from: classes2.dex */
public class ScanScreen extends FriendWizardScreen {
    private static final String TAG = C3377a.a("ScanScreen");
    private boolean isTimeReached;
    private final ImageView ivFriendWizard;
    private final ProgressBar pbFriendWizardProgress;
    private final TextView tvFriendWizardSearchText;

    public ScanScreen(FriendWizardFragment friendWizardFragment, View view) {
        super(friendWizardFragment, view);
        this.isTimeReached = false;
        this.tvFriendWizardSearchText = (TextView) view.findViewById(R.id.tv_friend_wizard_search_text);
        this.ivFriendWizard = (ImageView) view.findViewById(R.id.iv_friend_wizard_search);
        this.pbFriendWizardProgress = (ProgressBar) view.findViewById(R.id.pb_friend_wizard_progress);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$onResume$0(View view) {
        U.impl().ifPresent(new C0622s1(26));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void lambda$onTimeReached$1(View view) {
        this.isTimeReached = false;
        this.tvFriendWizardSearchText.setText(R.string.fnc);
        this.pbFriendWizardProgress.setVisibility(0);
        this.ivFriendWizard.setVisibility(8);
        getAlertDialogButton(-1).setVisibility(8);
        getFriendShotWizard().startTimer(FriendWizard.Timer.TIMER_TYPE_CANCEL_DISCOVERY);
        getFriendShotWizard().startDisDiscovery();
        i iVar = new i();
        iVar.f3746a = "key_multi_link_click";
        g gVar = new g();
        gVar.f3742a = new LinkedHashMap();
        gVar.b = new LinkedHashMap();
        gVar.e = new LinkedHashMap();
        iVar.b = gVar;
        iVar.c("click_search_again", "attr_feature_name");
        iVar.d();
    }

    @Override // com.android.camera2.compat.theme.custom.mm.friend.wizad.FriendWizardScreen
    public void onAvailabilityStateChanged(c cVar) {
        Log.println(3, TAG, "onAvailabilityStateChanged: ");
        if (cVar.f3637h == 1) {
            getFriendShotWizard().showListView();
        }
    }

    @Override // com.android.camera2.compat.theme.custom.mm.friend.wizad.FriendWizardScreen
    public void onPause() {
        if (q.b.f27203a.e()) {
            return;
        }
        com.android.camera.log.Log.d(TAG, "onPause: ", new Object[0]);
        getFriendShotWizard().stopFriendShotService();
        getFriendShotWizard().stopServerChannel();
        getFriendShotWizard().release();
        removeFragment();
    }

    @Override // com.android.camera2.compat.theme.custom.mm.friend.wizad.FriendWizardScreen
    public void onResume() {
        String str = TAG;
        com.android.camera.log.Log.d(str, "onResume: ", new Object[0]);
        List<c> remoteDeviceList = getFriendShotWizard().getRemoteDeviceList();
        Log.println(3, str, "onResume: list size = " + remoteDeviceList.size());
        if (remoteDeviceList.size() > 0) {
            getFriendShotWizard().showListView();
            return;
        }
        setAlertDialogTitle(R.string.fnj);
        setAlertDialogTipsIconVisible(0);
        if (this.isTimeReached) {
            getAlertDialogButton(-1).setVisibility(0);
        } else {
            getAlertDialogButton(-1).setVisibility(8);
        }
        getAlertDialogButton(-2).setVisibility(0);
        getAlertDialogButton(-2).setText(R.string.ffo);
        getAlertDialogButton(-2).setOnClickListener(new b(2));
    }

    @Override // com.android.camera2.compat.theme.custom.mm.friend.wizad.FriendWizardScreen
    public void onTimeReached(@NonNull FriendWizard.Timer timer) {
        String str = TAG;
        Log.println(3, str, "onTimeReached:" + timer.type);
        if (timer != FriendWizard.Timer.TIMER_TYPE_CANCEL_DISCOVERY) {
            if (timer == FriendWizard.Timer.TIMER_TYPE_RESET_CONNECTION) {
                getFriendShotWizard().stopServerChannel();
                getFriendShotWizard().createTcpServerChannel();
                return;
            }
            return;
        }
        this.isTimeReached = true;
        Log.println(3, str, "onTimeReached: cancel discovery");
        getFriendShotWizard().stopDisDiscovery();
        this.tvFriendWizardSearchText.setText(R.string.fna);
        this.ivFriendWizard.setVisibility(0);
        this.pbFriendWizardProgress.setVisibility(8);
        getAlertDialogButton(-1).setVisibility(0);
        getAlertDialogButton(-1).setText(R.string.fnb);
        getAlertDialogButton(-1).setOnClickListener(new f(this, 1));
        i iVar = new i();
        iVar.f3746a = "key_multi_link_click";
        g gVar = new g();
        gVar.f3742a = new LinkedHashMap();
        gVar.b = new LinkedHashMap();
        gVar.e = new LinkedHashMap();
        iVar.b = gVar;
        iVar.c("tips_no_connectable_devices_found", "attr_feature_name");
        iVar.d();
    }

    @Override // com.android.camera2.compat.theme.custom.mm.friend.wizad.FriendWizardScreen
    public void setupViews() {
        com.android.camera.log.Log.d(TAG, "setupViews: ", new Object[0]);
    }

    public void updateText() {
        ((TextView) this.mSetupWizardView.findViewById(R.id.tv_friend_mode_wizard_scan_content)).setText(C3594c.f29867m ? R.string.fnd : R.string.fne);
    }
}
