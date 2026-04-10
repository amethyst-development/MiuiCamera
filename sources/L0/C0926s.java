package L0;

import Ef.C0802e;
import android.content.Intent;
import androidx.window.embedding.EmbeddingAdapter;
import com.android.camera.log.Log;
import java.util.Set;
import java.util.function.Predicate;

/* JADX INFO: renamed from: L0.s, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C0926s implements Predicate {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f4614a;
    public final /* synthetic */ Object b;

    public /* synthetic */ C0926s(Object obj, int i10) {
        this.f4614a = i10;
        this.b = obj;
    }

    /* JADX DEBUG: Class process forced to load method for inline: androidx.window.embedding.EmbeddingAdapter.c(java.util.Set, android.content.Intent):boolean */
    @Override // java.util.function.Predicate
    public final boolean test(Object obj) {
        switch (this.f4614a) {
            case 0:
                Y y10 = (Y) obj;
                boolean z4 = y10.d().b() == ((Q0.e) ((InterfaceC0915g) this.b).t()).d.b();
                if (z4) {
                    Log.d("CameraItemManager", "delete render source:  " + y10.a(), new Object[0]);
                    y10.release();
                }
                return z4;
            case 1:
                return EmbeddingAdapter.m22translateIntentPredicates$lambda8((Set) this.b, (Intent) obj);
            case 2:
                return ((String) this.b) != null;
            case 3:
                return ((Boolean) ((Za.c) this.b).invoke(obj)).booleanValue();
            case 4:
                return ((Boolean) ((C0802e) this.b).invoke(obj)).booleanValue();
            default:
                return ((Boolean) ((Za.c) this.b).invoke(obj)).booleanValue();
        }
    }
}
