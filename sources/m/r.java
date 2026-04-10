package m;

import android.util.Log;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import y.C3647b;
import y.C3648c;

/* JADX INFO: loaded from: classes.dex */
public final class r implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ s f23989a;

    public r(s sVar) {
        this.f23989a = sVar;
    }

    /* JADX DEBUG: Multi-variable search result rejected for r1v0, resolved type: V */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.lang.Runnable
    public final void run() {
        if (this.f23989a.d == null) {
            return;
        }
        q<T> qVar = this.f23989a.d;
        V v2 = qVar.f23988a;
        if (v2 != 0) {
            s sVar = this.f23989a;
            synchronized (sVar) {
                Iterator it = new ArrayList(sVar.f23990a).iterator();
                while (it.hasNext()) {
                    ((n) it.next()).onResult(v2);
                }
            }
            return;
        }
        s sVar2 = this.f23989a;
        Throwable th2 = qVar.b;
        synchronized (sVar2) {
            ArrayList arrayList = new ArrayList(sVar2.b);
            if (!arrayList.isEmpty()) {
                Iterator it2 = arrayList.iterator();
                while (it2.hasNext()) {
                    ((n) it2.next()).onResult(th2);
                }
            } else {
                C3648c.f30210a.getClass();
                HashSet hashSet = C3647b.f30209a;
                if (!hashSet.contains("Lottie encountered an error but no failure listener was added:")) {
                    Log.w("LOTTIE", "Lottie encountered an error but no failure listener was added:", th2);
                    hashSet.add("Lottie encountered an error but no failure listener was added:");
                }
            }
        }
    }
}
