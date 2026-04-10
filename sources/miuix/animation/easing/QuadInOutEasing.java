package miuix.animation.easing;

import A.C0542c0;
import miuix.animation.motion.DurationMotion;
import miuix.animation.motion.MergeMotion;
import miuix.animation.motion.Motion;
import miuix.animation.motion.UniformlyAcceleratedMotion;

/* JADX INFO: loaded from: classes6.dex */
public class QuadInOutEasing implements SimpleEasing {
    private final double duration;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public QuadInOutEasing() {
        this(1.0d);
    }

    @Override // miuix.animation.easing.SimpleEasing
    public final double duration() {
        return this.duration;
    }

    @Override // miuix.animation.FolmeEase
    public Motion newMotion() {
        MergeMotion mergeMotion = new MergeMotion(2);
        double d = this.duration;
        mergeMotion.addMotion(new DurationMotion(new UniformlyAcceleratedMotion(4.0d / (d * d)), this.duration / 2.0d, false));
        double d10 = this.duration;
        mergeMotion.addMotion(new DurationMotion(new UniformlyAcceleratedMotion((-4.0d) / (d10 * d10)), this.duration / 2.0d, true));
        return mergeMotion;
    }

    @Override // miuix.animation.easing.SimpleEasing
    public double startSpeed() {
        return 0.0d;
    }

    public String toString() {
        return C0542c0.j(new StringBuilder("QuadInOut("), this.duration, ")");
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public QuadInOutEasing(double d) {
        if (d <= 0.0d) {
            throw new IllegalArgumentException("duration must be positive");
        }
        this.duration = d;
    }
}
