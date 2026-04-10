package h9;

import java.net.InetAddress;
import java.net.UnknownHostException;
import java.util.concurrent.Callable;

/* JADX INFO: renamed from: h9.c, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes4.dex */
public final class CallableC2694c implements Callable<String> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ String f22389a;

    public CallableC2694c(String str) {
        this.f22389a = str;
    }

    /* JADX DEBUG: Return type fixed from 'java.lang.Object' to match base method */
    @Override // java.util.concurrent.Callable
    public final String call() throws UnknownHostException {
        for (InetAddress inetAddress : InetAddress.getAllByName(this.f22389a)) {
            if (inetAddress.getHostAddress().matches("^((0|1\\d?\\d?|2[0-4]?\\d?|25[0-5]?|[3-9]\\d?)\\.){3}(0|1\\d?\\d?|2[0-4]?\\d?|25[0-5]?|[3-9]\\d?)$")) {
                return inetAddress.getHostAddress();
            }
        }
        return null;
    }
}
