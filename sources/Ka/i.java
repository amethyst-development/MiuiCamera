package Ka;

import com.android.camera.log.Log;
import java.io.File;
import java.io.FileFilter;
import java.text.SimpleDateFormat;
import java.util.Locale;

/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class i implements FileFilter {
    @Override // java.io.FileFilter
    public final boolean accept(File file) {
        if (file.getName().startsWith("microvideo_temp_")) {
            return true;
        }
        if (file.getName().startsWith("microvideo_MV") && file.getName().length() >= 32) {
            try {
                long jCurrentTimeMillis = System.currentTimeMillis() - new SimpleDateFormat("yyyyMMdd_HHmmss", Locale.ENGLISH).parse(file.getName().substring(17, 32)).getTime();
                Log.d("LiveShotManager", "needClearFile parse dateFormat dyt = " + jCurrentTimeMillis, new Object[0]);
                if (jCurrentTimeMillis > 7200000) {
                    return true;
                }
            } catch (Exception e) {
                Log.w("LiveShotManager", "needClearFile parse dateFormat Err", e);
            }
        }
        return false;
    }
}
