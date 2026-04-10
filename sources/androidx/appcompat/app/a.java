package androidx.appcompat.app;

import android.content.Context;
import androidx.profileinstaller.ProfileInstaller;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class a implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f10995a;
    public final /* synthetic */ Context b;

    public /* synthetic */ a(Context context, int i10) {
        this.f10995a = i10;
        this.b = context;
    }

    /* JADX DEBUG: Class process forced to load method for inline: androidx.appcompat.app.AppCompatDelegate.a(android.content.Context):void */
    /* JADX DEBUG: Class process forced to load method for inline: androidx.profileinstaller.ProfileInstallerInitializer.b(android.content.Context):void */
    @Override // java.lang.Runnable
    public final void run() {
        int i10 = this.f10995a;
        Context context = this.b;
        switch (i10) {
            case 0:
                AppCompatDelegate.lambda$syncRequestedAndStoredLocales$1(context);
                break;
            default:
                ProfileInstaller.writeProfile(context);
                break;
        }
    }
}
