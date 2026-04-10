package com.android.camera2.compat.theme.custom.mm.friend.wizad;

import A.RunnableC0615q3;
import I0.c;
import android.app.Dialog;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.StringRes;
import androidx.fragment.app.DialogFragment;
import com.android.camera.R;
import com.android.camera2.compat.theme.custom.mm.friend.wizad.FriendWizard;
import com.android.camera2.compat.theme.custom.mm.friend.wizad.screen.ListScreen;
import com.android.camera2.compat.theme.custom.mm.friend.wizad.screen.NoWifiScreen;
import com.android.camera2.compat.theme.custom.mm.friend.wizad.screen.ScanScreen;
import com.android.camera2.compat.theme.custom.mm.friend.wizad.screen.TipsScreen;
import miuix.appcompat.app.AlertDialog;
import tb.C3377a;

/* JADX INFO: loaded from: classes2.dex */
public class FriendWizardFragment extends DialogFragment {
    private static final String TAG = C3377a.a("FriendWizardFragment");

    @StringRes
    private int mAlertDialogTitle;
    private FriendWizardScreen mCurrScreen;
    private FriendWizard mFriendWizard;
    private ImageView mGuideTipsView;
    private ListScreen mListScreen;
    private NoWifiScreen mNoWifiScreen;
    private ScanScreen mScanScreen;
    private TipsScreen mTipsScreen;
    private TextView mTitleTextView;

    private void initTitleView(View view) {
        TextView textView = (TextView) view.findViewById(R.id.tv_friend_mode_wizard_title);
        this.mTitleTextView = textView;
        textView.setText(this.mAlertDialogTitle);
        ImageView imageView = (ImageView) view.findViewById(R.id.iv_wizard_tips);
        this.mGuideTipsView = imageView;
        imageView.setContentDescription(getString(R.string.fn8));
        this.mGuideTipsView.setOnClickListener(new J2.a(this, 2));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$initTitleView$0(View view) {
        showTipsView();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$onAvailabilityStateChanged$1(c cVar) {
        FriendWizardScreen friendWizardScreen = this.mCurrScreen;
        if (friendWizardScreen != null) {
            friendWizardScreen.onAvailabilityStateChanged(cVar);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$onConnectivityStateChanged$2(c cVar) {
        FriendWizardScreen friendWizardScreen = this.mCurrScreen;
        if (friendWizardScreen != null) {
            friendWizardScreen.onConnectivityStateChanged(cVar);
        }
    }

    private void setupScreens(View view) {
        NoWifiScreen noWifiScreen = new NoWifiScreen(this, view.findViewById(R.id.screen_no_wifi));
        this.mNoWifiScreen = noWifiScreen;
        noWifiScreen.updateText();
        this.mNoWifiScreen.setVisibility(8);
        ScanScreen scanScreen = new ScanScreen(this, view.findViewById(R.id.screen_scan));
        this.mScanScreen = scanScreen;
        scanScreen.updateText();
        this.mScanScreen.setVisibility(8);
        ListScreen listScreen = new ListScreen(this, view.findViewById(R.id.screen_list));
        this.mListScreen = listScreen;
        listScreen.setVisibility(8);
        TipsScreen tipsScreen = new TipsScreen(this, view.findViewById(R.id.screen_tips));
        this.mTipsScreen = tipsScreen;
        tipsScreen.setVisibility(8);
    }

    public AlertDialog getAlertDialog() {
        return (AlertDialog) getDialog();
    }

    @StringRes
    public int getAlertDialogTitle() {
        return this.mAlertDialogTitle;
    }

    public FriendWizard getFriendModeWizard() {
        return this.mFriendWizard;
    }

    public ImageView getGuideTipsView() {
        return this.mGuideTipsView;
    }

    public TextView getTitleTextView() {
        return this.mTitleTextView;
    }

    public void onAvailabilityStateChanged(c cVar) {
        Log.println(3, TAG, "onAvailabilityStateChanged");
        getFriendModeWizard().getActivity().runOnUiThread(new RunnableC0615q3(9, this, cVar));
    }

    public void onConnectivityStateChanged(c cVar) {
        Log.println(3, TAG, "onConnectivityStateChanged");
        getFriendModeWizard().getActivity().runOnUiThread(new I.a(5, this, cVar));
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onCreate(@Nullable Bundle bundle) {
        super.onCreate(bundle);
        com.android.camera.log.Log.d(TAG, "onCreate: ", new Object[0]);
    }

    @Override // androidx.fragment.app.DialogFragment
    @NonNull
    public Dialog onCreateDialog(@Nullable Bundle bundle) {
        Log.println(3, TAG, "onCreateDialog");
        AlertDialog.a aVar = new AlertDialog.a(this.mFriendWizard.getActivity());
        aVar.s(R.string.ffo, null);
        aVar.B(R.string.ffp, null);
        View viewInflate = getLayoutInflater().inflate(R.layout.ef4, (ViewGroup) null, false);
        initTitleView(viewInflate);
        aVar.g(viewInflate);
        View viewInflate2 = getLayoutInflater().inflate(R.layout.ef6, (ViewGroup) null, false);
        aVar.K(viewInflate2);
        setupScreens(viewInflate2);
        AlertDialog alertDialogA = aVar.a();
        setCancelable(false);
        alertDialogA.setCanceledOnTouchOutside(false);
        return alertDialogA;
    }

    @Override // androidx.fragment.app.Fragment
    public void onPause() {
        super.onPause();
        Log.println(3, TAG, "onPause");
        FriendWizardScreen friendWizardScreen = this.mCurrScreen;
        if (friendWizardScreen != null) {
            friendWizardScreen.onPause();
            this.mCurrScreen = null;
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onResume() {
        super.onResume();
        Log.println(3, TAG, "onResume");
        if (getActivity() == null || pb.b.d(getActivity())) {
            this.mCurrScreen = this.mScanScreen;
            this.mNoWifiScreen.setVisibility(8);
        } else {
            this.mCurrScreen = this.mNoWifiScreen;
            this.mScanScreen.setVisibility(8);
            this.mListScreen.setVisibility(8);
        }
        this.mTipsScreen.setVisibility(8);
        this.mCurrScreen.setVisibility(0);
        this.mCurrScreen.setupViews();
        this.mCurrScreen.onResume();
    }

    public void onTimeReached(FriendWizard.Timer timer) {
        Log.println(3, TAG, "onTimeReached:" + timer.type);
        FriendWizardScreen friendWizardScreen = this.mCurrScreen;
        if (friendWizardScreen != null) {
            friendWizardScreen.onTimeReached(timer);
        }
    }

    public void setAlertDialogTitle(@StringRes int i10) {
        this.mAlertDialogTitle = i10;
    }

    public void setSetupWizard(FriendWizard friendWizard) {
        this.mFriendWizard = friendWizard;
    }

    public void showListView() {
        Log.println(3, TAG, "showListView");
        FriendWizardScreen friendWizardScreen = this.mCurrScreen;
        if (friendWizardScreen != null) {
            friendWizardScreen.setVisibility(8);
        }
        ListScreen listScreen = this.mListScreen;
        this.mCurrScreen = listScreen;
        listScreen.setVisibility(0);
        this.mCurrScreen.setupViews();
        this.mCurrScreen.onResume();
    }

    public void showNoWifiView() {
        Log.println(3, TAG, "showListView");
        FriendWizardScreen friendWizardScreen = this.mCurrScreen;
        if (friendWizardScreen != null) {
            friendWizardScreen.setVisibility(8);
        }
        NoWifiScreen noWifiScreen = this.mNoWifiScreen;
        this.mCurrScreen = noWifiScreen;
        noWifiScreen.setVisibility(0);
        this.mCurrScreen.setupViews();
        this.mCurrScreen.onResume();
    }

    public void showScanView() {
        Log.println(3, TAG, "showScanView");
        FriendWizardScreen friendWizardScreen = this.mCurrScreen;
        if (friendWizardScreen != null) {
            friendWizardScreen.setVisibility(8);
        }
        ScanScreen scanScreen = this.mScanScreen;
        this.mCurrScreen = scanScreen;
        scanScreen.setVisibility(0);
        this.mCurrScreen.setupViews();
        this.mCurrScreen.onResume();
    }

    public void showTipsView() {
        Log.println(3, TAG, "showTipsView");
        Ag.a.t(getActivity(), 226);
    }
}
