package miuix.animation;

import android.graphics.RectF;
import androidx.annotation.IntRange;
import miuix.animation.ITouchStyle;
import miuix.animation.base.AnimConfig;
import tv.danmaku.ijk.media.player.IjkMediaMeta;

/* JADX INFO: loaded from: classes6.dex */
public interface IBlinkStyle extends IStateContainer {

    public enum BlinkType {
        HIGHLIGHT,
        NORMAL
    }

    IBlinkStyle resetConfig();

    IBlinkStyle setBlinkPadding(float f10, float f11, float f12, float f13);

    IBlinkStyle setBlinkRadius(float f10);

    IBlinkStyle setBlinkRadius(float f10, float f11, float f12, float f13);

    IBlinkStyle setBlinkRect(RectF rectF, ITouchStyle.TouchRectGravity touchRectGravity);

    IBlinkStyle setInterval(long j10);

    IBlinkStyle setLimitCount(int i10);

    IBlinkStyle setTintMode(@IntRange(from = -1, to = IjkMediaMeta.AV_CH_LAYOUT_STEREO) int i10);

    IBlinkStyle setToHighlightConfig(AnimConfig animConfig);

    IBlinkStyle setToNormalConfig(AnimConfig animConfig);

    void startBlink(int i10, AnimConfig... animConfigArr);

    void startBlink(AnimConfig... animConfigArr);

    void stopBlink();
}
