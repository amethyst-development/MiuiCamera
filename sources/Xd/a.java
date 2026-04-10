package Xd;

import A3.C0671c2;
import G1.l;
import Gd.d;
import Hg.g;
import Nd.b;
import android.text.TextUtils;
import com.faceunity.pta_server.fuPTAServer;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.locks.ReentrantLock;

/* JADX INFO: loaded from: classes6.dex */
public final class a {
    public static final a d = new a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public l f10146a;
    public final AtomicBoolean b = new AtomicBoolean(false);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final ReentrantLock f10147c = new ReentrantLock(true);

    /* JADX WARN: Removed duplicated region for block: B:17:0x0062 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0063 A[RETURN] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static String a(String str) {
        String str2;
        d dVar = d.f3091h;
        b bVar = dVar.b;
        ReentrantLock reentrantLock = dVar.e;
        reentrantLock.lock();
        try {
            if (!dVar.f3095f.get()) {
                Cc.b.b(4, "FUDataCenter", "getPtaSDKData Uninitialized");
            } else {
                if (!g.v(bVar.f5801f)) {
                    Cc.b.b(0, "FUDataCenter", "getPtaSDKData name:".concat(str));
                    str2 = (String) bVar.f5801f.get(str);
                    Cc.b.b(1, "FUDataCenter", "getPtaSDKData name:" + str + " path:" + str2);
                    if (TextUtils.isEmpty(str2)) {
                        return str2;
                    }
                    return null;
                }
                Cc.b.b(4, "FUDataCenter", "getPtaSDKData mPtaSDKPathMap isEmpty");
            }
            reentrantLock.unlock();
            str2 = null;
            if (TextUtils.isEmpty(str2)) {
            }
        } finally {
            reentrantLock.unlock();
        }
    }

    public final void b(byte[] bArr, byte[] bArr2) {
        ReentrantLock reentrantLock = this.f10147c;
        reentrantLock.lock();
        try {
            Cc.b.b(0, "PTAHelper", "init starts");
            if (!c()) {
                Cc.b.b(4, "PTAHelper", "init finishes setDataBinMark false");
                return;
            }
            if (bArr != null && bArr.length > 0 && bArr2 != null && bArr2.length != 0) {
                Cc.b.b(0, "PTAClientWrapper", "ptaAuth pta starts authentication");
                boolean authInternalCheckEx = fuPTAServer.setAuthInternalCheckEx(bArr, bArr2);
                Cc.b.b(1, "PTAClientWrapper", "ptaAuth pta finishes authentication:" + authInternalCheckEx);
                Cc.b.b(1, "PTAHelper", "init finishes ptaAuth:" + authInternalCheckEx);
                if (!authInternalCheckEx) {
                    Cc.b.b(4, "PTAHelper", "init ptaAuth fail");
                }
                this.b.set(authInternalCheckEx);
                return;
            }
            Cc.b.b(4, "PTAHelper", "init finishes authPack or encryptInfo isEmpty");
        } finally {
            reentrantLock.unlock();
        }
    }

    public final boolean c() {
        if (this.f10146a == null) {
            this.f10146a = new l(4);
        }
        String strA = a("pta_kit/pta_core.bin");
        if (TextUtils.isEmpty(strA)) {
            Cc.b.b(4, "PTAHelper", "initDataBin dateCoreBin isEmpty");
            return false;
        }
        Cc.b.b(0, "PTAHelper", "initDataBin dateCoreBin start:" + strA);
        C0671c2.B(strA);
        Cc.b.b(1, "PTAHelper", "initDataBin dateCoreBin end");
        String strA2 = a("pta_kit/pta_server_dl_lite_xiaoai.bin");
        if (TextUtils.isEmpty(strA2)) {
            Cc.b.b(4, "PTAHelper", "dateDlBin is null");
            return false;
        }
        Cc.b.b(0, "PTAHelper", "initDataBin dateDlBin start:" + strA2);
        C0671c2.B(strA2);
        Cc.b.b(1, "PTAHelper", "initDataBin dateDlBin end");
        String strA3 = a("pta_kit/pta_server_xiaoai.bin");
        if (TextUtils.isEmpty(strA3)) {
            Cc.b.b(4, "PTAHelper", "dataXiaoMiBin is null");
            return false;
        }
        Cc.b.b(0, "PTAHelper", "initDataBin dataXiaoMiBin start:" + strA3);
        C0671c2.B(strA3);
        Cc.b.b(1, "PTAHelper", "initDataBin dataXiaoMiBin end");
        return true;
    }
}
