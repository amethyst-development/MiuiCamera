package micamx.compat.ui.widget.bar;

import Cg.p;
import We.j;
import Xe.G;
import Xe.m;
import Zg.d;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.util.ArrayList;
import java.util.NoSuchElementException;
import java.util.TreeMap;
import kotlin.jvm.internal.l;
import micamx.compat.ui.widget.bar.MixBar;

/* JADX INFO: loaded from: classes6.dex */
public final class c extends MixBar.a {
    public final Context b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final ArrayList f24209c;

    public c(Context context, ArrayList arrayList) {
        this.b = context;
        this.f24209c = arrayList;
    }

    @Override // micamx.compat.ui.widget.bar.MixBar.a
    public final TreeMap a(int i10) {
        MixBar.b bVar;
        Yg.a imageViewAttributes;
        int i11;
        Yg.c textViewAttributes;
        TreeMap treeMap = new TreeMap();
        G.O(treeMap, new j[0]);
        ArrayList arrayList = new ArrayList();
        ArrayList<d> arrayList2 = this.f24209c;
        for (Object obj : arrayList2) {
            if (((d) obj).f10623g == i10) {
                arrayList.add(obj);
            }
        }
        int i12 = 0;
        for (Object obj2 : arrayList) {
            int i13 = i12 + 1;
            if (i12 < 0) {
                m.E();
                throw null;
            }
            d dVar = (d) obj2;
            l.c(this.f24205a);
            String position = dVar.f10629m;
            l.f(position, "position");
            for (d dVar2 : arrayList2) {
                if (l.a(dVar2.f10629m, position)) {
                    boolean z4 = (dVar2.f10620a == null && dVar2.f10621c == 0) ? false : true;
                    MixBar mixBar = this.f24205a;
                    int itemHeight = mixBar != null ? mixBar.getItemHeight() : 0;
                    MixBar mixBar2 = this.f24205a;
                    int itemWidth = mixBar2 != null ? mixBar2.getItemWidth() : 0;
                    Context context = this.b;
                    if (z4) {
                        ImageView imageView = new ImageView(context);
                        MixBar mixBar3 = this.f24205a;
                        if (mixBar3 != null && (imageViewAttributes = mixBar3.getImageViewAttributes()) != null) {
                            imageView.setImageDrawable(imageViewAttributes.f10387a);
                            imageView.setScaleType(imageViewAttributes.b);
                            imageView.setBackgroundColor(0);
                        }
                        imageView.setId(View.generateViewId());
                        if (itemWidth == 0) {
                            itemWidth = -2;
                        }
                        if (itemHeight == 0) {
                            itemHeight = -2;
                        }
                        imageView.setLayoutParams(new ViewGroup.LayoutParams(itemWidth, itemHeight));
                        bVar = new MixBar.b();
                        bVar.f24206a = imageView;
                    } else {
                        TextView textView = new TextView(context);
                        MixBar mixBar4 = this.f24205a;
                        if (mixBar4 != null && (textViewAttributes = mixBar4.getTextViewAttributes()) != null) {
                            textView.setText(textViewAttributes.f10390a);
                            ColorStateList colorStateList = textViewAttributes.f10391c;
                            if (colorStateList != null) {
                                textView.setTextColor(colorStateList);
                            } else {
                                textView.setTextColor(textViewAttributes.b);
                            }
                            textView.setTextSize(0, textViewAttributes.d);
                            String str = textViewAttributes.e;
                            if (str != null) {
                                if (str.length() <= 0) {
                                    str = null;
                                }
                                if (str != null) {
                                    textView.setTypeface(Typeface.create(str, 0));
                                }
                            }
                            int i14 = textViewAttributes.f10392f;
                            Integer numValueOf = Integer.valueOf(i14);
                            if (i14 == -1) {
                                numValueOf = null;
                            }
                            if (numValueOf != null) {
                                textView.setTypeface(Typeface.create(textView.getTypeface(), numValueOf.intValue(), false));
                            }
                            textView.setEllipsize(textViewAttributes.f10397k);
                            textView.setBackgroundColor(0);
                            textView.setSingleLine(true);
                            textView.setGravity(17);
                        }
                        textView.setId(View.generateViewId());
                        if (itemHeight == 0) {
                            itemHeight = -2;
                        }
                        ViewGroup.LayoutParams layoutParams = new ViewGroup.LayoutParams(-2, itemHeight);
                        textView.setGravity(17);
                        textView.setLayoutParams(layoutParams);
                        bVar = new MixBar.b();
                        bVar.f24206a = textView;
                    }
                    String position2 = dVar.f10629m;
                    l.f(position2, "position");
                    for (final d dVar3 : arrayList2) {
                        if (l.a(dVar3.f10629m, position2)) {
                            View view = bVar.f24206a;
                            boolean z7 = view instanceof TextView;
                            boolean z10 = dVar3.f10628l;
                            int i15 = dVar3.e;
                            if (z7) {
                                TextView textView2 = (TextView) view;
                                String string = dVar3.b;
                                if (string.length() <= 0) {
                                    string = null;
                                }
                                if (string == null) {
                                    int i16 = dVar3.d;
                                    Integer numValueOf2 = Integer.valueOf(i16);
                                    if (i16 <= 0) {
                                        numValueOf2 = null;
                                    }
                                    string = numValueOf2 != null ? textView2.getContext().getString(numValueOf2.intValue()) : null;
                                }
                                textView2.setText(string);
                                String string2 = dVar3.f10622f;
                                if (string2.length() <= 0) {
                                    string2 = null;
                                }
                                if (string2 == null) {
                                    Integer numValueOf3 = Integer.valueOf(i15);
                                    if (i15 <= 0) {
                                        numValueOf3 = null;
                                    }
                                    string2 = numValueOf3 != null ? textView2.getContext().getString(numValueOf3.intValue()) : null;
                                }
                                textView2.setContentDescription(string2);
                                MixBar mixBar5 = this.f24205a;
                                if (mixBar5 != null) {
                                    if (mixBar5.getTextSize() != 0.0f) {
                                        textView2.setTextSize(0, mixBar5.getTextSize());
                                    }
                                    TextUtils.TruncateAt textEllipsize = mixBar5.getTextEllipsize();
                                    if (textEllipsize == null) {
                                        textEllipsize = textView2.getEllipsize();
                                    }
                                    textView2.setEllipsize(textEllipsize);
                                    int textMaxWidth = mixBar5.getTextMaxWidth();
                                    Integer numValueOf4 = Integer.valueOf(textMaxWidth);
                                    if (textMaxWidth <= 0) {
                                        numValueOf4 = null;
                                    }
                                    if (numValueOf4 != null) {
                                        textView2.setMaxWidth(numValueOf4.intValue());
                                    }
                                    textView2.setPadding(mixBar5.getTextPadding(), 0, mixBar5.getTextPadding(), 0);
                                    if (mixBar5.getTextTypeface() != null) {
                                        textView2.setTypeface(mixBar5.getTextTypeface());
                                    } else {
                                        String textFontFamily = mixBar5.getTextFontFamily();
                                        if (textFontFamily != null) {
                                            if (textFontFamily.length() <= 0) {
                                                textFontFamily = null;
                                            }
                                            if (textFontFamily != null) {
                                                Typeface typeface = textView2.getTypeface();
                                                textView2.setTypeface(Typeface.create(textFontFamily, typeface != null ? typeface.getStyle() : 0));
                                            }
                                        }
                                        int textFontWeight = mixBar5.getTextFontWeight();
                                        Integer numValueOf5 = Integer.valueOf(textFontWeight);
                                        if (100 > textFontWeight || textFontWeight >= 901) {
                                            numValueOf5 = null;
                                        }
                                        if (numValueOf5 != null) {
                                            textView2.setTypeface(Typeface.create(textView2.getTypeface(), numValueOf5.intValue(), false));
                                        }
                                    }
                                }
                                textView2.setOnClickListener(new View.OnClickListener() { // from class: Zg.a
                                    @Override // android.view.View.OnClickListener
                                    public final void onClick(View view2) {
                                        d item = dVar3;
                                        l.f(item, "$item");
                                        micamx.compat.ui.widget.bar.c this$0 = this;
                                        l.f(this$0, "this$0");
                                        if (item.f10625i) {
                                            item.f10627k.invoke();
                                        }
                                    }
                                });
                                textView2.setOnTouchListener(new b(this, textView2, dVar3));
                                textView2.setEnabled(dVar3.f10625i);
                                textView2.setClickable(dVar3.f10625i);
                                textView2.setSelected(z10);
                                textView2.setMaxLines(1);
                            } else if (view instanceof ImageView) {
                                ImageView imageView2 = (ImageView) view;
                                Drawable drawable = dVar3.f10620a;
                                if (drawable == null) {
                                    int i17 = dVar3.f10621c;
                                    Integer numValueOf6 = Integer.valueOf(i17);
                                    if (i17 <= 0) {
                                        numValueOf6 = null;
                                    }
                                    drawable = numValueOf6 != null ? imageView2.getContext().getDrawable(numValueOf6.intValue()) : null;
                                }
                                imageView2.setImageDrawable(drawable);
                                String string3 = dVar3.f10622f;
                                if (string3.length() <= 0) {
                                    string3 = null;
                                }
                                if (string3 == null) {
                                    Integer numValueOf7 = Integer.valueOf(i15);
                                    if (i15 <= 0) {
                                        numValueOf7 = null;
                                    }
                                    string3 = numValueOf7 != null ? imageView2.getContext().getString(numValueOf7.intValue()) : null;
                                }
                                imageView2.setContentDescription(string3);
                                imageView2.setOnClickListener(new View.OnClickListener() { // from class: Zg.b
                                    @Override // android.view.View.OnClickListener
                                    public final void onClick(View view2) {
                                        d item = dVar3;
                                        l.f(item, "$item");
                                        micamx.compat.ui.widget.bar.c this$0 = this;
                                        l.f(this$0, "this$0");
                                        item.f10627k.invoke();
                                    }
                                });
                                imageView2.setOnTouchListener(new a(this, imageView2, dVar3));
                                imageView2.setEnabled(dVar3.f10625i);
                                imageView2.setClickable(dVar3.f10625i);
                                imageView2.setSelected(z10);
                                MixBar mixBar6 = this.f24205a;
                                if (mixBar6 != null) {
                                    ImageView.ScaleType scaleType = mixBar6.getScaleType();
                                    if (scaleType == null) {
                                        scaleType = imageView2.getScaleType();
                                    }
                                    imageView2.setScaleType(scaleType);
                                }
                            }
                            if (dVar.f10626j) {
                                ImageView imageView3 = new ImageView(context);
                                imageView3.setId(View.generateViewId());
                                imageView3.setImageDrawable(imageView3.getContext().getDrawable(Xg.c.ic_vector_line));
                                LinearLayout linearLayout = new LinearLayout(context);
                                linearLayout.setId(View.generateViewId());
                                linearLayout.setOrientation(0);
                                LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(-2, -1);
                                if (p.Q(position2, "8388611", false)) {
                                    MixBar mixBar7 = this.f24205a;
                                    layoutParams2.setMarginStart(mixBar7 != null ? mixBar7.getMarginStart() : 0);
                                    i11 = 8388629;
                                } else {
                                    MixBar mixBar8 = this.f24205a;
                                    layoutParams2.setMarginEnd(mixBar8 != null ? mixBar8.getMarginEnd() : 0);
                                    i11 = 8388627;
                                }
                                layoutParams2.gravity = i11;
                                if (p.Q(position2, "8388611", false)) {
                                    linearLayout.addView(bVar.f24206a);
                                    linearLayout.addView(imageView3, layoutParams2);
                                } else {
                                    linearLayout.addView(imageView3, layoutParams2);
                                    linearLayout.addView(bVar.f24206a);
                                }
                                bVar.f24206a = linearLayout;
                            }
                            treeMap.put(position2, bVar.f24206a);
                            i12 = i13;
                        }
                    }
                    throw new NoSuchElementException("Collection contains no element matching the predicate.");
                }
            }
            throw new NoSuchElementException("Collection contains no element matching the predicate.");
        }
        return treeMap;
    }
}
