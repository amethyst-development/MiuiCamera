package com.android.camera.data.observeable;

import androidx.annotation.IntRange;
import androidx.annotation.Keep;
import androidx.annotation.MainThread;
import androidx.view.LifecycleOwner;
import com.android.camera.data.observeable.RxData;
import com.android.camera.jacoco.JacocoForceIgnore;
import com.android.camera.module.AmbilightModule;
import h0.AbstractC2668c;
import io.reactivex.functions.Consumer;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import w7.C3593b;

/* JADX INFO: loaded from: classes.dex */
@Keep
public class VMFeature extends AbstractC2668c {
    public static final int ERROR_CODE_INSTALL = 258;
    public static final int ERROR_CODE_NETWORK = 257;
    public static final int SCOPE_DOWNLOADING_PROGRESS = 4096;
    public static final int SCOPE_ERROR = 256;
    public static final int SCOPE_NORMAL_STATE = 16;
    public static final int STATE_CANCELLED = 19;
    public static final int STATE_INSTALL_ALL_READY = 23;
    public static final int STATE_INSTALL_OK = 22;
    public static final int STATE_PENDING_DOWNLOAD = 17;
    public static final int STATE_PENDING_INSTALL = 20;
    public static final int STATE_START_INSTALL = 21;
    public static final int STATE_WAITING_LIST = 18;
    public RxData<HashMap<String, Integer>> mRxLoadingState = new RxData<>(new LinkedHashMap());

    @IntRange(from = 1, to = 100)
    public static final int getDownloadingProgress(int i10) {
        return i10 - 4096;
    }

    public static final String getFeatureNameByLocalMode(int i10) {
        if (i10 == 166 || i10 == 176) {
            return "panorama";
        }
        if (i10 != 179) {
            if (i10 == 187) {
                return AmbilightModule.ALGO_XML_FOLDER_NAME;
            }
            if (i10 == 203) {
                return "mimojifu2";
            }
            if (i10 != 219 && i10 != 220) {
                switch (i10) {
                    case 183:
                        boolean z4 = C3593b.f29847h;
                        C3593b c3593b = C3593b.C0436b.f29857a;
                        if (c3593b.e.Q3() || c3593b.D0() || c3593b.B0()) {
                            return null;
                        }
                        return "milive";
                    case 184:
                        return "mimojifu2";
                    case 185:
                        return "clone";
                    default:
                        switch (i10) {
                            case 209:
                                break;
                            case 210:
                                return "clone";
                            case 211:
                                return "movielens";
                            default:
                                return null;
                        }
                        break;
                }
            } else {
                boolean z7 = C3593b.f29847h;
                if (C3593b.C0436b.f29857a.e.Q3()) {
                    return null;
                }
                return "vlogpro";
            }
        }
        boolean z10 = C3593b.f29847h;
        if (C3593b.C0436b.f29857a.e.Q3()) {
            return null;
        }
        return "vlog2";
    }

    public static final int getLocalModeByFeatureName(String str) {
        str.getClass();
        switch (str) {
            case "milive":
                return 183;
            case "clone":
                return 210;
            case "mimojifu2":
                return 184;
            case "vlog2":
                return 209;
            case "vlogpro":
                return 220;
            case "panorama":
                return 166;
            case "movielens":
                return 211;
            case "ambilight":
                return 187;
            default:
                return -1;
        }
    }

    public static final int getScope(int i10) {
        if ((i10 & 4096) != 0) {
            return 4096;
        }
        return (i10 & 256) != 0 ? 256 : 16;
    }

    public static final int wrapDownloadingProgress(@IntRange(from = 1, to = 100) int i10) {
        return i10 + 4096;
    }

    @Override // h0.AbstractC2668c
    public boolean achieveEndOfCycle() {
        return false;
    }

    public HashMap<String, Integer> getState() {
        return (HashMap) this.mRxLoadingState.b;
    }

    public String getWaitingFeature() {
        for (Map.Entry entry : ((HashMap) this.mRxLoadingState.b).entrySet()) {
            if (((Integer) entry.getValue()).intValue() == 18) {
                return (String) entry.getKey();
            }
        }
        return null;
    }

    public boolean inDownloadingOrWaiting() {
        return ((HashMap) this.mRxLoadingState.b).size() > 0;
    }

    public void removeFeature(String str) {
        ((HashMap) this.mRxLoadingState.b).remove(str);
    }

    @Override // h0.AbstractC2668c
    @JacocoForceIgnore
    public void rollbackData() {
    }

    public void startObservable(LifecycleOwner lifecycleOwner, Consumer<RxData.c<HashMap<String, Integer>>> consumer) {
        this.mRxLoadingState.a(lifecycleOwner).subscribe(consumer);
    }

    @MainThread
    public void updateState(String str, Integer num) {
        ((HashMap) this.mRxLoadingState.b).put(str, num);
        RxData<HashMap<String, Integer>> rxData = this.mRxLoadingState;
        synchronized (rxData.f12829c) {
            rxData.f12828a.onNext(new RxData.c(rxData.b));
        }
        judge();
    }
}
