package lh;

import miuix.androidbasewidget.widget.SeekBar;
import miuix.animation.property.FloatProperty;

/* JADX INFO: loaded from: classes6.dex */
public final class c extends FloatProperty<SeekBar> {
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // miuix.animation.property.FloatProperty
    public final float getValue(SeekBar seekBar) {
        return seekBar.getThumbScale();
    }

    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, float] */
    @Override // miuix.animation.property.FloatProperty
    public final void setValue(SeekBar seekBar, float f10) {
        seekBar.setThumbScale(f10);
    }
}
