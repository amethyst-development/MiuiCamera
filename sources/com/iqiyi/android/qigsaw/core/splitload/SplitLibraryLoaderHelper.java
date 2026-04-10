package com.iqiyi.android.qigsaw.core.splitload;

import android.annotation.SuppressLint;
import android.app.Application;
import android.content.Context;
import androidx.annotation.RestrictTo;
import com.iqiyi.android.qigsaw.core.splitrequest.splitinfo.SplitInfo;
import com.iqiyi.android.qigsaw.core.splitrequest.splitinfo.SplitInfoManagerService;
import com.iqiyi.android.qigsaw.core.splitrequest.splitinfo.SplitPathManager;
import java.io.File;
import java.util.Collection;
import java.util.Iterator;

/* JADX INFO: loaded from: classes3.dex */
@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
public class SplitLibraryLoaderHelper {
    static final /* synthetic */ boolean $assertionsDisabled = false;

    /* JADX WARN: Code restructure failed: missing block: B:41:0x0023, code lost:
    
        continue;
     */
    @SuppressLint({"UnsafeDynamicallyLoadedCode"})
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static boolean loadSplitLibrary(Context context, String str) {
        Collection<SplitInfo> allSplitInfo;
        if (!SplitLoadManagerService.hasInstance() || SplitLoadManagerService.getInstance().splitLoadMode() != 1 || (allSplitInfo = SplitInfoManagerService.getInstance().getAllSplitInfo(context)) == null) {
            return false;
        }
        for (SplitInfo splitInfo : allSplitInfo) {
            if (splitInfo.hasLibs()) {
                Iterator<SplitInfo.LibInfo.Lib> it = splitInfo.getLibInfo().getLibs().iterator();
                while (true) {
                    if (it.hasNext()) {
                        SplitInfo.LibInfo.Lib next = it.next();
                        if (next.getName().equals(System.mapLibraryName(str))) {
                            if (context instanceof Application) {
                                try {
                                    System.load(SplitPathManager.require().getSplitLibDir(splitInfo).getAbsolutePath() + File.separator + next.getName());
                                    return true;
                                } catch (UnsatisfiedLinkError unused) {
                                    return false;
                                }
                            }
                            SplitDexClassLoader classLoader = SplitApplicationLoaders.getInstance().getClassLoader(splitInfo.getSplitName());
                            if (classLoader != null) {
                                return loadSplitLibrary0(classLoader, splitInfo.getSplitName(), str);
                            }
                        }
                    }
                }
            }
        }
        return false;
    }

    private static boolean loadSplitLibrary0(ClassLoader classLoader, String str, String str2) {
        try {
            Class<?> clsLoadClass = classLoader.loadClass("com.iqiyi.android.qigsaw.core.splitlib." + str + "SplitLibraryLoader");
            HiddenApiReflection.findMethod(clsLoadClass, "loadSplitLibrary", (Class<?>[]) new Class[]{String.class}).invoke(clsLoadClass.newInstance(), str2);
            return true;
        } catch (Throwable unused) {
            return false;
        }
    }
}
