package com.android.camera2.compat.theme.custom.mm.top.editor;

import V3.c1;
import com.android.camera2.compat.theme.custom.mm.top.C1615j;
import com.google.android.datatransport.runtime.scheduling.jobscheduling.AlarmManagerSchedulerBroadcastReceiver;
import com.xiaomi.camera.mivi.qcom.MIVICaptureManagerQcomImpl;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class a implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f17394a;

    /* JADX DEBUG: Marked for inline */
    /* JADX DEBUG: Method not inlined, still used in: [com.android.camera2.compat.theme.custom.mm.top.editor.FragmentTopEditor.initConfirmBar(android.view.View):void, com.google.android.datatransport.runtime.scheduling.jobscheduling.AlarmManagerSchedulerBroadcastReceiver.onReceive(android.content.Context, android.content.Intent):void, com.xiaomi.camera.mivi.qcom.MIVICaptureManagerQcomImpl.handleDSACTimeoutRecords():void] */
    public /* synthetic */ a(int i10) {
        this.f17394a = i10;
    }

    /* JADX DEBUG: Class process forced to load method for inline: com.google.android.datatransport.runtime.scheduling.jobscheduling.AlarmManagerSchedulerBroadcastReceiver.a():void */
    /* JADX DEBUG: Class process forced to load method for inline: com.xiaomi.camera.mivi.qcom.MIVICaptureManagerQcomImpl.e():void */
    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f17394a) {
            case 0:
                TopEditorHelperKt.unLoadTopEditor();
                break;
            case 1:
                AlarmManagerSchedulerBroadcastReceiver.lambda$onReceive$0();
                break;
            case 2:
                MIVICaptureManagerQcomImpl.lambda$handleDSACTimeoutRecords$4();
                break;
            default:
                c1.impl().ifPresent(new C1615j(10));
                break;
        }
    }
}
