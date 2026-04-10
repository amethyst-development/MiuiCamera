package Qa;

import A.M;
import androidx.collection.LruCache;
import com.xiaomi.camera.location.BaiduAddress;

/* JADX INFO: loaded from: classes5.dex */
public final class b<K, V> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final LruCache<K, a<V>> f8037a = new LruCache<>(10);

    public static final class a<V> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final BaiduAddress f8038a;
        public final long b;

        public a(BaiduAddress baiduAddress, long j10) {
            this.f8038a = baiduAddress;
            this.b = j10;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            return this.f8038a.equals(aVar.f8038a) && this.b == aVar.b;
        }

        public final int hashCode() {
            return Long.hashCode(this.b) + (this.f8038a.hashCode() * 31);
        }

        public final String toString() {
            StringBuilder sb2 = new StringBuilder("ValueWithExpiry(value=");
            sb2.append(this.f8038a);
            sb2.append(", addTime=");
            return M.e(this.b, ")", sb2);
        }
    }
}
