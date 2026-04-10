package a3;

import android.annotation.SuppressLint;
import android.graphics.Typeface;
import android.util.Log;
import java.io.File;
import kotlin.jvm.internal.l;

/* JADX INFO: renamed from: a3.b, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C1159b {
    @SuppressLint({"AndroidLog"})
    public static final Typeface a(String filePath) {
        l.f(filePath, "filePath");
        File file = new File(filePath);
        if (file.exists() && file.canRead()) {
            return Typeface.createFromFile(file);
        }
        Log.e("DocumentFileUtils", "font not exit: ".concat(filePath));
        return null;
    }
}
