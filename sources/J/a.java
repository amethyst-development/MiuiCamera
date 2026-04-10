package J;

import Xb.C1115e;
import android.graphics.Rect;
import android.util.Size;
import android.widget.FrameLayout;
import android.widget.ImageView;
import androidx.core.view.GravityCompat;
import com.android.camera.R;
import s0.C3290b;
import s0.C3294f;

/* JADX INFO: loaded from: classes.dex */
public final class a extends g {
    @Override // J.e
    public final FrameLayout.LayoutParams b(float f10, int i10, H.m mVar, Rect rect) {
        ImageView imageView = this.f3840a;
        Size sizeD = C1115e.d(imageView.getContext(), mVar.d);
        if (i10 == 90 || i10 == 270) {
            sizeD = new Size(sizeD.getHeight(), sizeD.getWidth());
        }
        Size size = new Size((int) (sizeD.getWidth() * f10), (int) (sizeD.getHeight() * f10));
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(size.getWidth(), size.getHeight());
        int i11 = mVar.e;
        if (i10 == 0) {
            if ((i11 & 1) != 0) {
                layoutParams.gravity = 3;
            } else if ((i11 & 4) != 0) {
                layoutParams.gravity = GravityCompat.END;
            } else if ((i11 & 32) != 0) {
                layoutParams.gravity = 1;
            }
            if ((i11 & 8) != 0) {
                layoutParams.gravity |= 80;
            } else if ((i11 & 16) != 0) {
                layoutParams.gravity |= 16;
            }
        } else if (i10 == 90) {
            if ((i11 & 1) != 0) {
                layoutParams.gravity = 48;
            } else if ((i11 & 4) != 0) {
                layoutParams.gravity = 80;
            } else if ((i11 & 32) != 0) {
                layoutParams.gravity = 16;
            }
            if ((i11 & 2) != 0) {
                layoutParams.gravity |= GravityCompat.END;
            } else if ((i11 & 16) != 0) {
                layoutParams.gravity |= 1;
            }
        } else if (i10 == 180) {
            if ((i11 & 1) != 0) {
                layoutParams.gravity = GravityCompat.END;
            } else if ((i11 & 4) != 0) {
                layoutParams.gravity = GravityCompat.START;
            } else if ((i11 & 32) != 0) {
                layoutParams.gravity = 1;
            }
            if ((i11 & 2) != 0) {
                layoutParams.gravity |= 80;
            } else if ((i11 & 16) != 0) {
                layoutParams.gravity |= 16;
            }
        } else if (i10 == 270) {
            if ((i11 & 1) != 0) {
                layoutParams.gravity = 80;
            } else if ((i11 & 4) != 0) {
                layoutParams.gravity = 48;
            } else if ((i11 & 32) != 0) {
                layoutParams.gravity = 16;
            }
            if ((i11 & 8) != 0) {
                layoutParams.gravity |= GravityCompat.END;
            } else if ((i11 & 16) != 0) {
                layoutParams.gravity |= 1;
            }
        }
        if (C3290b.U()) {
            if (layoutParams.gravity == 83) {
                layoutParams.leftMargin = imageView.getResources().getDimensionPixelSize(R.dimen.d6i);
            }
            if (C3294f.f28108n) {
                if ((i11 & 4) != 0) {
                    layoutParams.setMarginEnd(C3290b.i());
                } else if ((i11 & 8) != 0) {
                    layoutParams.bottomMargin = C3290b.i() - imageView.getResources().getDimensionPixelSize(R.dimen.d4w);
                }
            } else if ((i11 & 8) != 0) {
                layoutParams.bottomMargin = imageView.getResources().getDimensionPixelSize(R.dimen.d6h);
            } else if ((i11 & 2) != 0) {
                layoutParams.topMargin = C3290b.H();
            }
        }
        int i12 = layoutParams.gravity;
        Rect rect2 = this.b;
        rect2.setEmpty();
        if ((8388615 & i12) == 8388613) {
            rect2.left = (rect.width() - size.getWidth()) - layoutParams.leftMargin;
        } else if ((i12 & 7) == 1) {
            rect2.left = Math.round((rect.width() - size.getWidth()) / 2.0f);
        } else {
            rect2.left = layoutParams.leftMargin;
        }
        int i13 = i12 & 112;
        if (i13 == 80) {
            rect2.top = (rect.height() - size.getHeight()) - layoutParams.bottomMargin;
        } else if (i13 == 16) {
            rect2.top = Math.round((rect.height() - size.getHeight()) / 2.0f);
        } else {
            rect2.top = layoutParams.topMargin;
        }
        rect2.right = size.getWidth() + rect2.left;
        rect2.bottom = size.getHeight() + rect2.top;
        return layoutParams;
    }

    @Override // J.e
    public final int d() {
        return R.id.watermark_sample_image_f;
    }
}
