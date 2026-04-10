package Eh;

import A.M2;
import A3.s2;
import Bf.InterfaceC0752e;
import Bf.InterfaceC0755h;
import Bf.Z;
import L9.r;
import android.animation.ObjectAnimator;
import android.net.ConnectivityManager;
import android.net.NetworkCapabilities;
import android.net.NetworkInfo;
import android.view.View;
import android.view.animation.DecelerateInterpolator;
import com.android.camera.log.Log;
import com.faceunity.toolbox.utils.FULogger;
import com.xiaomi.camera.basic.Global;
import dg.k;
import hg.C2718b;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.Arrays;
import kotlin.jvm.internal.l;
import n9.C3012E;
import okhttp3.Response;
import rg.AbstractC3250C;
import yf.m;

/* JADX INFO: loaded from: classes6.dex */
public final class a implements Ad.e {
    public static final void b(AutoCloseable autoCloseable, Throwable th2) throws Exception {
        if (autoCloseable != null) {
            if (th2 == null) {
                autoCloseable.close();
                return;
            }
            try {
                autoCloseable.close();
            } catch (Throwable th3) {
                M2.c(th2, th3);
            }
        }
    }

    public static void c(View view) {
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(view, "alpha", Zh.h.d(view.getContext()) ? 0.6f : 0.3f, 0.0f);
        objectAnimatorOfFloat.setInterpolator(new DecelerateInterpolator(1.5f));
        objectAnimatorOfFloat.setDuration(350L);
        objectAnimatorOfFloat.start();
    }

    public static boolean d() {
        NetworkCapabilities networkCapabilities;
        ConnectivityManager connectivityManager = (ConnectivityManager) Global.getApplication().getSystemService(ConnectivityManager.class);
        if (connectivityManager == null || (networkCapabilities = connectivityManager.getNetworkCapabilities(connectivityManager.getActiveNetwork())) == null) {
            return false;
        }
        return networkCapabilities.hasCapability(12);
    }

    public static boolean e() {
        NetworkCapabilities networkCapabilities;
        ConnectivityManager connectivityManager = (ConnectivityManager) Global.getApplication().getSystemService(ConnectivityManager.class);
        return connectivityManager != null && (networkCapabilities = connectivityManager.getNetworkCapabilities(connectivityManager.getActiveNetwork())) != null && networkCapabilities.hasCapability(12) && networkCapabilities.hasTransport(1);
    }

    public static boolean f() {
        NetworkInfo activeNetworkInfo;
        ConnectivityManager connectivityManager = (ConnectivityManager) Global.getApplication().getSystemService(ConnectivityManager.class);
        return (connectivityManager == null || (activeNetworkInfo = connectivityManager.getActiveNetworkInfo()) == null || !activeNetworkInfo.isConnected()) ? false : true;
    }

    public static boolean g() {
        C3012E c3012e = C3012E.f26691a;
        return C3012E.f() && r.c();
    }

    public static final boolean h(AbstractC3250C abstractC3250C) {
        InterfaceC0755h interfaceC0755hC = abstractC3250C.D0().c();
        if (interfaceC0755hC == null || !k.b(interfaceC0755hC) || C2718b.g((InterfaceC0752e) interfaceC0755hC).equals(m.f30446g)) {
            InterfaceC0755h interfaceC0755hC2 = abstractC3250C.D0().c();
            Z z4 = interfaceC0755hC2 instanceof Z ? (Z) interfaceC0755hC2 : null;
            if (!(z4 == null ? false : h(s2.j(z4)))) {
                return false;
            }
        }
        return true;
    }

    public static void i(View view) {
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(view, "alpha", 0.0f, Zh.h.d(view.getContext()) ? 0.6f : 0.3f);
        objectAnimatorOfFloat.setInterpolator(new DecelerateInterpolator(1.5f));
        objectAnimatorOfFloat.setDuration(300L);
        objectAnimatorOfFloat.start();
    }

    public static boolean j(File file, X2.h hVar, Response response) {
        MessageDigest messageDigest;
        FileInputStream fileInputStream;
        byte[] bArr;
        l.f(file, "file");
        l.f(response, "response");
        if (file.isDirectory()) {
            return false;
        }
        P2.a aVar = hVar.f10039a.e;
        if (aVar == null) {
            return file.length() == Bg.l.h(response);
        }
        byte[] bArrDigest = null;
        try {
            messageDigest = MessageDigest.getInstance("SHA-1");
            l.c(messageDigest);
            try {
                fileInputStream = new FileInputStream(file);
                try {
                    try {
                        try {
                            bArr = new byte[4096];
                        } catch (IOException e) {
                            Log.w("Verifier", e);
                            fileInputStream.close();
                        }
                    } catch (IOException e2) {
                        Log.w("Verifier", e2);
                    }
                } catch (Throwable th2) {
                    try {
                        fileInputStream.close();
                    } catch (IOException e4) {
                        Log.w("Verifier", e4);
                    }
                    throw th2;
                }
            } catch (FileNotFoundException e7) {
                Log.w("Verifier", e7);
            }
        } catch (NoSuchAlgorithmException e10) {
            Log.w("Verifier", e10);
        }
        while (true) {
            int i10 = fileInputStream.read(bArr);
            if (i10 <= 0) {
                break;
            }
            messageDigest.update(bArr, 0, i10);
            return Arrays.equals(bArrDigest, aVar.f6498a);
        }
        bArrDigest = messageDigest.digest();
        fileInputStream.close();
        return Arrays.equals(bArrDigest, aVar.f6498a);
    }

    @Override // Ad.e
    public void a(String path) {
        l.f(path, "path");
    }

    @Override // Ad.e
    public void onError(String str) {
        FULogger.e("KIT_EditorViewModel", new ce.e(str, 1));
    }
}
