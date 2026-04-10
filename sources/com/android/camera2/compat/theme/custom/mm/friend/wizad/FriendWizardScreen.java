package com.android.camera2.compat.theme.custom.mm.friend.wizad;

import I0.c;
import V3.InterfaceC1065d0;
import a2.e;
import android.view.View;
import android.widget.Button;
import androidx.annotation.NonNull;
import androidx.annotation.StringRes;
import com.android.camera.log.Log;
import com.android.camera2.compat.theme.custom.mm.friend.wizad.FriendWizard;
import tb.C3377a;

/* JADX INFO: loaded from: classes2.dex */
public abstract class FriendWizardScreen {
    public static final int BUTTON_NEGATIVE = -2;
    public static final int BUTTON_POSITIVE = -1;
    private static final String TAG = C3377a.a("FriendWizardScreen");
    protected final FriendWizardFragment mFriendWizardFragment;
    protected final View mSetupWizardView;

    public FriendWizardScreen(FriendWizardFragment friendWizardFragment, View view) {
        this.mFriendWizardFragment = friendWizardFragment;
        this.mSetupWizardView = view;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$removeFragment$0(InterfaceC1065d0 interfaceC1065d0) {
        interfaceC1065d0.U3(8, -4, 3);
        Log.d(TAG, "removeFragment: ", new Object[0]);
    }

    public Button getAlertDialogButton(int i10) {
        return this.mFriendWizardFragment.getAlertDialog().getButton(i10);
    }

    public View getContentView() {
        return this.mSetupWizardView;
    }

    public FriendWizard getFriendShotWizard() {
        return this.mFriendWizardFragment.getFriendModeWizard();
    }

    public void onAvailabilityStateChanged(c cVar) {
    }

    public void onConnectivityStateChanged(c cVar) {
    }

    public abstract void onPause();

    public abstract void onResume();

    public void onTimeReached(@NonNull FriendWizard.Timer timer) {
    }

    public void removeFragment() {
        InterfaceC1065d0.impl().ifPresent(new e(21));
    }

    public void setAlertDialogTipsIconVisible(int i10) {
        this.mFriendWizardFragment.getGuideTipsView().setVisibility(i10);
    }

    public void setAlertDialogTitle(@StringRes int i10) {
        this.mFriendWizardFragment.getTitleTextView().setText(i10);
    }

    public void setVisibility(int i10) {
        this.mSetupWizardView.setVisibility(i10);
    }

    public abstract void setupViews();
}
