package miuix.animation.property;

import A.C0594m2;
import android.view.View;
import androidx.annotation.RequiresApi;
import miuix.animation.R;

/* JADX INFO: loaded from: classes6.dex */
public abstract class ViewProperty extends FloatProperty<View> {
    public static final ViewProperty ALPHA;
    public static final ViewProperty AUTO_ALPHA;
    public static final ViewProperty BACKGROUND;
    public static final ViewProperty BIG_VIEW_SCALE_X;
    public static final ViewProperty BIG_VIEW_SCALE_Y;
    public static final ViewProperty ELEVATION;
    public static final ViewProperty FOREGROUND;
    public static final ViewProperty HEIGHT;
    public static final ViewProperty ROTATION;
    public static final ViewProperty ROTATION_X;
    public static final ViewProperty ROTATION_Y;
    public static final ViewProperty SCALE_X;
    public static final ViewProperty SCALE_Y;
    public static final ViewProperty SCROLL_X;
    public static final ViewProperty SCROLL_Y;

    @RequiresApi(api = 29)
    public static final ViewProperty TRANSITION_ALPHA;
    public static final ViewProperty TRANSLATION_X;
    public static final ViewProperty TRANSLATION_Y;
    public static final ViewProperty TRANSLATION_Z;
    public static final ViewProperty WIDTH;

    /* JADX INFO: renamed from: X, reason: collision with root package name */
    public static final ViewProperty f24433X;

    /* JADX INFO: renamed from: Y, reason: collision with root package name */
    public static final ViewProperty f24434Y;

    /* JADX INFO: renamed from: Z, reason: collision with root package name */
    public static final ViewProperty f24435Z;

    static {
        float f10 = 1.0f;
        TRANSLATION_X = new ViewProperty("translationX", f10) { // from class: miuix.animation.property.ViewProperty.1
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
            /* JADX DEBUG: Method merged with bridge method: getValue(Ljava/lang/Object;)F */
            @Override // miuix.animation.property.FloatProperty
            public float getValue(View view) {
                return view.getTranslationX();
            }

            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
            /* JADX DEBUG: Method merged with bridge method: setValue(Ljava/lang/Object;F)V */
            @Override // miuix.animation.property.FloatProperty
            public void setValue(View view, float f11) {
                view.setTranslationX(f11);
            }
        };
        TRANSLATION_Y = new ViewProperty("translationY", f10) { // from class: miuix.animation.property.ViewProperty.2
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
            /* JADX DEBUG: Method merged with bridge method: getValue(Ljava/lang/Object;)F */
            @Override // miuix.animation.property.FloatProperty
            public float getValue(View view) {
                return view.getTranslationY();
            }

            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
            /* JADX DEBUG: Method merged with bridge method: setValue(Ljava/lang/Object;F)V */
            @Override // miuix.animation.property.FloatProperty
            public void setValue(View view, float f11) {
                view.setTranslationY(f11);
            }
        };
        TRANSLATION_Z = new ViewProperty("translationZ", f10) { // from class: miuix.animation.property.ViewProperty.3
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
            /* JADX DEBUG: Method merged with bridge method: getValue(Ljava/lang/Object;)F */
            @Override // miuix.animation.property.FloatProperty
            public float getValue(View view) {
                return view.getTranslationZ();
            }

            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
            /* JADX DEBUG: Method merged with bridge method: setValue(Ljava/lang/Object;F)V */
            @Override // miuix.animation.property.FloatProperty
            public void setValue(View view, float f11) {
                view.setTranslationZ(f11);
            }
        };
        float f11 = 0.004f;
        SCALE_X = new ViewProperty("scaleX", f11) { // from class: miuix.animation.property.ViewProperty.4
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
            /* JADX DEBUG: Method merged with bridge method: getValue(Ljava/lang/Object;)F */
            @Override // miuix.animation.property.FloatProperty
            public float getValue(View view) {
                return view.getScaleX();
            }

            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
            /* JADX DEBUG: Method merged with bridge method: setValue(Ljava/lang/Object;F)V */
            @Override // miuix.animation.property.FloatProperty
            public void setValue(View view, float f12) {
                view.setScaleX(f12);
            }
        };
        SCALE_Y = new ViewProperty("scaleY", f11) { // from class: miuix.animation.property.ViewProperty.5
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
            /* JADX DEBUG: Method merged with bridge method: getValue(Ljava/lang/Object;)F */
            @Override // miuix.animation.property.FloatProperty
            public float getValue(View view) {
                return view.getScaleY();
            }

            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
            /* JADX DEBUG: Method merged with bridge method: setValue(Ljava/lang/Object;F)V */
            @Override // miuix.animation.property.FloatProperty
            public void setValue(View view, float f12) {
                view.setScaleY(f12);
            }
        };
        float f12 = 0.1f;
        ROTATION = new ViewProperty("rotation", f12) { // from class: miuix.animation.property.ViewProperty.6
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
            /* JADX DEBUG: Method merged with bridge method: getValue(Ljava/lang/Object;)F */
            @Override // miuix.animation.property.FloatProperty
            public float getValue(View view) {
                return view.getRotation();
            }

            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
            /* JADX DEBUG: Method merged with bridge method: setValue(Ljava/lang/Object;F)V */
            @Override // miuix.animation.property.FloatProperty
            public void setValue(View view, float f13) {
                view.setRotation(f13);
            }
        };
        ROTATION_X = new ViewProperty("rotationX", f12) { // from class: miuix.animation.property.ViewProperty.7
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
            /* JADX DEBUG: Method merged with bridge method: getValue(Ljava/lang/Object;)F */
            @Override // miuix.animation.property.FloatProperty
            public float getValue(View view) {
                return view.getRotationX();
            }

            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
            /* JADX DEBUG: Method merged with bridge method: setValue(Ljava/lang/Object;F)V */
            @Override // miuix.animation.property.FloatProperty
            public void setValue(View view, float f13) {
                view.setRotationX(f13);
            }
        };
        ROTATION_Y = new ViewProperty("rotationY", f12) { // from class: miuix.animation.property.ViewProperty.8
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
            /* JADX DEBUG: Method merged with bridge method: getValue(Ljava/lang/Object;)F */
            @Override // miuix.animation.property.FloatProperty
            public float getValue(View view) {
                return view.getRotationY();
            }

            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
            /* JADX DEBUG: Method merged with bridge method: setValue(Ljava/lang/Object;F)V */
            @Override // miuix.animation.property.FloatProperty
            public void setValue(View view, float f13) {
                view.setRotationY(f13);
            }
        };
        f24433X = new ViewProperty("x", f10) { // from class: miuix.animation.property.ViewProperty.9
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
            /* JADX DEBUG: Method merged with bridge method: getValue(Ljava/lang/Object;)F */
            @Override // miuix.animation.property.FloatProperty
            public float getValue(View view) {
                return view.getX();
            }

            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
            /* JADX DEBUG: Method merged with bridge method: setValue(Ljava/lang/Object;F)V */
            @Override // miuix.animation.property.FloatProperty
            public void setValue(View view, float f13) {
                view.setX(f13);
            }
        };
        f24434Y = new ViewProperty("y", f10) { // from class: miuix.animation.property.ViewProperty.10
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
            /* JADX DEBUG: Method merged with bridge method: getValue(Ljava/lang/Object;)F */
            @Override // miuix.animation.property.FloatProperty
            public float getValue(View view) {
                return view.getY();
            }

            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
            /* JADX DEBUG: Method merged with bridge method: setValue(Ljava/lang/Object;F)V */
            @Override // miuix.animation.property.FloatProperty
            public void setValue(View view, float f13) {
                view.setY(f13);
            }
        };
        f24435Z = new ViewProperty("z", f10) { // from class: miuix.animation.property.ViewProperty.11
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
            /* JADX DEBUG: Method merged with bridge method: getValue(Ljava/lang/Object;)F */
            @Override // miuix.animation.property.FloatProperty
            public float getValue(View view) {
                return view.getZ();
            }

            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
            /* JADX DEBUG: Method merged with bridge method: setValue(Ljava/lang/Object;F)V */
            @Override // miuix.animation.property.FloatProperty
            public void setValue(View view, float f13) {
                view.setZ(f13);
            }
        };
        HEIGHT = new ViewProperty("height", f10) { // from class: miuix.animation.property.ViewProperty.12
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
            /* JADX DEBUG: Method merged with bridge method: getValue(Ljava/lang/Object;)F */
            @Override // miuix.animation.property.FloatProperty
            public float getValue(View view) {
                int height = view.getHeight();
                Float f13 = (Float) view.getTag(R.id.miuix_animation_tag_set_height);
                if (f13 != null) {
                    return f13.floatValue();
                }
                if (height == 0 && ViewProperty.isInInitLayout(view)) {
                    height = view.getMeasuredHeight();
                }
                return height;
            }

            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
            /* JADX DEBUG: Method merged with bridge method: setValue(Ljava/lang/Object;F)V */
            @Override // miuix.animation.property.FloatProperty
            public void setValue(View view, float f13) {
                view.getLayoutParams().height = (int) f13;
                view.setTag(R.id.miuix_animation_tag_set_height, Float.valueOf(f13));
                view.requestLayout();
            }
        };
        WIDTH = new ViewProperty("width", f10) { // from class: miuix.animation.property.ViewProperty.13
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
            /* JADX DEBUG: Method merged with bridge method: getValue(Ljava/lang/Object;)F */
            @Override // miuix.animation.property.FloatProperty
            public float getValue(View view) {
                int width = view.getWidth();
                Float f13 = (Float) view.getTag(R.id.miuix_animation_tag_set_width);
                if (f13 != null) {
                    return f13.floatValue();
                }
                if (width == 0 && ViewProperty.isInInitLayout(view)) {
                    width = view.getMeasuredWidth();
                }
                return width;
            }

            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
            /* JADX DEBUG: Method merged with bridge method: setValue(Ljava/lang/Object;F)V */
            @Override // miuix.animation.property.FloatProperty
            public void setValue(View view, float f13) {
                view.getLayoutParams().width = (int) f13;
                view.setTag(R.id.miuix_animation_tag_set_width, Float.valueOf(f13));
                view.requestLayout();
            }
        };
        float f13 = 0.00390625f;
        ALPHA = new ViewProperty("alpha", f13) { // from class: miuix.animation.property.ViewProperty.14
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
            /* JADX DEBUG: Method merged with bridge method: getValue(Ljava/lang/Object;)F */
            @Override // miuix.animation.property.FloatProperty
            public float getValue(View view) {
                return view.getAlpha();
            }

            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
            /* JADX DEBUG: Method merged with bridge method: setValue(Ljava/lang/Object;F)V */
            @Override // miuix.animation.property.FloatProperty
            public void setValue(View view, float f14) {
                view.setAlpha(f14);
            }
        };
        TRANSITION_ALPHA = new ViewProperty("transitionAlpha", f13) { // from class: miuix.animation.property.ViewProperty.15
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
            /* JADX DEBUG: Method merged with bridge method: getValue(Ljava/lang/Object;)F */
            @Override // miuix.animation.property.FloatProperty
            public float getValue(View view) {
                return view.getTransitionAlpha();
            }

            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
            /* JADX DEBUG: Method merged with bridge method: setValue(Ljava/lang/Object;F)V */
            @Override // miuix.animation.property.FloatProperty
            public void setValue(View view, float f14) {
                view.setTransitionAlpha(f14);
            }
        };
        AUTO_ALPHA = new ViewProperty("autoAlpha", f13) { // from class: miuix.animation.property.ViewProperty.16
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
            /* JADX DEBUG: Method merged with bridge method: getValue(Ljava/lang/Object;)F */
            @Override // miuix.animation.property.FloatProperty
            public float getValue(View view) {
                return view.getAlpha();
            }

            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
            /* JADX DEBUG: Method merged with bridge method: setValue(Ljava/lang/Object;F)V */
            @Override // miuix.animation.property.FloatProperty
            public void setValue(View view, float f14) {
                view.setAlpha(f14);
                boolean z4 = Math.abs(f14) <= 0.00390625f;
                if (view.getVisibility() != 0 && f14 > 0.0f && !z4) {
                    view.setVisibility(0);
                } else if (z4) {
                    view.setVisibility(8);
                }
            }
        };
        SCROLL_X = new ViewProperty("scrollX", f10) { // from class: miuix.animation.property.ViewProperty.17
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
            /* JADX DEBUG: Method merged with bridge method: getValue(Ljava/lang/Object;)F */
            @Override // miuix.animation.property.FloatProperty
            public float getValue(View view) {
                return view.getScrollX();
            }

            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
            /* JADX DEBUG: Method merged with bridge method: setValue(Ljava/lang/Object;F)V */
            @Override // miuix.animation.property.FloatProperty
            public void setValue(View view, float f14) {
                view.setScrollX((int) f14);
            }
        };
        SCROLL_Y = new ViewProperty("scrollY", f10) { // from class: miuix.animation.property.ViewProperty.18
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
            /* JADX DEBUG: Method merged with bridge method: getValue(Ljava/lang/Object;)F */
            @Override // miuix.animation.property.FloatProperty
            public float getValue(View view) {
                return view.getScrollY();
            }

            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
            /* JADX DEBUG: Method merged with bridge method: setValue(Ljava/lang/Object;F)V */
            @Override // miuix.animation.property.FloatProperty
            public void setValue(View view, float f14) {
                view.setScrollY((int) f14);
            }
        };
        FOREGROUND = new ViewProperty("deprecated_foreground", f13) { // from class: miuix.animation.property.ViewProperty.19
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            /* JADX DEBUG: Method merged with bridge method: getValue(Ljava/lang/Object;)F */
            @Override // miuix.animation.property.FloatProperty
            public float getValue(View view) {
                return 0.0f;
            }

            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            /* JADX DEBUG: Method merged with bridge method: setValue(Ljava/lang/Object;F)V */
            @Override // miuix.animation.property.FloatProperty
            public void setValue(View view, float f14) {
            }
        };
        BACKGROUND = new ViewProperty("deprecated_background", f13) { // from class: miuix.animation.property.ViewProperty.20
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            /* JADX DEBUG: Method merged with bridge method: getValue(Ljava/lang/Object;)F */
            @Override // miuix.animation.property.FloatProperty
            public float getValue(View view) {
                return 0.0f;
            }

            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            /* JADX DEBUG: Method merged with bridge method: setValue(Ljava/lang/Object;F)V */
            @Override // miuix.animation.property.FloatProperty
            public void setValue(View view, float f14) {
            }
        };
        ELEVATION = new ViewProperty("elevation", f12) { // from class: miuix.animation.property.ViewProperty.21
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
            /* JADX DEBUG: Method merged with bridge method: getValue(Ljava/lang/Object;)F */
            @Override // miuix.animation.property.FloatProperty
            public float getValue(View view) {
                return view.getElevation();
            }

            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
            /* JADX DEBUG: Method merged with bridge method: setValue(Ljava/lang/Object;F)V */
            @Override // miuix.animation.property.FloatProperty
            public void setValue(View view, float f14) {
                view.setElevation(f14);
            }
        };
        float f14 = 3.3333333E-4f;
        BIG_VIEW_SCALE_X = new ViewProperty("bigViewScaleX", f14) { // from class: miuix.animation.property.ViewProperty.22
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
            /* JADX DEBUG: Method merged with bridge method: getValue(Ljava/lang/Object;)F */
            @Override // miuix.animation.property.FloatProperty
            public float getValue(View view) {
                return view.getScaleX();
            }

            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
            /* JADX DEBUG: Method merged with bridge method: setValue(Ljava/lang/Object;F)V */
            @Override // miuix.animation.property.FloatProperty
            public void setValue(View view, float f15) {
                view.setScaleX(f15);
            }
        };
        BIG_VIEW_SCALE_Y = new ViewProperty("bigViewScaleY", f14) { // from class: miuix.animation.property.ViewProperty.23
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
            /* JADX DEBUG: Method merged with bridge method: getValue(Ljava/lang/Object;)F */
            @Override // miuix.animation.property.FloatProperty
            public float getValue(View view) {
                return view.getScaleY();
            }

            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
            /* JADX DEBUG: Method merged with bridge method: setValue(Ljava/lang/Object;F)V */
            @Override // miuix.animation.property.FloatProperty
            public void setValue(View view, float f15) {
                view.setScaleY(f15);
            }
        };
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public ViewProperty(String str) {
        super(str, 1.0f);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static boolean isInInitLayout(View view) {
        return view.getTag(R.id.miuix_animation_tag_init_layout) != null;
    }

    @Override // miuix.animation.property.FloatProperty
    public String toString() {
        StringBuilder sb2 = new StringBuilder("ViewProperty{name='");
        sb2.append(this.mPropertyName);
        sb2.append("',min='");
        return C0594m2.g(sb2, "'}", this.mMinVisibleChange);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public ViewProperty(String str, float f10) {
        super(str, f10);
    }
}
