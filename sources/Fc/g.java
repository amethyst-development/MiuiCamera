package Fc;

import Me.r;
import android.content.Context;
import android.graphics.drawable.Drawable;
import com.android.camera.R;
import com.android.camera.data.observeable.RxData;
import com.android.camera.fragment.film.FragmentFilmDreamProcess;
import com.android.camera.fragment.music.FragmentLiveMusicPager;
import com.android.camera.fragment.music.MusicAdapter;
import com.android.camera.litegallery.GalleryContainerManager;
import com.android.camera.log.Log;
import com.android.camera2.compat.theme.custom.mm.top.MainTopBar;
import com.bumptech.glide.load.MultiTransformation;
import com.bumptech.glide.load.resource.bitmap.CenterCrop;
import com.bumptech.glide.load.resource.bitmap.RoundedCorners;
import com.bumptech.glide.request.RequestOptions;
import com.xiaomi.microfilm.milive.FragmentLiveReview;
import com.xiaomi.milive.music.FragmentMusicRecommend;
import io.reactivex.functions.Consumer;
import java.util.List;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class g implements Consumer {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f2851a;
    public final /* synthetic */ Object b;

    public /* synthetic */ g(Object obj, int i10) {
        this.f2851a = i10;
        this.b = obj;
    }

    @Override // io.reactivex.functions.Consumer
    public final void accept(Object obj) throws Exception {
        int i10 = 1;
        char c6 = 1;
        Object obj2 = this.b;
        switch (this.f2851a) {
            case 0:
                FragmentLiveReview.Ac((FragmentLiveReview) obj2, (Integer) obj);
                break;
            case 1:
                ((K2.f) obj2).invoke(obj);
                break;
            case 2:
                Log.d(((FragmentMusicRecommend) obj2).TAG, "downloadItem success: ", new Object[0]);
                break;
            case 3:
                FragmentFilmDreamProcess fragmentFilmDreamProcess = (FragmentFilmDreamProcess) obj2;
                fragmentFilmDreamProcess.getClass();
                fragmentFilmDreamProcess.Td(((Integer) ((RxData.c) obj).f12835a).intValue());
                break;
            case 4:
                ((MainTopBar) obj2).lambda$checkFeatureState$43((RxData.c) obj);
                break;
            case 5:
                com.android.camera.litegallery.a aVar = (com.android.camera.litegallery.a) obj;
                m3.n nVar = (m3.n) obj2;
                int iC = GalleryContainerManager.d().c(aVar);
                StringBuilder sbG = Mf.f.g(iC, "initFirstLoader load sucess positionInList: ", ", pendingItems size: ");
                sbG.append(nVar.f24041f.size());
                Log.d(m3.n.f24038g, sbG.toString(), new Object[0]);
                GalleryContainerManager galleryContainerManagerD = GalleryContainerManager.d();
                galleryContainerManagerD.getClass();
                galleryContainerManagerD.m(new r(galleryContainerManagerD, i10, aVar, c6 == true ? 1 : 0));
                nVar.b(iC);
                break;
            case 6:
                List<s2.f> list = (List) obj;
                FragmentLiveMusicPager fragmentLiveMusicPager = (FragmentLiveMusicPager) obj2;
                long j10 = fragmentLiveMusicPager.f14482g;
                Context context = fragmentLiveMusicPager.getContext();
                MusicAdapter musicAdapter = new MusicAdapter();
                musicAdapter.d = new Drawable[]{context.getDrawable(R.drawable.ic_local_music_default_cover_1), context.getDrawable(R.drawable.ic_local_music_default_cover_2), context.getDrawable(R.drawable.ic_local_music_default_cover_3)};
                musicAdapter.f14499c = context;
                musicAdapter.f14498a = fragmentLiveMusicPager;
                musicAdapter.b = list;
                musicAdapter.e = j10;
                musicAdapter.f14501g = new RequestOptions().transform(new MultiTransformation(new CenterCrop(), new RoundedCorners(context.getResources().getDimensionPixelSize(R.dimen.d2m))));
                fragmentLiveMusicPager.f14490o = musicAdapter;
                Hd.c cVar = new Hd.c();
                cVar.b = fragmentLiveMusicPager;
                cVar.f3500a = list;
                musicAdapter.f14500f = cVar;
                fragmentLiveMusicPager.f14479a.setAdapter(musicAdapter);
                break;
            case 7:
                ((com.android.camera2.compat.theme.custom.mm.top.editor.b) obj2).invoke(obj);
                break;
            default:
                ((V2.g) obj2).accept(Ag.c.v((Throwable) obj));
                break;
        }
    }
}
