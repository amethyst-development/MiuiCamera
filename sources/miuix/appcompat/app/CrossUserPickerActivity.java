package miuix.appcompat.app;

import android.content.ContentResolver;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.Intent;
import android.os.Bundle;
import android.os.UserHandle;
import android.util.Log;
import androidx.annotation.Nullable;
import miui.securityspace.CrossUserUtils;

/* JADX INFO: loaded from: classes6.dex */
public class CrossUserPickerActivity extends AppCompatActivity {
    public volatile a e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public volatile ContentResolver f24598f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Object f24599g = new Object();

    public class a extends ContextWrapper {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public Context f24600a;
        public UserHandle b;

        @Override // android.content.ContextWrapper, android.content.Context
        public final ContentResolver getContentResolver() {
            return this.f24600a.getContentResolverForUser(this.b);
        }
    }

    public final boolean Ji() {
        return Li() != -1;
    }

    public final boolean Ki() {
        return getPackageName().equals(getCallingPackage()) || CrossUserUtils.checkUidPermission(this, getCallingPackage());
    }

    public final int Li() {
        if (getIntent() == null) {
            return -1;
        }
        int intExtra = getIntent().getIntExtra("android.intent.extra.picked_user_id", -1);
        if (Ki()) {
            return intExtra;
        }
        return -1;
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public final Context getApplicationContext() {
        if (!Ji() || !Ec.a.o()) {
            Log.d("CrossUserPickerActivity", "getApplicationContext: NormalApplication");
            return super.getApplicationContext();
        }
        if (this.e == null) {
            synchronized (this.f24599g) {
                try {
                    if (this.e == null) {
                        Context applicationContext = super.getApplicationContext();
                        UserHandle userHandle = new UserHandle(Li());
                        a aVar = new a(applicationContext);
                        aVar.f24600a = applicationContext;
                        aVar.b = userHandle;
                        this.e = aVar;
                    }
                } finally {
                }
            }
        }
        Log.d("CrossUserPickerActivity", "getApplicationContext: WrapperedApplication");
        return this.e;
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public final ContentResolver getContentResolver() {
        if (!Ji() || !Ec.a.o()) {
            Log.d("CrossUserPickerActivity", "getContentResolver: NormalContentResolver");
            return super.getContentResolver();
        }
        if (this.f24598f == null) {
            synchronized (this.f24599g) {
                try {
                    if (this.f24598f == null) {
                        this.f24598f = getContentResolverForUser(new UserHandle(Li()));
                    }
                } finally {
                }
            }
        }
        Log.d("CrossUserPickerActivity", "getContentResolver: CrossUserContentResolver");
        return this.f24598f;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // android.app.Activity, android.content.ContextWrapper, android.content.Context
    public final void startActivity(Intent intent) {
        if (Ji()) {
            intent.putExtra("android.intent.extra.picked_user_id", Li());
        }
        super.startActivity(intent);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // androidx.view.ComponentActivity, android.app.Activity
    public final void startActivityForResult(Intent intent, int i10) {
        if (Ji()) {
            intent.putExtra("android.intent.extra.picked_user_id", Li());
        }
        super.startActivityForResult(intent, i10);
    }

    @Override // android.app.Activity
    public final void startActivityFromFragment(android.app.Fragment fragment, Intent intent, int i10, Bundle bundle) {
        if (Ji()) {
            intent.putExtra("android.intent.extra.picked_user_id", Li());
        }
        super.startActivityFromFragment(fragment, intent, i10, bundle);
    }

    @Override // android.app.Activity, android.content.ContextWrapper, android.content.Context
    public final void startActivity(Intent intent, @Nullable Bundle bundle) {
        if (Ji()) {
            intent.putExtra("android.intent.extra.picked_user_id", Li());
        }
        super.startActivity(intent, bundle);
    }

    @Override // androidx.view.ComponentActivity, android.app.Activity
    public final void startActivityForResult(Intent intent, int i10, @Nullable Bundle bundle) {
        if (Ji()) {
            intent.putExtra("android.intent.extra.picked_user_id", Li());
        }
        super.startActivityForResult(intent, i10, bundle);
    }
}
