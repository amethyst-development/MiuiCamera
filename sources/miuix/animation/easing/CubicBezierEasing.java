package miuix.animation.easing;

import miuix.animation.motion.CubicBezierMotion;
import miuix.animation.motion.Motion;
import miuix.animation.motion.ScaleMotion;

/* JADX INFO: loaded from: classes6.dex */
public class CubicBezierEasing implements SimpleEasing {
    private final double duration;

    /* JADX INFO: renamed from: x1, reason: collision with root package name */
    private final double f24375x1;
    private final double x2;

    /* JADX INFO: renamed from: y1, reason: collision with root package name */
    private final double f24376y1;

    /* JADX INFO: renamed from: y2, reason: collision with root package name */
    private final double f24377y2;

    public CubicBezierEasing(double d, double d10, double d11, double d12, double d13) {
        if (d10 < 0.0d || d10 > 1.0d) {
            throw new IllegalArgumentException("x1 must be between [0, 1]");
        }
        if (d12 < 0.0d || d12 > 1.0d) {
            throw new IllegalArgumentException("x2 must be between [0, 1]");
        }
        this.duration = d;
        this.f24375x1 = d10;
        this.f24376y1 = d11;
        this.x2 = d12;
        this.f24377y2 = d13;
    }

    @Override // miuix.animation.easing.SimpleEasing
    public double duration() {
        return this.duration;
    }

    @Override // miuix.animation.FolmeEase
    public Motion newMotion() {
        return new ScaleMotion(new CubicBezierMotion(this.f24375x1, this.f24376y1, this.x2, this.f24377y2), 1.0d, this.duration);
    }

    @Override // miuix.animation.easing.SimpleEasing
    public double startSpeed() {
        return 0.0d;
    }
}
