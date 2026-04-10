package I2;

import A.B2;
import A.K0;
import A.K2;
import A.R1;
import A.X1;
import A.b4;
import A3.G0;
import Dh.n;
import K2.m;
import L0.C0929v;
import android.content.Intent;
import android.net.Uri;
import android.os.Parcelable;
import android.text.InputFilter;
import android.text.TextUtils;
import android.util.Pair;
import android.view.LayoutInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.TextView;
import androidx.fragment.app.FragmentActivity;
import androidx.view.result.ActivityResult;
import androidx.view.result.ActivityResultCallback;
import com.android.camera.R;
import com.android.camera.fragment.top.FragmentTopMenu;
import com.android.camera.fragment.watermark.wmSettingV2.WmSettingFragment;
import com.android.camera.fragment.watermark.wmSettingV2.WmSettingFragment.b;
import com.android.camera.fragment.watermark.wmSettingV2.imageCrop.WmSignatureCropActivity;
import com.android.camera.log.Log;
import com.faceunity.core.avatar.model.Avatar;
import com.faceunity.core.entity.FUAnimationBundleData;
import com.faceunity.core.listener.OnExecuteListener;
import com.google.android.datatransport.runtime.scheduling.jobscheduling.Uploader;
import com.google.android.datatransport.runtime.synchronization.SynchronizationGuard;
import com.google.android.exoplayer2.analytics.AnalyticsListener;
import com.google.android.exoplayer2.util.ListenerSet;
import com.xiaomi.camera.rx.CameraSchedulers;
import com.xiaomi.continuity.netbus.AdvertisingResultData;
import com.xiaomi.microfilm.vlogpro.vp.VPWorkspaceActivity;
import com.xiaomi.microfilm.vlogpro.vp.VPWorkspaceAdapter;
import com.xiaomi.milive.data.FavoriteMusicBean;
import com.xiaomi.milive.data.MusicItem;
import com.xiaomi.milive.music.FragmentMusicFavorite;
import f0.C2295H;
import io.reactivex.Observable;
import io.reactivex.ObservableEmitter;
import io.reactivex.ObservableOnSubscribe;
import io.reactivex.functions.Consumer;
import io.reactivex.schedulers.Schedulers;
import io.reactivex.subjects.PublishSubject;
import java.io.File;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.TimeUnit;
import lc.C2901c;
import miuix.appcompat.app.AlertDialog;
import p5.InterfaceC3138d;
import rb.h;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class p implements ActivityResultCallback, n.b, ObservableOnSubscribe, InterfaceC3138d, SynchronizationGuard.CriticalSection, ListenerSet.Event, C2901c.b, OnExecuteListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f3680a;
    public final /* synthetic */ Object b;

    public /* synthetic */ p(Object obj, int i10) {
        this.f3680a = i10;
        this.b = obj;
    }

    @Override // p5.InterfaceC3138d
    public String a(int i10) {
        switch (this.f3680a) {
            case 4:
                return ((FragmentTopMenu) this.b).getResources().getQuantityString(R.plurals.ep6, i10, Integer.valueOf(i10));
            default:
                return ((C2295H) this.b).i(i10).f12802n;
        }
    }

    public void b() {
        C0929v c0929v = (C0929v) this.b;
        synchronized (c0929v.f4618c) {
            c0929v.f4617a.stream().filter(new R1(1)).forEach(new K0(c0929v, 3));
        }
    }

    @Override // lc.C2901c.b
    public void e(Parcelable parcelable) {
        ((h.c) this.b).onSuccess((AdvertisingResultData) parcelable);
    }

    @Override // com.google.android.datatransport.runtime.synchronization.SynchronizationGuard.CriticalSection
    public Object execute() {
        return ((Uploader) this.b).lambda$logAndUpdateState$6();
    }

    @Override // com.google.android.exoplayer2.util.ListenerSet.Event
    public void invoke(Object obj) {
        ((AnalyticsListener) obj).onDrmKeysLoaded((AnalyticsListener.EventTime) this.b);
    }

    @Override // androidx.view.result.ActivityResultCallback
    public void onActivityResult(Object obj) {
        ActivityResult activityResult = (ActivityResult) obj;
        int i10 = WmSettingFragment.f15131B0;
        WmSettingFragment wmSettingFragment = (WmSettingFragment) this.b;
        wmSettingFragment.getClass();
        if (activityResult.getData() != null) {
            K2.m mVar = m.b.f4229a;
            FragmentActivity activity = wmSettingFragment.getActivity();
            Uri data = activityResult.getData().getData();
            mVar.f4228a = wmSettingFragment.new b();
            Intent intent = new Intent();
            intent.putExtra("key_select_img_uri", data.toString());
            intent.setClass(activity, WmSignatureCropActivity.class);
            activity.startActivity(intent);
        }
    }

    @Override // com.faceunity.core.listener.OnExecuteListener
    public void onCompleted() {
        nd.e eVar = (nd.e) this.b;
        Kd.f fVar = eVar.d;
        if (fVar == null || fVar.f4376c == null) {
            eVar.b.processorConfig.setEnableARModel(true, false);
            eVar.b.cameraAnimation.setAnimation(null, false);
            return;
        }
        eVar.b.cameraAnimation.resetCurrentAnimation(false);
        eVar.b.cameraAnimationGraph.setAnimationGraphParam("BaseBlendNodeBlendTime0", 0.0f, false);
        eVar.b.cameraAnimation.setAnimation(new FUAnimationBundleData("pta/camera/ar_cam.bundle"), false);
        eVar.b.processorConfig.setEnableARModel(false, false);
        if (((Avatar) eVar.e.b) != null) {
            ((Avatar) eVar.e.b).processorConfig.setEnableFaceProcessorRotateByHeadCenter(true, false);
        }
    }

    @Override // Dh.n.b
    public void onMenuItemClick(MenuItem menuItem) {
        int i10 = 3;
        int i11 = 1;
        int i12 = 0;
        final VPWorkspaceAdapter vPWorkspaceAdapter = (VPWorkspaceAdapter) this.b;
        vPWorkspaceAdapter.getClass();
        final int groupId = menuItem.getGroupId();
        int itemId = menuItem.getItemId();
        Log.d("VPWorkspaceAdapter", B2.e(groupId, itemId, "menuItemClick index: ", ", action: "), new Object[0]);
        VPWorkspaceActivity vPWorkspaceActivity = vPWorkspaceAdapter.f19157h;
        if (itemId == 1) {
            vPWorkspaceActivity.Ji(vPWorkspaceAdapter.b.get(groupId));
            return;
        }
        if (itemId != 2) {
            if (itemId != 3) {
                return;
            }
            VPWorkspaceAdapter.f("workspace_delete");
            AlertDialog alertDialogB = Xb.p.b(vPWorkspaceActivity, null, vPWorkspaceActivity.getResources().getQuantityString(R.plurals.ep3, 1, 1), vPWorkspaceActivity.getText(R.string.fqs), new X1(vPWorkspaceActivity, groupId, i11), null, null, vPWorkspaceActivity.getString(R.string.fu2), new G0(i10));
            vPWorkspaceActivity.f19151j = alertDialogB;
            alertDialogB.setOnDismissListener(new Nc.t(vPWorkspaceActivity, i12));
            return;
        }
        VPWorkspaceAdapter.f("workspace_rename");
        VPWorkspaceActivity vPWorkspaceActivity2 = vPWorkspaceAdapter.f19153a;
        AlertDialog.a aVar = new AlertDialog.a(vPWorkspaceActivity2);
        View viewInflate = LayoutInflater.from(vPWorkspaceActivity2).inflate(R.layout.e8p, (ViewGroup) null);
        vPWorkspaceAdapter.f19156g = (TextView) viewInflate.findViewById(R.id.vp_user_define_words_tips);
        vPWorkspaceAdapter.f19155f = (EditText) viewInflate.findViewById(R.id.vp_user_define_words);
        vPWorkspaceAdapter.f19155f.setFilters(new InputFilter[]{new K2(vPWorkspaceActivity2.getResources().getInteger(R.integer.e4n))});
        vPWorkspaceAdapter.f19155f.addTextChangedListener(vPWorkspaceAdapter);
        vPWorkspaceAdapter.f19155f.setOnFocusChangeListener(vPWorkspaceAdapter);
        vPWorkspaceAdapter.f19155f.setFocusable(true);
        vPWorkspaceAdapter.f19155f.setFocusableInTouchMode(true);
        PublishSubject publishSubjectCreate = PublishSubject.create();
        aVar.I(vPWorkspaceActivity2.getResources().getString(R.string.gwn));
        aVar.K(viewInflate);
        aVar.C(vPWorkspaceActivity2.getString(R.string.ffs), new Nc.u(publishSubjectCreate, i12));
        aVar.s(R.string.ffo, new Nc.v());
        vPWorkspaceAdapter.d = Observable.merge(bc.d.a(vPWorkspaceAdapter.f19155f), publishSubjectCreate).throttleFirst(500L, TimeUnit.MILLISECONDS).map(new Nc.w(vPWorkspaceAdapter, i12)).observeOn(Schedulers.io()).map(new Nc.x(vPWorkspaceAdapter, i12)).observeOn(CameraSchedulers.sMainThreadScheduler).subscribe(new Consumer() { // from class: Nc.y
            /* JADX WARN: Removed duplicated region for block: B:15:0x0031  */
            /* JADX WARN: Removed duplicated region for block: B:8:0x001b  */
            @Override // io.reactivex.functions.Consumer
            /*
                Code decompiled incorrectly, please refer to instructions dump.
            */
            public final void accept(Object obj) {
                String upperCase;
                Pair pair = (Pair) obj;
                VPWorkspaceAdapter vPWorkspaceAdapter2 = vPWorkspaceAdapter;
                if (vPWorkspaceAdapter2.f19154c != null) {
                    if (((Boolean) pair.second).booleanValue()) {
                        b4.c(vPWorkspaceAdapter2.f19153a, R.string.fed, false);
                    } else {
                        String str = (String) pair.first;
                        if (vPWorkspaceAdapter2.f19155f == null) {
                            upperCase = null;
                            if (upperCase != null) {
                                List<com.xiaomi.microfilm.vlogpro.vp.a> list = vPWorkspaceAdapter2.b;
                                int i13 = groupId;
                                com.xiaomi.microfilm.vlogpro.vp.a aVar2 = list.get(i13);
                                aVar2.getClass();
                                if (Xb.t.o(new File(aVar2.g()), str)) {
                                    vPWorkspaceAdapter2.notifyItemChanged(i13, Boolean.TRUE);
                                }
                            }
                        } else {
                            String strTrim = str.trim();
                            if (!TextUtils.isEmpty(strTrim)) {
                                upperCase = strTrim.toUpperCase(Locale.ENGLISH);
                            }
                            if (upperCase != null) {
                            }
                        }
                    }
                    vPWorkspaceAdapter2.f19154c.dismiss();
                    vPWorkspaceAdapter2.f19154c = null;
                }
                VPWorkspaceAdapter.f("workspace_rename_confirm");
            }
        });
        AlertDialog alertDialogA = aVar.a();
        vPWorkspaceAdapter.f19154c = alertDialogA;
        alertDialogA.setOnShowListener(new Nc.z(vPWorkspaceAdapter, groupId));
        vPWorkspaceAdapter.f19154c.show();
        vPWorkspaceAdapter.f19155f.requestFocus();
    }

    @Override // io.reactivex.ObservableOnSubscribe
    public void subscribe(ObservableEmitter observableEmitter) {
        List<MusicItem> favoriteList;
        FragmentMusicFavorite fragmentMusicFavorite = (FragmentMusicFavorite) this.b;
        FragmentActivity activity = fragmentMusicFavorite.getActivity();
        if (activity == null || activity.getApplicationContext() == null) {
            return;
        }
        Qc.w.b();
        ArrayList arrayList = fragmentMusicFavorite.f19222m;
        arrayList.clear();
        if (Qc.w.f8085g == null) {
            Qc.w.b();
        }
        FavoriteMusicBean favoriteMusicBean = Qc.w.f8085g;
        if (favoriteMusicBean != null) {
            favoriteList = favoriteMusicBean.getFavoriteList();
        } else {
            FavoriteMusicBean favoriteMusicBean2 = new FavoriteMusicBean();
            Qc.w.f8085g = favoriteMusicBean2;
            favoriteList = favoriteMusicBean2.getFavoriteList();
        }
        arrayList.addAll(favoriteList);
        observableEmitter.onNext(arrayList);
        observableEmitter.onComplete();
    }
}
