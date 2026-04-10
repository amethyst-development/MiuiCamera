package A;

import android.content.Context;
import android.content.Intent;
import android.content.pm.ShortcutInfo;
import android.content.pm.ShortcutManager;
import android.graphics.drawable.Icon;
import com.android.camera.R;
import defpackage.C0491;
import java.util.ArrayList;
import s0.C3294f;
import s0.C3299k;
import w7.C3593b;
import w7.C3594c;

/* JADX INFO: loaded from: classes.dex */
public final class M3 {
    public static void a(Context context) {
        ShortcutManager shortcutManager = (ShortcutManager) context.getSystemService(ShortcutManager.class);
        ArrayList arrayList = new ArrayList();
        boolean z4 = C3593b.f29847h;
        C3593b c3593b = C3593b.C0436b.f29857a;
        if (c3593b.e.Z5()) {
            Intent intent = new Intent();
            intent.putExtra("android.intent.extra.CAMERA_MODE", "COSMETIC_MIRROR");
            intent.putExtra("is_shot_cut", true);
            intent.setAction("android.media.action.VOICE_COMMAND");
            intent.setFlags(32768);
            arrayList.add(new ShortcutInfo.Builder(context, "Mirror").setShortLabel(context.getResources().getString(R.string.feb)).setIcon(Icon.createWithResource(context, R.drawable.shortcat_cosmetic_mirror)).setIntent(intent).build());
        }
        if (!C3594c.d() || C3294f.s() || F3.f.T().H()) {
            Intent intent2 = new Intent();
            intent2.putExtra("android.intent.extra.CAMERA_MODE", "CAPTURE");
            intent2.putExtra("is_shot_cut", true);
            if (C3593b.G() && C3299k.b()) {
                intent2.putExtra("android.intent.extra.USE_REAR_CAMERA", true);
            } else {
                intent2.putExtra("android.intent.extra.USE_FRONT_CAMERA", true);
            }
            intent2.setAction("android.media.action.VOICE_COMMAND");
            intent2.setFlags(32768);
            arrayList.add(new ShortcutInfo.Builder(context, "CAPTURE").setShortLabel(context.getResources().getString(R.string.f7h)).setIcon(Icon.createWithResource(context, R.drawable.shortcut_capture_mode)).setIntent(intent2).build());
        }
        Intent intent3 = new Intent();
        intent3.putExtra("android.intent.extra.CAMERA_MODE", "VIDEO");
        intent3.putExtra("is_shot_cut", true);
        intent3.setAction("android.media.action.VOICE_COMMAND");
        intent3.setFlags(32768);
        arrayList.add(new ShortcutInfo.Builder(context, "VIDEO").setShortLabel(context.getResources().getString(R.string.gwc)).setIcon(Icon.createWithResource(context, R.drawable.shortcut_video_mode)).setIntent(intent3).build());
        C0491 c0491 = c3593b.e;
        if (c0491.I6() && !c0491.Z5() && !C3299k.b()) {
            Intent intent4 = new Intent();
            intent4.putExtra("android.intent.extra.CAMERA_MODE", "MANUAL");
            intent4.putExtra("is_shot_cut", true);
            intent4.setAction("android.media.action.VOICE_COMMAND");
            intent4.setFlags(32768);
            arrayList.add(new ShortcutInfo.Builder(context, "MANUAL").setShortLabel(context.getResources().getString(R.string.gkh)).setIcon(Icon.createWithResource(context, R.drawable.shortcut_professional_mode)).setIntent(intent4).build());
        }
        if (c3593b.l0() && !C3299k.b()) {
            Intent intent5 = new Intent();
            intent5.putExtra("android.intent.extra.CAMERA_MODE", "DOC");
            intent5.putExtra("is_shot_cut", true);
            intent5.setAction("android.media.action.VOICE_COMMAND");
            intent5.setFlags(32768);
            arrayList.add(new ShortcutInfo.Builder(context, "DOC").setShortLabel(context.getResources().getString(R.string.fgf)).setIcon(Icon.createWithResource(context, R.drawable.shortcut_document_mode)).setIntent(intent5).build());
        }
        shortcutManager.setDynamicShortcuts(arrayList);
    }
}
