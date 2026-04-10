package H8;

import android.util.LruCache;
import androidx.annotation.RestrictTo;
import java.nio.charset.StandardCharsets;

/* JADX INFO: loaded from: classes4.dex */
@RestrictTo({RestrictTo.Scope.LIBRARY})
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final a f3324a = new a(1048576);

    public class a extends LruCache<String, String> {
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [boolean, java.lang.Object, java.lang.Object, java.lang.Object] */
        @Override // android.util.LruCache
        public final void entryRemoved(boolean z4, String str, String str2, String str3) {
            super.entryRemoved(z4, str, str2, str3);
        }

        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, java.lang.Object] */
        @Override // android.util.LruCache
        public final int sizeOf(String str, String str2) {
            return str2.getBytes(StandardCharsets.UTF_8).length;
        }
    }
}
