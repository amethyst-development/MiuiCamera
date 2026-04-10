package ga;

import android.content.ContentProvider;
import android.content.Context;
import android.os.Bundle;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public interface c {
    Bundle call(String str, String str2, Bundle bundle);

    void create(Context context, ContentProvider contentProvider);

    List<String> methods();
}
