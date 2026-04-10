package com.android.camera2.compat.theme.custom.mm.friend.wizad.screen;

import Dh.d;
import H1.g;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.fragment.app.FragmentActivity;
import com.android.camera.R;
import com.android.camera.jacoco.JacocoForceIgnore;
import com.android.camera.log.Log;
import com.android.camera2.compat.theme.custom.mm.friend.wizad.FriendWizard;
import com.android.camera2.compat.theme.custom.mm.friend.wizad.FriendWizardFragment;
import com.android.camera2.compat.theme.custom.mm.friend.wizad.FriendWizardScreen;
import pb.b;
import tb.C3377a;

/* JADX INFO: loaded from: classes2.dex */
@JacocoForceIgnore
public class TipsScreen extends FriendWizardScreen {
    private static final String TAG = C3377a.a("TipsScreen");
    private boolean isReset;

    public TipsScreen(FriendWizardFragment friendWizardFragment, View view) {
        super(friendWizardFragment, view);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$onResume$0(View view) {
        FragmentActivity activity = this.mFriendWizardFragment.getActivity();
        if (activity == null || b.d(activity)) {
            getFriendShotWizard().showScanView();
        } else {
            getFriendShotWizard().showNoWifiView();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$onResume$1(View view) {
        this.isReset = true;
        getFriendShotWizard().stopFriendShotService();
        getFriendShotWizard().stopTcpChannel();
        getFriendShotWizard().startFriendShotService();
    }

    @Override // com.android.camera2.compat.theme.custom.mm.friend.wizad.FriendWizardScreen
    public void onPause() {
        if (this.isReset) {
            return;
        }
        Log.d(TAG, "onPause: ", new Object[0]);
        FragmentActivity activity = this.mFriendWizardFragment.getActivity();
        if (activity != null && !b.d(activity)) {
            getFriendShotWizard().cancelFriendShotService();
            return;
        }
        getFriendShotWizard().stopFriendShotService();
        getFriendShotWizard().stopServerChannel();
        getFriendShotWizard().release();
        removeFragment();
    }

    @Override // com.android.camera2.compat.theme.custom.mm.friend.wizad.FriendWizardScreen
    public void onResume() {
        this.isReset = false;
        Log.d(TAG, "onResume: ", new Object[0]);
        setAlertDialogTitle(R.string.fnj);
        setAlertDialogTipsIconVisible(8);
        getAlertDialogButton(-2).setVisibility(0);
        getAlertDialogButton(-2).setText(R.string.ffn);
        getAlertDialogButton(-2).setOnClickListener(new g(this, 2));
        getAlertDialogButton(-1).setVisibility(0);
        getAlertDialogButton(-1).setText(R.string.fnb);
        getAlertDialogButton(-1).setOnClickListener(new d(this, 3));
    }

    @Override // com.android.camera2.compat.theme.custom.mm.friend.wizad.FriendWizardScreen
    public void onTimeReached(@NonNull FriendWizard.Timer timer) {
        FriendWizard.Timer timer2 = FriendWizard.Timer.TIMER_TYPE_CANCEL_DISCOVERY;
        if (timer == timer2) {
            FragmentActivity activity = this.mFriendWizardFragment.getActivity();
            if (activity != null && !b.d(activity)) {
                getFriendShotWizard().showNoWifiView();
            } else {
                getFriendShotWizard().showScanView();
                getFriendShotWizard().onTimeReached(timer2);
            }
        }
    }

    @Override // com.android.camera2.compat.theme.custom.mm.friend.wizad.FriendWizardScreen
    public void setupViews() {
    }
}
