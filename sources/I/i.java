package I;

import A.C0594m2;
import A.N2;
import android.text.TextUtils;
import com.android.camera.log.Log;
import com.google.android.exoplayer2.source.rtsp.SessionDescription;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.Locale;

/* JADX INFO: loaded from: classes.dex */
public final class i extends d {
    /* JADX WARN: Removed duplicated region for block: B:12:0x0046  */
    @Override // I.d
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final H.m a() {
        String string;
        Calendar calendar = Calendar.getInstance(Locale.SIMPLIFIED_CHINESE);
        long[] jArrA = F.b.a(calendar.get(1), calendar.get(2) + 1, calendar.get(5));
        long j10 = jArrA[1];
        if (j10 == 12) {
            if (((int) jArrA[2]) == ((F.b.f2520a[((int) jArrA[0]) + (-1900)] & ((long) (65536 >> ((int) j10)))) == 0 ? 29 : 30)) {
                string = "0100_c";
            } else {
                StringBuilder sb2 = new StringBuilder();
                Calendar calendar2 = Calendar.getInstance(Locale.SIMPLIFIED_CHINESE);
                long[] jArrA2 = F.b.a(calendar2.get(1), calendar2.get(2) + 1, calendar2.get(5));
                StringBuilder sb3 = new StringBuilder();
                long j11 = jArrA2[1];
                sb3.append((j11 < 10 ? SessionDescription.SUPPORTED_SDP_VERSION : "") + j11);
                long j12 = jArrA2[2];
                sb3.append((j12 < 10 ? SessionDescription.SUPPORTED_SDP_VERSION : "") + j12);
                sb2.append(sb3.toString());
                sb2.append("_c");
                string = sb2.toString();
            }
        }
        Log.d("ChinaFestivalHandler", N2.g("ChineseDate = ", string), new Object[0]);
        H.m mVarC = c(string);
        if (mVarC != null) {
            return mVarC;
        }
        H.m mVarC2 = c(new SimpleDateFormat("MMdd", Locale.ENGLISH).format(new Date()));
        if (mVarC2 != null) {
            return mVarC2;
        }
        Log.d("ChinaFestivalHandler", "Festival watermark null", new Object[0]);
        return null;
    }

    public final H.m c(String str) {
        ArrayList<H.m> arrayListA = this.b.a();
        Log.d("ChinaFestivalHandler", C0594m2.i(arrayListA, new StringBuilder("list.size() = ")), new Object[0]);
        for (H.m mVar : arrayListA) {
            if (TextUtils.equals(str, mVar.f3225a)) {
                return mVar;
            }
        }
        return null;
    }
}
