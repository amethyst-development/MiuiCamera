package com.xiaomi.camera.core;

import P0.c;
import androidx.annotation.Keep;

/* JADX INFO: loaded from: classes4.dex */
@Keep
public class EffectData {
    private c effectRectAttribute;
    private boolean hasEffect;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public EffectData() {
        this.hasEffect = false;
        this.effectRectAttribute = null;
    }

    public c getEffectRectAttribute() {
        return this.effectRectAttribute;
    }

    public boolean isHasEffect() {
        return this.hasEffect;
    }

    public void setEffectRectAttribute(c cVar) {
        this.effectRectAttribute = cVar;
    }

    public void setHasEffect(boolean z4) {
        this.hasEffect = z4;
    }

    public EffectData(boolean z4, c cVar) {
        this.hasEffect = z4;
        this.effectRectAttribute = cVar;
    }
}
