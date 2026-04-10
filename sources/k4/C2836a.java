package k4;

import com.google.android.exoplayer2.source.rtsp.SessionDescription;
import java.util.HashMap;

/* JADX INFO: renamed from: k4.a, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C2836a {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static volatile C2836a f23251f;
    public String b;
    public final C0325a d;
    public Long e;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public String f23252a = SessionDescription.SUPPORTED_SDP_VERSION;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public String f23253c = "0%";

    /* JADX INFO: renamed from: k4.a$a, reason: collision with other inner class name */
    public class C0325a extends HashMap<String, String> {
    }

    public C2836a() {
        C0325a c0325a = new C0325a(8);
        c0325a.put("/proc/pressure/memory", "");
        c0325a.put("/proc/pressure/cpu", "");
        c0325a.put("/proc/pressure/io", "");
        c0325a.put("/sys/class/thermal/thermal_message/board_sensor_temp", "");
        this.d = c0325a;
        this.e = 0L;
    }
}
