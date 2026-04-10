package J6;

import A.N;
import java.io.Closeable;
import java.io.IOException;
import java.io.Serializable;
import java.util.Iterator;
import java.util.LinkedList;
import okhttp3.HttpUrl;
import y6.InterfaceC3691o;
import z6.AbstractC3742c;
import z6.AbstractC3748i;
import z6.C3746g;

/* JADX INFO: loaded from: classes2.dex */
public class k extends e {
    public static final /* synthetic */ int d = 0;
    public LinkedList<a> b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final transient Closeable f3985c;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public k(Closeable closeable, String str) {
        super(str);
        this.f3985c = closeable;
        if (closeable instanceof AbstractC3748i) {
            this.f30616a = ((AbstractC3748i) closeable).G();
        }
    }

    public static k g(IOException iOException) {
        return new k(null, N.g("Unexpected IOException (of type ", iOException.getClass().getName(), "): ", b7.i.i(iOException)));
    }

    public static k h(int i10, Object obj, Throwable th2) {
        a aVar = new a();
        aVar.f3986a = obj;
        aVar.f3987c = i10;
        return i(th2, aVar);
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0040  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static k i(Throwable th2, a aVar) {
        k kVar;
        if (th2 instanceof k) {
            kVar = (k) th2;
        } else {
            String strI = b7.i.i(th2);
            if (strI == null || strI.isEmpty()) {
                strI = "(was " + th2.getClass().getName() + ")";
            }
            if (th2 instanceof AbstractC3742c) {
                Object objC = ((AbstractC3742c) th2).c();
                Closeable closeable = objC instanceof Closeable ? (Closeable) objC : null;
                kVar = new k(closeable, strI, th2);
            }
        }
        if (kVar.b == null) {
            kVar.b = new LinkedList<>();
        }
        if (kVar.b.size() < 1000) {
            kVar.b.addFirst(aVar);
        }
        return kVar;
    }

    @Override // z6.AbstractC3742c
    @InterfaceC3691o
    public final Object c() {
        return this.f3985c;
    }

    @Override // J6.e
    public final void e(Object obj, String str) {
        a aVar = new a(obj, str);
        if (this.b == null) {
            this.b = new LinkedList<>();
        }
        if (this.b.size() < 1000) {
            this.b.addFirst(aVar);
        }
    }

    public final String f() {
        String message = super.getMessage();
        if (this.b == null) {
            return message;
        }
        StringBuilder sb2 = message == null ? new StringBuilder() : new StringBuilder(message);
        sb2.append(" (through reference chain: ");
        LinkedList<a> linkedList = this.b;
        if (linkedList != null) {
            Iterator<a> it = linkedList.iterator();
            while (it.hasNext()) {
                sb2.append(it.next().toString());
                if (it.hasNext()) {
                    sb2.append("->");
                }
            }
        }
        sb2.append(')');
        return sb2.toString();
    }

    @Override // java.lang.Throwable
    public final String getLocalizedMessage() {
        return f();
    }

    @Override // z6.C3749j, java.lang.Throwable
    public String getMessage() {
        return f();
    }

    @Override // z6.C3749j, java.lang.Throwable
    public final String toString() {
        return getClass().getName() + ": " + getMessage();
    }

    public static class a implements Serializable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public transient Object f3986a;
        public final String b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f3987c = -1;
        public String d;

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        public a() {
        }

        public final String toString() {
            if (this.d == null) {
                StringBuilder sb2 = new StringBuilder();
                Object obj = this.f3986a;
                if (obj != null) {
                    Class<?> componentType = obj instanceof Class ? (Class) obj : obj.getClass();
                    int i10 = 0;
                    while (componentType.isArray()) {
                        componentType = componentType.getComponentType();
                        i10++;
                    }
                    sb2.append(componentType.getName());
                    while (true) {
                        i10--;
                        if (i10 < 0) {
                            break;
                        }
                        sb2.append(HttpUrl.PATH_SEGMENT_ENCODE_SET_URI);
                    }
                } else {
                    sb2.append("UNKNOWN");
                }
                sb2.append('[');
                String str = this.b;
                if (str != null) {
                    sb2.append('\"');
                    sb2.append(str);
                    sb2.append('\"');
                } else {
                    int i11 = this.f3987c;
                    if (i11 >= 0) {
                        sb2.append(i11);
                    } else {
                        sb2.append('?');
                    }
                }
                sb2.append(']');
                this.d = sb2.toString();
            }
            return this.d;
        }

        public a(Object obj, String str) {
            this.f3986a = obj;
            if (str != null) {
                this.b = str;
                return;
            }
            throw new NullPointerException("Cannot pass null fieldName");
        }
    }

    public k(Closeable closeable, String str, Throwable th2) {
        super(str, null, th2);
        this.f3985c = closeable;
        if (th2 instanceof AbstractC3742c) {
            this.f30616a = ((AbstractC3742c) th2).a();
        } else if (closeable instanceof AbstractC3748i) {
            this.f30616a = ((AbstractC3748i) closeable).G();
        }
    }

    public k(AbstractC3748i abstractC3748i, String str, C3746g c3746g) {
        super(str, c3746g, null);
        this.f3985c = abstractC3748i;
    }
}
