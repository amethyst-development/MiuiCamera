package Xb;

import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: renamed from: Xb.d, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes5.dex */
public final class C1114d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public volatile int f10116a;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public C1114d() {
        this(0);
    }

    public final synchronized void a(int... iArr) {
        for (int i10 : iArr) {
            this.f10116a = i10 | this.f10116a;
        }
    }

    /* JADX DEBUG: Multi-variable search result rejected for r2v5, resolved type: B */
    /* JADX WARN: Multi-variable type inference failed */
    public final String toString() {
        String binaryString = Integer.toBinaryString(this.f10116a);
        kotlin.jvm.internal.l.e(binaryString, "toBinaryString(...)");
        String string = new StringBuilder((CharSequence) binaryString).reverse().toString();
        ArrayList arrayList = new ArrayList(string.length());
        int i10 = 0;
        int i11 = 0;
        while (i10 < string.length()) {
            arrayList.add(new We.j(Integer.valueOf(i11), Character.valueOf(string.charAt(i10))));
            i10++;
            i11++;
        }
        ArrayList arrayList2 = new ArrayList();
        for (Object obj : arrayList) {
            if (((Character) ((We.j) obj).b).charValue() == '1') {
                arrayList2.add(obj);
            }
        }
        ArrayList arrayList3 = new ArrayList(Xe.m.y(arrayList2, 10));
        Iterator it = arrayList2.iterator();
        while (it.hasNext()) {
            arrayList3.add("1<<" + ((We.j) it.next()).f9910a);
        }
        return arrayList3.toString();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public C1114d(int i10) {
        this.f10116a = i10;
    }
}
