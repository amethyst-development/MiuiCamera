package com.iqiyi.android.qigsaw.core;

import A.N2;
import android.app.Application;
import android.content.Context;
import android.content.Intent;
import android.content.res.Resources;
import android.os.Looper;
import android.os.MessageQueue;
import androidx.annotation.NonNull;
import com.google.android.play.core.splitcompat.SplitCompat;
import com.iqiyi.android.qigsaw.core.common.SplitBaseInfoProvider;
import com.iqiyi.android.qigsaw.core.common.SplitConstants;
import com.iqiyi.android.qigsaw.core.common.SplitLog;
import com.iqiyi.android.qigsaw.core.extension.AABExtension;
import com.iqiyi.android.qigsaw.core.splitdownload.Downloader;
import com.iqiyi.android.qigsaw.core.splitinstall.SplitApkInstaller;
import com.iqiyi.android.qigsaw.core.splitinstall.SplitInstallReporterManager;
import com.iqiyi.android.qigsaw.core.splitinstall.SplitUninstallReporterManager;
import com.iqiyi.android.qigsaw.core.splitload.SplitLoadManagerService;
import com.iqiyi.android.qigsaw.core.splitload.SplitLoadReporterManager;
import com.iqiyi.android.qigsaw.core.splitreport.DefaultSplitInstallReporter;
import com.iqiyi.android.qigsaw.core.splitreport.DefaultSplitLoadReporter;
import com.iqiyi.android.qigsaw.core.splitreport.DefaultSplitUninstallReporter;
import com.iqiyi.android.qigsaw.core.splitreport.DefaultSplitUpdateReporter;
import com.iqiyi.android.qigsaw.core.splitreport.SplitInstallReporter;
import com.iqiyi.android.qigsaw.core.splitreport.SplitLoadReporter;
import com.iqiyi.android.qigsaw.core.splitreport.SplitUninstallReporter;
import com.iqiyi.android.qigsaw.core.splitreport.SplitUpdateReporter;
import com.iqiyi.android.qigsaw.core.splitrequest.splitinfo.SplitUpdateReporterManager;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes3.dex */
public class Qigsaw {
    private static final AtomicReference<Qigsaw> sReference = new AtomicReference<>();
    private final Context context;
    private final String currentProcessName;
    private final Downloader downloader;
    private final boolean isMainProcess;
    private final SplitConfiguration splitConfiguration;

    private Qigsaw(Context context, Downloader downloader, @NonNull SplitConfiguration splitConfiguration) {
        this.context = context;
        this.downloader = downloader;
        this.splitConfiguration = splitConfiguration;
        String packageName = context.getPackageName();
        this.currentProcessName = packageName;
        this.isMainProcess = true;
        SplitLog.i("Qigsaw", N2.g("init currentProcessName = ", packageName), new Object[0]);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void cleanStaleSplits(Context context) {
        try {
            Intent intent = new Intent();
            intent.setClassName(context, "com.iqiyi.android.qigsaw.core.splitinstall.SplitCleanService");
            context.startService(intent);
        } catch (Exception unused) {
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static void install(@NonNull Context context, @NonNull Downloader downloader) {
        install(context, downloader, SplitConfiguration.newBuilder().build());
    }

    private static Qigsaw instance() {
        AtomicReference<Qigsaw> atomicReference = sReference;
        if (atomicReference.get() != null) {
            return atomicReference.get();
        }
        throw new RuntimeException("Have you invoke Qigsaw#install(...)?");
    }

    public static void onApplicationCreated() {
        instance().onCreated();
    }

    public static void onApplicationGetResources(Resources resources) {
        if (!SplitLoadManagerService.hasInstance() || resources == null) {
            return;
        }
        SplitLoadManagerService.getInstance().getResources(resources);
    }

    private void onBaseContextAttached() {
        SplitBaseInfoProvider.setPackageName(this.context.getPackageName());
        boolean zIsQigsawMode = SplitBaseInfoProvider.isQigsawMode();
        if (this.isMainProcess) {
            SplitUpdateReporter defaultSplitUpdateReporter = this.splitConfiguration.updateReporter;
            if (defaultSplitUpdateReporter == null) {
                defaultSplitUpdateReporter = new DefaultSplitUpdateReporter(this.context);
            }
            SplitUpdateReporterManager.install(defaultSplitUpdateReporter);
        }
        Context context = this.context;
        SplitConfiguration splitConfiguration = this.splitConfiguration;
        SplitLoadManagerService.install(context, splitConfiguration.splitLoadMode, zIsQigsawMode, this.isMainProcess, this.currentProcessName, splitConfiguration.workProcesses, splitConfiguration.forbiddenWorkProcesses);
        SplitLoadManagerService.getInstance().injectPathClassloader();
        AABExtension.getInstance().createAndActiveSplitApplication(this.context, zIsQigsawMode);
        SplitCompat.install(this.context);
    }

    private void onCreated() {
        AABExtension.getInstance().onApplicationCreate();
        SplitLoadReporter defaultSplitLoadReporter = this.splitConfiguration.loadReporter;
        if (defaultSplitLoadReporter == null) {
            defaultSplitLoadReporter = new DefaultSplitLoadReporter(this.context);
        }
        SplitLoadReporterManager.install(defaultSplitLoadReporter);
        if (this.isMainProcess) {
            SplitInstallReporter defaultSplitInstallReporter = this.splitConfiguration.installReporter;
            if (defaultSplitInstallReporter == null) {
                defaultSplitInstallReporter = new DefaultSplitInstallReporter(this.context);
            }
            SplitInstallReporterManager.install(defaultSplitInstallReporter);
            SplitUninstallReporter defaultSplitUninstallReporter = this.splitConfiguration.uninstallReporter;
            if (defaultSplitUninstallReporter == null) {
                defaultSplitUninstallReporter = new DefaultSplitUninstallReporter(this.context);
            }
            SplitUninstallReporterManager.install(defaultSplitUninstallReporter);
            Context context = this.context;
            Downloader downloader = this.downloader;
            SplitConfiguration splitConfiguration = this.splitConfiguration;
            SplitApkInstaller.install(context, downloader, splitConfiguration.obtainUserConfirmationDialogClass, splitConfiguration.verifySignature);
            SplitApkInstaller.startUninstallSplits(this.context);
            if (Looper.myLooper() != null) {
                Looper.myQueue().addIdleHandler(new MessageQueue.IdleHandler() { // from class: com.iqiyi.android.qigsaw.core.Qigsaw.1
                    @Override // android.os.MessageQueue.IdleHandler
                    public boolean queueIdle() {
                        Qigsaw.cleanStaleSplits(Qigsaw.this.context);
                        return false;
                    }
                });
            } else {
                cleanStaleSplits(this.context);
            }
        }
        SplitLoadManagerService.getInstance().loadInstalledSplitsWhenAppLaunches();
    }

    public static void registerSplitActivityLifecycleCallbacks(SplitActivityLifecycleCallbacks splitActivityLifecycleCallbacks) {
        Context context = instance().context;
        if (!(context instanceof Application)) {
            throw new RuntimeException("If you want to monitor lifecycle of split activity, Application context must be required for Qigsaw#install(...)!");
        }
        ((Application) context).registerActivityLifecycleCallbacks(splitActivityLifecycleCallbacks);
    }

    public static void unregisterSplitActivityLifecycleCallbacks(SplitActivityLifecycleCallbacks splitActivityLifecycleCallbacks) {
        Context context = instance().context;
        if (!(context instanceof Application)) {
            throw new RuntimeException("If you want to monitor lifecycle of split activity, Application context must be required for Qigsaw#install(...)!");
        }
        ((Application) context).unregisterActivityLifecycleCallbacks(splitActivityLifecycleCallbacks);
    }

    public static boolean updateSplits(Context context, @NonNull String str, @NonNull String str2) {
        try {
            Intent intent = new Intent();
            intent.setClassName(context, "com.iqiyi.android.qigsaw.core.splitrequest.splitinfo.SplitUpdateService");
            intent.putExtra(SplitConstants.NEW_SPLIT_INFO_VERSION, str);
            intent.putExtra(SplitConstants.NEW_SPLIT_INFO_PATH, str2);
            context.startService(intent);
            return true;
        } catch (Exception unused) {
            return false;
        }
    }

    public static void install(@NonNull Context context, @NonNull Downloader downloader, @NonNull SplitConfiguration splitConfiguration) {
        AtomicReference<Qigsaw> atomicReference = sReference;
        Qigsaw qigsaw = new Qigsaw(context, downloader, splitConfiguration);
        while (!atomicReference.compareAndSet(null, qigsaw)) {
            if (atomicReference.get() != null) {
                return;
            }
        }
        instance().onBaseContextAttached();
    }
}
