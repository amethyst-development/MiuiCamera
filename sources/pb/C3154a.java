package pb;

import A.Q;
import android.os.SystemClock;
import android.util.Log;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.util.Objects;
import org.json.JSONObject;
import tb.C3377a;
import tv.danmaku.ijk.media.player.IjkMediaPlayer;

/* JADX INFO: renamed from: pb.a, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes4.dex */
public final class C3154a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f27475a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f27476c;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public C3154a(String str, @NonNull String str2, @NonNull String str3) {
        this.b = str;
        this.f27476c = str3;
        this.f27475a = str2;
        SystemClock.elapsedRealtime();
    }

    @Nullable
    public static String a(@NonNull String str) {
        try {
            Objects.requireNonNull(str);
            return new JSONObject(str).getString("idhash");
        } catch (Exception unused) {
            String strE = Q.e("Failed to extract 'idhash' form '", str, "'");
            boolean z4 = C3377a.f28533a;
            Log.println(3, "Endpoint", strE);
            return null;
        }
    }

    @Nullable
    public static String b(@NonNull String str) {
        try {
            Objects.requireNonNull(str);
            return new JSONObject(str).getString(IjkMediaPlayer.OnNativeInvokeListener.ARG_IP);
        } catch (Exception unused) {
            String strE = Q.e("Failed to extract 'ip' form '", str, "'");
            boolean z4 = C3377a.f28533a;
            Log.println(3, "Endpoint", strE);
            return null;
        }
    }

    public static String c(@NonNull String str) {
        try {
            Objects.requireNonNull(str);
            return new JSONObject(str).getString("name");
        } catch (Exception unused) {
            String strE = Q.e("Failed to extract 'name' form '", str, "'");
            boolean z4 = C3377a.f28533a;
            Log.println(3, "Endpoint", strE);
            return "unknown";
        }
    }

    public C3154a(String str, @NonNull String str2, @NonNull String str3, int i10) {
        this.b = str;
        this.f27476c = str3;
        this.f27475a = str2;
        SystemClock.elapsedRealtime();
    }
}
