package androidx.dynamicanimation.animation;

/* JADX INFO: loaded from: classes.dex */
public final class FloatValueHolder {
    private float mValue = 0.0f;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public FloatValueHolder() {
    }

    public float getValue() {
        return this.mValue;
    }

    public void setValue(float f10) {
        this.mValue = f10;
    }

    public FloatValueHolder(float f10) {
        setValue(f10);
    }
}
