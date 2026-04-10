package m;

import android.content.Context;
import com.iqiyi.android.qigsaw.core.common.SplitConstants;
import java.io.IOException;
import java.util.concurrent.Callable;
import java.util.zip.ZipInputStream;

/* JADX INFO: renamed from: m.g, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class CallableC2935g implements Callable<q<C2932d>> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Context f23922a;
    public final /* synthetic */ String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ String f23923c;

    public CallableC2935g(Context context, String str, String str2) {
        this.f23922a = context;
        this.b = str;
        this.f23923c = str2;
    }

    /* JADX DEBUG: Return type fixed from 'java.lang.Object' to match base method */
    @Override // java.util.concurrent.Callable
    public final q<C2932d> call() throws Exception {
        String str = this.b;
        try {
            boolean zEndsWith = str.endsWith(SplitConstants.DOT_ZIP);
            Context context = this.f23922a;
            String str2 = this.f23923c;
            if (!zEndsWith) {
                return C2933e.b(context.getAssets().open(str), str2);
            }
            ZipInputStream zipInputStream = new ZipInputStream(context.getAssets().open(str));
            try {
                q<C2932d> qVarE = C2933e.e(zipInputStream, str2);
                y.g.b(zipInputStream);
                return qVarE;
            } catch (Throwable th2) {
                y.g.b(zipInputStream);
                throw th2;
            }
        } catch (IOException e) {
            return new q<>((Throwable) e);
        }
    }
}
