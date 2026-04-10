package miuix.animation.motion;

import A.M;
import java.util.Random;
import miuix.animation.function.Differentiable;
import miuix.animation.function.Function;
import miuix.animation.function.Polynomial;

/* JADX INFO: loaded from: classes6.dex */
public class PerlinMotion extends BaseMotion {
    public static final Differentiable INTERPOLATOR = new Polynomial(3, -2.0d, 3.0d, 0.0d, 0.0d);
    public static final Differentiable INTERPOLATOR2 = new Polynomial(5, 6.0d, -15.0d, 10.0d, 0.0d, 0.0d, 0.0d);
    private final double duration;
    private Differentiable function;
    private final Differentiable interpolator;
    private final double range;

    public class PerlinFunction implements Differentiable {
        private int currentStep;
        private Function derivative;
        private double nextFrame;
        private double prevFrame;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        private final Random f24421r;
        private final long seed;

        public PerlinFunction() {
            Random random = new Random();
            this.f24421r = random;
            this.seed = random.nextLong();
            this.nextFrame = getFrame(1);
        }

        private double getFrame(int i10) {
            if (i10 == 0) {
                return 0.0d;
            }
            this.f24421r.setSeed(this.seed + ((long) i10));
            this.f24421r.nextInt();
            return PerlinMotion.this.getInitialX() + (((PerlinMotion.this.range * this.f24421r.nextDouble()) * 2.0d) - PerlinMotion.this.range);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ double lambda$derivative$0(double d) {
            double d10 = d / PerlinMotion.this.duration;
            int iFloor = (int) Math.floor(d10);
            walk(iFloor);
            return (this.nextFrame - this.prevFrame) * PerlinMotion.this.interpolator.derivative().apply(d10 - ((double) iFloor));
        }

        private void walk(int i10) {
            while (true) {
                int i11 = this.currentStep;
                if (i11 <= i10) {
                    break;
                }
                int i12 = i11 - 1;
                this.currentStep = i12;
                this.nextFrame = this.prevFrame;
                this.prevFrame = getFrame(i12);
            }
            while (true) {
                int i13 = this.currentStep;
                if (i13 >= i10) {
                    return;
                }
                this.currentStep = i13 + 1;
                this.prevFrame = this.nextFrame;
                this.nextFrame = getFrame(i13 + 2);
            }
        }

        @Override // miuix.animation.function.Differentiable, miuix.animation.function.Function
        public double apply(double d) {
            double d10 = d / PerlinMotion.this.duration;
            int iFloor = (int) Math.floor(d10);
            walk(iFloor);
            double dApply = PerlinMotion.this.interpolator.apply(d10 - ((double) iFloor));
            double d11 = this.nextFrame;
            double d12 = this.prevFrame;
            return M.b(d11, d12, dApply, d12);
        }

        @Override // miuix.animation.function.Differentiable
        public Function derivative() {
            if (this.derivative == null) {
                this.derivative = new Function() { // from class: miuix.animation.motion.b
                    @Override // miuix.animation.function.Function
                    public final double apply(double d) {
                        return this.f24426a.lambda$derivative$0(d);
                    }
                };
            }
            return this.derivative;
        }
    }

    public PerlinMotion(double d, double d10, Differentiable differentiable) {
        this.duration = d;
        this.range = d10;
        this.interpolator = differentiable;
    }

    private Differentiable solveInternal() {
        return new PerlinFunction();
    }

    @Override // miuix.animation.motion.BaseMotion
    public void onInitialXChanged() {
        super.onInitialXChanged();
        this.function = null;
    }

    @Override // miuix.animation.motion.Motion
    public Differentiable solve() {
        if (this.function == null) {
            this.function = solveInternal();
        }
        return this.function;
    }
}
