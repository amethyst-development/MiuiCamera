package com.faceunity.core.bundle;

import We.s;
import com.faceunity.core.FURenderConstants;
import com.faceunity.core.entity.FUBundleData;
import com.faceunity.core.support.FUSDKController;
import com.faceunity.toolbox.file.FUFileUtils;
import com.faceunity.toolbox.utils.FULogger;
import com.faceunity.toolbox.utils.FUVerifyUtils;
import com.xiaomi.onetrack.api.al;
import java.util.HashMap;
import kotlin.Metadata;
import kotlin.jvm.internal.l;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0015\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\t\u0018\u0000 $2\u00020\u0001:\u0001$B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0006\u001a\u00020\u00012\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u0015\u0010\r\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\r\u0010\fJ\u0015\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u000e\u001a\u00020\n¢\u0006\u0004\b\u0010\u0010\u0011J\u0015\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0010\u0010\u0012J\u0015\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0014\u001a\u00020\u0013¢\u0006\u0004\b\u0010\u0010\u0015J\u0017\u0010\u0016\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u000e\u001a\u00020\n¢\u0006\u0004\b\u0016\u0010\u0017J\u0015\u0010\u0018\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0018\u0010\u0019J\r\u0010\u001a\u001a\u00020\u000f¢\u0006\u0004\b\u001a\u0010\u0003R0\u0010\u001d\u001a\u001e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\n0\u001bj\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\n`\u001c8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010\u001eR0\u0010\u001f\u001a\u001e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u00040\u001bj\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u0004`\u001c8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001f\u0010\u001eR\u0014\u0010 \u001a\u00020\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b \u0010!R0\u0010\"\u001a\u001e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00010\u001bj\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0001`\u001c8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\"\u0010\u001eR\u0014\u0010#\u001a\u00020\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b#\u0010!¨\u0006%"}, d2 = {"Lcom/faceunity/core/bundle/FUBundleFactory;", "", "<init>", "()V", "", al.f19770I, "getBundleCreateLock", "(Ljava/lang/String;)Ljava/lang/Object;", "Lcom/faceunity/core/entity/FUBundleData;", "bundleData", "", "createItemFromPackage", "(Lcom/faceunity/core/entity/FUBundleData;)I", "loadBundleFile", "handle", "LWe/s;", "destroyBundle", "(I)V", "(Ljava/lang/String;)V", "", "handles", "([I)V", "getBundlePath", "(I)Ljava/lang/String;", "getBundleHandle", "(Ljava/lang/String;)I", "clear", "Ljava/util/HashMap;", "Lkotlin/collections/HashMap;", "mBundleItemHandleMap", "Ljava/util/HashMap;", "mBundleItemPathMap", "mBundleCacheLock", "Ljava/lang/Object;", "mBundleCreateLock", "mGetBundleLockLock", "Companion", "lib_core_release"}, k = 1, mv = {1, 4, 2})
public final class FUBundleFactory {
    public static final String TAG = "KIT_FUBundleFactory";
    private final HashMap<String, Integer> mBundleItemHandleMap = new HashMap<>();
    private final HashMap<Integer, String> mBundleItemPathMap = new HashMap<>();
    private final Object mBundleCacheLock = new Object();
    private final HashMap<String, Object> mBundleCreateLock = new HashMap<>();
    private final Object mGetBundleLockLock = new Object();

    private final int createItemFromPackage(FUBundleData bundleData) throws Throwable {
        int iCreateItemFromPackage;
        if (bundleData.getPath().length() == 0) {
            return 0;
        }
        byte[] byteArrayByPath = FUFileUtils.readByteArrayByPath(FURenderConstants.getApplication(), bundleData.getPath());
        if (byteArrayByPath == null) {
            FULogger.w(TAG, "createItemFromPackage failed   file not found path:" + bundleData.getPath());
            return 0;
        }
        if (FUVerifyUtils.isNotBlank(bundleData.getFileId())) {
            FUSDKController fUSDKController = FUSDKController.INSTANCE;
            String path = bundleData.getPath();
            String fileId = bundleData.getFileId();
            l.c(fileId);
            iCreateItemFromPackage = fUSDKController.createItemFromPackage(byteArrayByPath, path, fileId);
        } else {
            iCreateItemFromPackage = FUSDKController.INSTANCE.createItemFromPackage(byteArrayByPath, bundleData.getPath());
        }
        if (iCreateItemFromPackage <= 0) {
            FULogger.w(TAG, "createItemFromPackage failed   path:" + bundleData.getPath() + "    handle:" + iCreateItemFromPackage);
        }
        return iCreateItemFromPackage;
    }

    private final Object getBundleCreateLock(String path) {
        synchronized (this.mGetBundleLockLock) {
            Object obj = this.mBundleCreateLock.get(path);
            if (obj != null) {
                return obj;
            }
            Object obj2 = new Object();
            this.mBundleCreateLock.put(path, obj2);
            return obj2;
        }
    }

    public final void clear() {
        synchronized (this.mBundleCacheLock) {
            this.mBundleItemPathMap.clear();
            this.mBundleItemHandleMap.clear();
            s sVar = s.f9920a;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void destroyBundle(int handle) {
        synchronized (this.mBundleCacheLock) {
            String str = this.mBundleItemPathMap.get(Integer.valueOf(handle));
            if (str != null) {
                this.mBundleItemHandleMap.remove(str);
                this.mBundleItemPathMap.remove(Integer.valueOf(handle));
            }
        }
        FUSDKController.INSTANCE.destroyItem(handle);
    }

    public final int getBundleHandle(String path) {
        int iIntValue;
        l.f(path, "path");
        synchronized (this.mBundleCacheLock) {
            Integer num = this.mBundleItemHandleMap.get(path);
            iIntValue = num != null ? num.intValue() : 0;
        }
        return iIntValue;
    }

    public final String getBundlePath(int handle) {
        String str;
        synchronized (this.mBundleCacheLock) {
            str = this.mBundleItemPathMap.get(Integer.valueOf(handle));
        }
        return str;
    }

    public final int loadBundleFile(FUBundleData bundleData) {
        l.f(bundleData, "bundleData");
        String path = bundleData.getPath();
        synchronized (getBundleCreateLock(bundleData.getPath())) {
            synchronized (this.mBundleCacheLock) {
                Integer num = this.mBundleItemHandleMap.get(path);
                int iIntValue = num != null ? num.intValue() : 0;
                if (iIntValue > 0) {
                    return iIntValue;
                }
                s sVar = s.f9920a;
                int iCreateItemFromPackage = createItemFromPackage(bundleData);
                synchronized (this.mBundleCacheLock) {
                    this.mBundleItemHandleMap.put(path, Integer.valueOf(iCreateItemFromPackage));
                    this.mBundleItemPathMap.put(Integer.valueOf(iCreateItemFromPackage), path);
                }
                return iCreateItemFromPackage;
            }
        }
    }

    public final void destroyBundle(String path) {
        Integer num;
        l.f(path, "path");
        synchronized (this.mBundleCacheLock) {
            num = this.mBundleItemHandleMap.get(path);
            if (num != null) {
                int iIntValue = num.intValue();
                this.mBundleItemHandleMap.remove(path);
                this.mBundleItemPathMap.remove(Integer.valueOf(iIntValue));
            }
        }
        if (num == null || num.intValue() <= 0) {
            return;
        }
        FUSDKController.INSTANCE.destroyItem(num.intValue());
    }

    public final void destroyBundle(int[] handles) {
        l.f(handles, "handles");
        for (int i10 : handles) {
            if (i10 > 0) {
                destroyBundle(i10);
            }
        }
    }
}
