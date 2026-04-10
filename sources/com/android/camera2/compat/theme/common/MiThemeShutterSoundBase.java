package com.android.camera2.compat.theme.common;

import android.media.SoundPool;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public class MiThemeShutterSoundBase implements MiThemeShutterSoundIf {
    @Override // com.android.camera2.compat.theme.common.MiThemeShutterSoundIf
    public List<Y.b> loadAvailableSounds() {
        return Collections.emptyList();
    }

    @Override // com.android.camera2.compat.theme.common.MiThemeShutterSoundIf
    public int loadFromSomewhere(int i10, int i11, SoundPool soundPool) {
        return 0;
    }
}
