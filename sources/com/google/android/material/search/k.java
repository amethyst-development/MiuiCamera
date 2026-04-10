package com.google.android.material.search;

import A.C0577j0;
import A.E0;
import V3.X;
import android.content.Context;
import android.widget.TextView;
import com.android.camera.ActivityBase;
import com.android.camera.SensorStateManager;
import com.android.camera.fragment.modeselector.FragmentModeSelector;
import com.android.camera.fragment.settings.CameraPreferenceFragment;
import com.android.camera.log.Log;
import com.android.camera.module.J;
import com.faceunity.core.faceunity.FUSceneKit;
import com.google.firebase.crashlytics.internal.metadata.UserMetadata;
import com.xiaomi.camera.videocast.AuthoriseActivity;
import com.xiaomi.camera.videocast.VideoCastService;
import com.xiaomi.idm.api.IDMBase;
import com.xiaomi.idm.task.SendBlockTask;
import com.xiaomi.microfilm.milive.mode.MiLiveModule;
import com.xiaomi.microfilm.vlog.vv.FragmentVVProcess;
import com.xiaomi.milive.data.LiveWorkspace;
import com.xiaomi.milive.data.LiveWorkspaceItem;
import com.xiaomi.mimoji.common.module.MimojiVideoModule;
import com.xiaomi.mimoji.mimojifu2.ui.fragment.FragmentFu2Emoticon;
import g3.C2626b;
import java.util.ArrayList;
import java.util.Iterator;
import m3.ViewOnTouchListenerC2945A;
import miuix.appcompat.app.AlertDialog;
import miuix.appcompat.app.ProgressDialog;
import miuix.appcompat.internal.app.widget.ActionBarView;
import w3.C3581a;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class k implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f17854a;
    public final /* synthetic */ Object b;

    public /* synthetic */ k(Object obj, int i10) {
        this.f17854a = i10;
        this.b = obj;
    }

    /* JADX DEBUG: Class process forced to load method for inline: com.android.camera.fragment.modeselector.FragmentModeSelector.wc(com.android.camera.fragment.modeselector.FragmentModeSelector):void */
    /* JADX DEBUG: Class process forced to load method for inline: com.google.firebase.crashlytics.internal.metadata.UserMetadata.a(com.google.firebase.crashlytics.internal.metadata.UserMetadata):void */
    /* JADX DEBUG: Class process forced to load method for inline: com.xiaomi.milive.data.LiveWorkspace.b(com.xiaomi.milive.data.LiveWorkspaceItem):void */
    @Override // java.lang.Runnable
    public final void run() {
        int i10 = 1;
        Object obj = this.b;
        switch (this.f17854a) {
            case 0:
                ((SearchView) obj).lambda$requestFocusAndShowKeyboard$8();
                break;
            case 1:
                ((UserMetadata) obj).serializeUserDataIfNeeded();
                break;
            case 2:
                IDMBase.m39tryStartASendBlockTask$lambda14$lambda13((SendBlockTask) obj);
                break;
            case 3:
                ((MiLiveModule) obj).lambda$setOrientationParameter$5();
                break;
            case 4:
                ((FragmentVVProcess) obj).f18940t0 = false;
                break;
            case 5:
                ((TextView) obj).setSelected(true);
                break;
            case 6:
                LiveWorkspace.lambda$restoreWorkspace$1((LiveWorkspaceItem) obj);
                break;
            case 7:
                MimojiVideoModule.lambda$updateFlashPreference$23((String) obj);
                break;
            case 8:
                ((MimojiVideoModule) obj).deleteMimojiCache();
                break;
            case 9:
                int i11 = AuthoriseActivity.f18584j;
                ((AuthoriseActivity) obj).Ji(VideoCastService.e.b);
                break;
            case 10:
                FragmentFu2Emoticon fragmentFu2Emoticon = (FragmentFu2Emoticon) obj;
                ProgressDialog progressDialog = fragmentFu2Emoticon.f19565l;
                if (progressDialog != null) {
                    progressDialog.dismiss();
                    fragmentFu2Emoticon.f19565l = null;
                }
                AlertDialog alertDialog = fragmentFu2Emoticon.f19568o;
                if (alertDialog != null) {
                    alertDialog.dismiss();
                    fragmentFu2Emoticon.f19568o = null;
                }
                break;
            case 11:
                C2626b c2626b = (C2626b) obj;
                c2626b.getClass();
                Log.d("HandleDetectorImpl", "unregisterReceiver", new Object[0]);
                c2626b.f22204i = null;
                ActivityBase activityBase = c2626b.f22201f;
                if (c2626b.e) {
                    try {
                        activityBase.unregisterReceiver(c2626b.f22203h);
                    } catch (IllegalArgumentException e) {
                        Log.e("HandleDetectorImpl", "unregister mReceiver: " + e.getMessage(), new Object[0]);
                    }
                    c2626b.e = false;
                    c2626b.f22199a = false;
                    c2626b.b = false;
                }
                break;
            case 12:
                hd.f fVar = (hd.f) obj;
                if (fVar.f22447e0 != null) {
                    FUSceneKit.getInstance().addScene(fVar.f22447e0.b, new C0577j0(fVar, 7));
                } else {
                    Log.e("MIMOJI_MimojiFu2ControlImpl", "reloadData glBusiness is not initialize", new Object[0]);
                }
                break;
            case 13:
                ((SensorStateManager) obj).l(true);
                break;
            case 14:
                FragmentModeSelector.wc((FragmentModeSelector) obj);
                break;
            case 15:
                ActionBarView.p((ActionBarView) obj);
                break;
            case 16:
                Iterator it = ((ob.q) obj).b.iterator();
                while (it.hasNext()) {
                    ((ob.k) it.next()).onServerHeartBeatAck();
                }
                break;
            case 17:
                rh.h hVar = (rh.h) obj;
                hVar.f28042f.setOnTouchListener(new ViewOnTouchListenerC2945A(hVar, i10));
                break;
            case 18:
                ArrayList<String> arrayList = CameraPreferenceFragment.f14574c0;
                CameraPreferenceFragment cameraPreferenceFragment = (CameraPreferenceFragment) obj;
                cameraPreferenceFragment.mi();
                cameraPreferenceFragment.ri();
                break;
            case 19:
                X.impl().ifPresent(new E0((J) obj, 21));
                break;
            case 20:
                ((C3581a) obj).c(-1);
                break;
            default:
                com.xiaomi.camera.cta.requester.c.d(new z9.b((Context) obj));
                break;
        }
    }
}
