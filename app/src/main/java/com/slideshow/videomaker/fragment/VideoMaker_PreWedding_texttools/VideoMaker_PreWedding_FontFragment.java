package com.slideshow.videomaker.fragment.VideoMaker_PreWedding_texttools;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.LinearSnapHelper;
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;
import java.util.List;

import com.slideshow.maker.model.FontModel;
import com.slideshow.videomaker.adapter.VideoMaker_PreWedding_FontAdapter;
import com.slideshow.videomaker.view.VideoMaker_PreWedding_PickerLayoutManager;
import com.slideshow.videomaker.interfaces.VideoMaker_PreWedding_FontFragmentListener;
import com.triple.photo.video.maker.R;

public class VideoMaker_PreWedding_FontFragment extends Fragment implements VideoMaker_PreWedding_FontAdapter.FontAdapterClickListener {
    VideoMaker_PreWedding_FontAdapter prewedding_fontAdapter;
    List<FontModel> prewedding_fontList;
    VideoMaker_PreWedding_FontFragmentListener prewedding_listener;
    RecyclerView prewedding_recyclerFont;

    public void onFontItemSelected(int position) {
    }

    private List<FontModel> prewedding_loadFontList() {
        ArrayList<FontModel> arrayList = new ArrayList();
        arrayList.add(new FontModel("san_regular.ttf", "San Regular"));
        arrayList.add(new FontModel("aamain.otf", "Aamain"));
        arrayList.add(new FontModel("AndesRoundedLight.otf", "Andes Rounded Light"));
        arrayList.add(new FontModel("Auther Typeface.otf", "Auther Typeface"));
        arrayList.add(new FontModel("BalihoScript.otf", "Baliho Script"));
        arrayList.add(new FontModel("Blooming Elegant Hand1.otf", "Blooming Elegant Hand"));
        arrayList.add(new FontModel("BloomingElegant1.otf", "Blooming Elegant"));
        arrayList.add(new FontModel("BreeSerif.otf", "Bree Serif"));
        arrayList.add(new FontModel("Butcherandblock.otf", "Butcher and Block"));
        arrayList.add(new FontModel("Cucho.otf", "Cucho"));
        arrayList.add(new FontModel("EnyoSerif-Medium.otf", "Enyo Serif Medium"));
        arrayList.add(new FontModel("Fairy Tales.otf", "Fairy Tales"));
        arrayList.add(new FontModel("Fester Bold.otf", "Fester Bold"));
        arrayList.add(new FontModel("Fetridge.otf", "Fetridge"));
        arrayList.add(new FontModel("FS Fabrizio.ttf", "FS Fabrizio"));
        arrayList.add(new FontModel("Gotham-Medium.otf", "Gotham Medium"));
        arrayList.add(new FontModel("HapnaSlabSerif-Light.otf", "Hapna Slab Serif Light"));
        arrayList.add(new FontModel("Helena.otf", "Helena"));
        arrayList.add(new FontModel("Hipsteria.ttf", "Hipsteria"));
        arrayList.add(new FontModel("iCiel Alina.otf", "iCiel Alina"));
        arrayList.add(new FontModel("iCiel Altus.otf", "iCiel Altus"));
        arrayList.add(new FontModel("iCiel Brush Up.ttf", "iCiel Brush Up"));
        arrayList.add(new FontModel("iciel Cadena.ttf", "iCiel Cadena"));
        arrayList.add(new FontModel("iCiel Ciaobella.otf", "iCiel Ciaobella"));
        arrayList.add(new FontModel("iCiel Crocante.otf", "iCiel Crocante"));
        arrayList.add(new FontModel("iCiel Finch bold.otf", "iCiel Finch bold"));
        arrayList.add(new FontModel("iCiel Grandma.otf", "iCiel Grandma"));
        arrayList.add(new FontModel("iCiel Kermel.otf", "iCiel Kermel"));
        arrayList.add(new FontModel("iCiel Koni Black.otf", "iCiel Koni Black"));
        arrayList.add(new FontModel("iCiel LachicPro.otf", "iCiel LachicPro"));
        arrayList.add(new FontModel("iCiel LaChicProShaded.otf", "iCiel LaChicProShaded"));
        arrayList.add(new FontModel("iCiel Pacifico.otf", "iCiel Pacifico"));
        arrayList.add(new FontModel("iCiel Rukola.otf", "iCiel Rukola"));
        arrayList.add(new FontModel("iCiel Rukola.otf", "iCiel Rukola"));
        arrayList.add(new FontModel("iCiel Simplifica.otf", "iCiel Simplifica"));
//        arrayList.add("iCiel TALUHLA.otf");
//        arrayList.add("iCielAmerigraf.otf");
//        arrayList.add("iCielBambola.otf");
//        arrayList.add("iCielCadena.otf");
//        arrayList.add("iCielLiebeErika.otf");
//        arrayList.add("iCielLOUSIANE.otf");
//        arrayList.add("iCielPanton-BlackItalic.otf");
//        arrayList.add("iCielParisSerif-Bold.otf");
//        arrayList.add("iCielPequena.otf");
//        arrayList.add("iCielSoupofJustice.otf");
//        arrayList.add("Kermel-regular.ttf");
//        arrayList.add("Latinotype - Queulat Uni.otf");
//        arrayList.add("LesFruits.ttf");
//        arrayList.add("Mijas-Ultra.otf");
//        arrayList.add("Nabila.ttf");
//        arrayList.add("Pony.ttf");
//        arrayList.add("QX_LatypeCondensed.ttf");
//        arrayList.add("Sanelma.otf");
//        arrayList.add("SanFranciscoDisplay-Medium.otf");
//        arrayList.add("ShowcaseSans.ttf");
//        arrayList.add("Smoothy-Cursive.ttf");
//        arrayList.add("Smoothy-Sans.ttf");
//        arrayList.add("Stringfellows.otf");
//        arrayList.add("SVN-Candlescript-Pro.otf");
//        arrayList.add("SVN-Goldeye Type.ttf");
//        arrayList.add("SVN-Journey-Bold.otf");
//        arrayList.add("SVN-Pepper-Hands.ttf");
//        arrayList.add("SVN-The Carpenter Regular.otf");
//        arrayList.add("UVF LH Line1 Sans Thin.ttf");
//        arrayList.add("zitroneFY.otf");
        return arrayList;
    }

    public void setListener(VideoMaker_PreWedding_FontFragmentListener fontFragmentListener) {
        this.prewedding_listener = fontFragmentListener;
    }

    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        View inflate = layoutInflater.inflate(R.layout.fragment_text_font, viewGroup, false);
        VideoMaker_PreWedding_PickerLayoutManager pickerLayoutManager = new VideoMaker_PreWedding_PickerLayoutManager(getActivity(),RecyclerView.HORIZONTAL, false);
        pickerLayoutManager.setChangeAlpha(true);
        pickerLayoutManager.setprewedding_scaleDownBy(0.4f);
        pickerLayoutManager.setprewedding_scaleDownDistance(0.8f);
        this.prewedding_fontList = prewedding_loadFontList();
        RecyclerView findViewById = inflate.findViewById(R.id.recycler_font);
        this.prewedding_recyclerFont = findViewById;
        findViewById.setHasFixedSize(true);
        this.prewedding_recyclerFont.setLayoutManager(new LinearLayoutManager(getActivity(),RecyclerView.HORIZONTAL, false));
        VideoMaker_PreWedding_FontAdapter fontAdapter2 = new VideoMaker_PreWedding_FontAdapter(getActivity(), this, this.prewedding_fontList);
        this.prewedding_fontAdapter = fontAdapter2;
        this.prewedding_recyclerFont.setAdapter(fontAdapter2);
        new LinearSnapHelper().attachToRecyclerView(this.prewedding_recyclerFont);
        this.prewedding_recyclerFont.setLayoutManager(pickerLayoutManager);
        pickerLayoutManager.setprewedding_onScrollStopListener(new VideoMaker_PreWedding_PickerLayoutManager.onScrollStopListener() {
            public void selectedView(int i) {
                if (VideoMaker_PreWedding_FontFragment.this.prewedding_listener != null) {
                    VideoMaker_PreWedding_FontFragment.this.prewedding_listener.onFontSelected(VideoMaker_PreWedding_FontFragment.this.prewedding_fontList.get(i).getFont());
                }
            }
        });
        return inflate;
    }
}
