package com.android.camera2.compat.theme.custom.mm.friend.wizad.screen;

import E2.m;
import I0.c;
import Ib.g;
import Ib.i;
import L2.d;
import V3.U;
import android.content.DialogInterface;
import android.graphics.drawable.Drawable;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.core.content.ContextCompat;
import androidx.recyclerview.widget.DefaultItemAnimator;
import androidx.recyclerview.widget.RecyclerView;
import com.android.camera.ActivityBase;
import com.android.camera.R;
import com.android.camera.jacoco.JacocoForceIgnore;
import com.android.camera.log.Log;
import com.android.camera2.compat.theme.custom.mm.friend.wizad.FriendWizard;
import com.android.camera2.compat.theme.custom.mm.friend.wizad.FriendWizardFragment;
import com.android.camera2.compat.theme.custom.mm.friend.wizad.FriendWizardListAdapter;
import com.android.camera2.compat.theme.custom.mm.friend.wizad.FriendWizardScreen;
import com.xiaomi.camera.ui.layout.CenterAlignedLayoutManager;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import miuix.appcompat.app.AlertDialog;
import ob.q;
import tb.C3377a;

/* JADX INFO: loaded from: classes2.dex */
public class ListScreen extends FriendWizardScreen implements View.OnClickListener {
    private static final String TAG = C3377a.a("ListScreen");
    private boolean isBlockTouch;
    private final FriendWizardListAdapter mAdapter;
    private AlertDialog mConfirmationDialog;
    private final RecyclerView.ItemAnimator mItemAnimator;
    private final RecyclerView.ItemDecoration mItemDecoration;
    private final RecyclerView.LayoutManager mLayoutManager;
    private final RecyclerView mRecyclerView;
    private final List<c> mRemoteDeviceList;

    public ListScreen(FriendWizardFragment friendWizardFragment, View view) {
        int i10;
        int intrinsicHeight;
        super(friendWizardFragment, view);
        ArrayList arrayList = new ArrayList();
        this.mRemoteDeviceList = arrayList;
        this.mRecyclerView = (RecyclerView) getContentView().findViewById(R.id.remote_device_list);
        this.mLayoutManager = new CenterAlignedLayoutManager();
        DefaultItemAnimator defaultItemAnimator = new DefaultItemAnimator();
        this.mItemAnimator = defaultItemAnimator;
        defaultItemAnimator.setChangeDuration(150L);
        defaultItemAnimator.setMoveDuration(150L);
        defaultItemAnimator.setAddDuration(150L);
        ActivityBase activity = getFriendShotWizard().getActivity();
        this.mItemDecoration = new FriendWizardListAdapter.ItemDecoration(activity);
        Drawable drawable = ContextCompat.getDrawable(activity, R.drawable.ic_remote_device_mi_phone);
        if (drawable != null) {
            int intrinsicWidth = drawable.getIntrinsicWidth();
            intrinsicHeight = drawable.getIntrinsicHeight();
            i10 = intrinsicWidth;
        } else {
            i10 = 100;
            intrinsicHeight = 100;
        }
        this.mAdapter = new FriendWizardListAdapter(getFriendShotWizard().getActivity(), arrayList, i10, intrinsicHeight, this);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$onResume$0(View view) {
        c remoteDeviceById = getFriendShotWizard().getRemoteDeviceById(getFriendShotWizard().getSelectedRemoteDeviceId());
        if (remoteDeviceById != null && remoteDeviceById.f3638i == 1) {
            Log.d(TAG, "onClick: " + remoteDeviceById.f3638i, new Object[0]);
            showConfirmDialog(remoteDeviceById);
            return;
        }
        Optional<U> optionalImpl = U.impl();
        if (optionalImpl.isPresent()) {
            optionalImpl.get().tryStopFriendProcess();
        } else {
            getFriendShotWizard().stopFriendShotService();
            getFriendShotWizard().dismiss();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$showConfirmDialog$1(DialogInterface dialogInterface, int i10) {
        AlertDialog alertDialog = this.mConfirmationDialog;
        if (alertDialog != null) {
            alertDialog.dismiss();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void lambda$showConfirmDialog$2(c cVar, DialogInterface dialogInterface, int i10) {
        getFriendShotWizard().stopTimer(FriendWizard.Timer.TIMER_TYPE_CANCEL_CONNECTION);
        getFriendShotWizard().setSelectedRemoteDeviceId("NA");
        this.mAdapter.setSelectDeviceId("NA");
        getFriendShotWizard().sendCancelConnect();
        setAlertDialogTitle(R.string.fnf);
        cVar.f3638i = 0;
        onConnectivityStateChanged(cVar);
        getFriendShotWizard().stopClientChannel();
        i iVar = new i();
        iVar.f3746a = "key_multi_link_click";
        g gVar = new g();
        gVar.f3742a = new LinkedHashMap();
        gVar.b = new LinkedHashMap();
        gVar.e = new LinkedHashMap();
        iVar.b = gVar;
        iVar.c("cancel_connect", "attr_feature_name");
        iVar.d();
    }

    private void refreshData(c cVar) {
        if (!this.mRemoteDeviceList.contains(cVar)) {
            int size = this.mRemoteDeviceList.size();
            this.mRemoteDeviceList.add(cVar);
            this.mAdapter.notifyItemInserted(size);
            return;
        }
        Log.d(TAG, "refreshData: remove device", new Object[0]);
        if (cVar.f3637h == 2) {
            this.mRemoteDeviceList.remove(cVar);
            this.mAdapter.notifyDataSetChanged();
            if (this.mRemoteDeviceList.size() <= 0) {
                getFriendShotWizard().showScanView();
            }
        }
    }

    @JacocoForceIgnore
    private void showConfirmDialog(c cVar) {
        AlertDialog.a aVar = new AlertDialog.a(getFriendShotWizard().getActivity());
        aVar.o(getFriendShotWizard().getActivity().getString(R.string.gkr, new Object[]{cVar.d}));
        aVar.s(R.string.ffo, new m(1, this));
        aVar.B(R.string.ffs, new d(1, this, cVar));
        AlertDialog alertDialogA = aVar.a();
        this.mConfirmationDialog = alertDialogA;
        alertDialogA.setCancelable(false);
        this.mConfirmationDialog.setCanceledOnTouchOutside(false);
        this.mConfirmationDialog.show();
    }

    @Override // com.android.camera2.compat.theme.custom.mm.friend.wizad.FriendWizardScreen
    public void onAvailabilityStateChanged(c cVar) {
        refreshData(cVar);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        FriendWizardListAdapter.RemoteDeviceItemViewHolder remoteDeviceItemViewHolder = (FriendWizardListAdapter.RemoteDeviceItemViewHolder) this.mRecyclerView.getChildViewHolder(view);
        if (remoteDeviceItemViewHolder == null || remoteDeviceItemViewHolder.mDeviceId == "NA") {
            android.util.Log.println(3, TAG, "onClick: illegal view holder");
            return;
        }
        if (Objects.equals(getFriendShotWizard().getSelectedRemoteDeviceId(), "NA")) {
            android.util.Log.println(3, TAG, "onClick: create tcp client");
            setAlertDialogTitle(R.string.gl2);
            FriendWizard friendShotWizard = getFriendShotWizard();
            FriendWizard.Timer timer = FriendWizard.Timer.TIMER_TYPE_CANCEL_CONNECTION;
            friendShotWizard.stopTimer(timer);
            getFriendShotWizard().setSelectedRemoteDeviceId(remoteDeviceItemViewHolder.mDeviceId);
            String str = remoteDeviceItemViewHolder.mDeviceId;
            getFriendShotWizard().connectServerChannel(str);
            this.mAdapter.setSelectDeviceId(str);
            getFriendShotWizard().startTimer(timer);
            return;
        }
        if (!Objects.equals(remoteDeviceItemViewHolder.mDeviceId, getFriendShotWizard().getSelectedRemoteDeviceId())) {
            android.util.Log.println(3, TAG, "onClick: not clickable: holder = " + remoteDeviceItemViewHolder.mDeviceId + ", selected = " + getFriendShotWizard().getSelectedRemoteDeviceId());
            return;
        }
        c remoteDeviceById = getFriendShotWizard().getRemoteDeviceById(getFriendShotWizard().getSelectedRemoteDeviceId());
        if (remoteDeviceById == null) {
            android.util.Log.println(3, TAG, "onClick: can't find selected device");
            return;
        }
        int i10 = remoteDeviceById.f3638i;
        if (i10 == 1) {
            showConfirmDialog(remoteDeviceById);
            return;
        }
        if (i10 == 5 || i10 == 4 || i10 == 3) {
            if (this.isBlockTouch) {
                Log.d(TAG, "onClick: touch isBlock", new Object[0]);
                return;
            }
            setAlertDialogTitle(R.string.gl2);
            FriendWizard friendShotWizard2 = getFriendShotWizard();
            FriendWizard.Timer timer2 = FriendWizard.Timer.TIMER_TYPE_CANCEL_CONNECTION;
            friendShotWizard2.stopTimer(timer2);
            getFriendShotWizard().setSelectedRemoteDeviceId(remoteDeviceItemViewHolder.mDeviceId);
            String str2 = remoteDeviceItemViewHolder.mDeviceId;
            getFriendShotWizard().connectServerChannel(str2);
            this.mAdapter.setSelectDeviceId(str2);
            getFriendShotWizard().startTimer(timer2);
        }
    }

    @Override // com.android.camera2.compat.theme.custom.mm.friend.wizad.FriendWizardScreen
    public void onConnectivityStateChanged(c cVar) {
        android.util.Log.println(3, TAG, "onConnectivityStateChanged: " + cVar.f3638i);
        switch (cVar.f3638i) {
            case 0:
            case 1:
            case 6:
                this.mAdapter.notifyDataSetChanged();
                break;
            case 2:
                getFriendShotWizard().stopTimer(FriendWizard.Timer.TIMER_TYPE_CANCEL_CONNECTION);
                getFriendShotWizard().dismiss();
                break;
            case 3:
            case 4:
            case 5:
            case 7:
                this.isBlockTouch = true;
                setAlertDialogTitle(R.string.fnf);
                this.mAdapter.notifyDataSetChanged();
                getFriendShotWizard().stopTimer(FriendWizard.Timer.TIMER_TYPE_CANCEL_CONNECTION);
                getFriendShotWizard().startTimer(FriendWizard.Timer.TIMER_TYPE_RESET_STATE);
                break;
        }
    }

    @Override // com.android.camera2.compat.theme.custom.mm.friend.wizad.FriendWizardScreen
    public void onPause() {
        this.mRemoteDeviceList.clear();
        AlertDialog alertDialog = this.mConfirmationDialog;
        if (alertDialog != null && alertDialog.isShowing()) {
            this.mConfirmationDialog.dismiss();
            this.mConfirmationDialog = null;
        }
        q qVar = q.b.f27203a;
        if (qVar.d() || qVar.e()) {
            return;
        }
        getFriendShotWizard().stopFriendShotService();
        getFriendShotWizard().stopServerChannel();
        getFriendShotWizard().release();
        removeFragment();
    }

    @Override // com.android.camera2.compat.theme.custom.mm.friend.wizad.FriendWizardScreen
    public void onResume() {
        this.mRemoteDeviceList.clear();
        setAlertDialogTitle(R.string.fnf);
        setAlertDialogTipsIconVisible(8);
        getAlertDialogButton(-1).setVisibility(8);
        getAlertDialogButton(-2).setVisibility(0);
        getAlertDialogButton(-2).setOnClickListener(new Nc.g(this, 1));
        List<c> remoteDeviceList = getFriendShotWizard().getRemoteDeviceList();
        android.util.Log.println(3, TAG, "onResume: list size = " + remoteDeviceList.size());
        if (remoteDeviceList.size() > 0) {
            this.mRemoteDeviceList.addAll(remoteDeviceList);
            this.mAdapter.notifyItemRangeInserted(0, remoteDeviceList.size());
        } else {
            getFriendShotWizard().startFriendShotService();
        }
        this.isBlockTouch = false;
    }

    @Override // com.android.camera2.compat.theme.custom.mm.friend.wizad.FriendWizardScreen
    public void onTimeReached(@NonNull FriendWizard.Timer timer) {
        android.util.Log.println(3, TAG, "onTimeReached:" + timer.type);
        if (timer == FriendWizard.Timer.TIMER_TYPE_CANCEL_CONNECTION) {
            c remoteDeviceById = getFriendShotWizard().getRemoteDeviceById(getFriendShotWizard().getSelectedRemoteDeviceId());
            getFriendShotWizard().sendCancelConnect();
            setAlertDialogTitle(R.string.fnf);
            if (remoteDeviceById != null) {
                remoteDeviceById.f3638i = 5;
                onConnectivityStateChanged(remoteDeviceById);
                return;
            }
            return;
        }
        if (timer == FriendWizard.Timer.TIMER_TYPE_RESET_CONNECTION) {
            getFriendShotWizard().stopServerChannel();
            getFriendShotWizard().createTcpServerChannel();
        } else if (timer != FriendWizard.Timer.TIMER_TYPE_CONNECT_ACK) {
            if (timer == FriendWizard.Timer.TIMER_TYPE_RESET_STATE) {
                this.isBlockTouch = false;
            }
        } else {
            getFriendShotWizard().stopTimer(FriendWizard.Timer.TIMER_TYPE_CANCEL_DISCOVERY);
            getFriendShotWizard().stopServerChannel();
            getFriendShotWizard().createTcpServerChannel();
            getFriendShotWizard().handleRemoteError();
        }
    }

    @Override // com.android.camera2.compat.theme.custom.mm.friend.wizad.FriendWizardScreen
    public void setupViews() {
        this.mAdapter.setSelectDeviceId(getFriendShotWizard().getSelectedRemoteDeviceId());
        this.mRecyclerView.setLayoutManager(this.mLayoutManager);
        this.mRecyclerView.setItemAnimator(this.mItemAnimator);
        this.mRecyclerView.addItemDecoration(this.mItemDecoration);
        this.mRecyclerView.setAdapter(this.mAdapter);
    }
}
