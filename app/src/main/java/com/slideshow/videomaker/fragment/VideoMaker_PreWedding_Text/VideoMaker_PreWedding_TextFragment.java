package com.slideshow.videomaker.fragment.VideoMaker_PreWedding_Text;

import android.content.DialogInterface;
import android.graphics.Color;
import android.graphics.Typeface;
import android.os.Bundle;

import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageButton;
import android.widget.TextView;
import android.widget.Toast;

import com.slideshow.maker.model.FontModel;
import com.slideshow.videomaker.activity.VideoMaker_PreWedding_EditPhotoActivity;
import com.slideshow.videomaker.adapter.VideoMaker_PreWedding_FontAdapter;
import com.slideshow.videomaker.interfaces.VideoMaker_PreWedding_ColorFragmentListener;
import com.slideshow.videomaker.interfaces.VideoMaker_PreWedding_FontFragmentListener;
import com.slideshow.videomaker.interfaces.VideoMaker_PreWedding_FormatTextFragmentListener;
import com.slideshow.videomaker.interfaces.VideoMaker_PreWedding_StrokeFragmentListener;
import com.slideshow.videomaker.interfaces.VideoMaker_PreWedding_TextFragmentListener;
import com.slideshow.videomaker.photoeditor.VideoMaker_PreWedding_OnPhotoEditorListener;
import com.slideshow.videomaker.photoeditor.VideoMaker_PreWedding_PhotoEditor;
import com.slideshow.videomaker.photoeditor.VideoMaker_PreWedding_PhotoEditorView;
import com.slideshow.videomaker.view.VideoMaker_PreWedding_StrokeTextView;
import com.flask.colorpicker.ColorPickerView;
import com.flask.colorpicker.builder.ColorPickerClickListener;
import com.flask.colorpicker.builder.ColorPickerDialogBuilder;
import com.triple.photo.video.maker.R;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;

public class VideoMaker_PreWedding_TextFragment extends Fragment implements VideoMaker_PreWedding_TextFragmentListener {

    public static Typeface prewedding_defaultTypeface;
    private RecyclerView prewedding_recyclerViewFont;
    private ImageButton prewedding_btnAddText;
    public VideoMaker_PreWedding_PhotoEditor prewedding_mPhotoEditor;
    private VideoMaker_PreWedding_PhotoEditorView prewedding_imgPhotoEditor;
    private ImageButton prewedding_buttonSelectColor;
    private VideoMaker_PreWedding_ColorFragmentListener colorFragmentListener;
    private VideoMaker_PreWedding_FontFragmentListener prewedding_FontListener;
    private VideoMaker_PreWedding_FormatTextFragmentListener prewedding_Stylelistener;
    private VideoMaker_PreWedding_StrokeFragmentListener strokeFragmentListener;
    private TextView prewedding_btnBold, prewedding_btnItalic, btnFontWeight;
    private boolean isItalicChecked = false;
    private VideoMaker_PreWedding_StrokeTextView prewedding_textViewMain;
    private TreeMap<Integer, String> fontWeights;
    private List<FontModel> listFont;
    private VideoMaker_PreWedding_FontAdapter prewedding_fontAdapter;

    public void setListener(VideoMaker_PreWedding_EditPhotoActivity editPhotoActivity) {
        this.colorFragmentListener = editPhotoActivity;
        this.prewedding_Stylelistener = editPhotoActivity;
        this.prewedding_FontListener = editPhotoActivity;
        this.strokeFragmentListener = editPhotoActivity;
    }

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        View inflate = inflater.inflate(R.layout.fragment_text_image, container, false);
        this.prewedding_recyclerViewFont =  inflate.findViewById(R.id.fontRecyclerView);
        this.prewedding_btnAddText = inflate.findViewById(R.id.btnAddText);
        this.prewedding_imgPhotoEditor = getActivity().findViewById(R.id.imgPhotoEditor);
        this.prewedding_buttonSelectColor = inflate.findViewById(R.id.btnSelectColor);
        this.prewedding_btnBold = inflate.findViewById(R.id.btnBold);
        this.prewedding_btnItalic = inflate.findViewById(R.id.btnItalic);
        this.btnFontWeight = inflate.findViewById(R.id.btnFontWeight);
        fontWeights = (TreeMap<Integer, String>) getFontWeightMap();

        this.btnFontWeight.setText(fontWeights.get(0));
        this.listFont = prewedding_loadFontList();

        prewedding_defaultTypeface = Typeface.createFromAsset(getActivity().getAssets(), "font/san_regular.ttf");
        this.prewedding_mPhotoEditor = new VideoMaker_PreWedding_PhotoEditor.Builder(getActivity(), this.prewedding_imgPhotoEditor).setPinchTextScalable(true).setDefaultEmojiTypeface(prewedding_defaultTypeface).build();
        this.prewedding_mPhotoEditor.setTextFragmentListener(this);
        this.prewedding_mPhotoEditor.setOnPhotoEditorListener((VideoMaker_PreWedding_OnPhotoEditorListener) getActivity());
        this.prewedding_recyclerViewFont.setLayoutManager(new LinearLayoutManager(getContext(), LinearLayoutManager.HORIZONTAL, false));
        this.prewedding_fontAdapter = new VideoMaker_PreWedding_FontAdapter(getContext(), new VideoMaker_PreWedding_FontAdapter.FontAdapterClickListener() {
            @Override
            public void onFontItemSelected(int position) {
                VideoMaker_PreWedding_TextFragment.this.prewedding_FontListener.onFontSelected(listFont.get(position).getFont());
            }
        }, listFont);

        this.prewedding_recyclerViewFont.setAdapter(prewedding_fontAdapter);

        this.prewedding_btnAddText.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                if(((VideoMaker_PreWedding_EditPhotoActivity) getActivity()).prewedding_numberAddedView < 16){
                    VideoMaker_PreWedding_TextFragment.this.prewedding_mPhotoEditor.addText(VideoMaker_PreWedding_TextFragment.this.getActivity().getString(R.string.doubletap), VideoMaker_PreWedding_TextFragment.this.getActivity().getResources().getColor(R.color.white));
                    VideoMaker_PreWedding_TextFragment.this.strokeFragmentListener.onStrokeWidthChangeListener(0);
                    VideoMaker_PreWedding_TextFragment.this.strokeFragmentListener.onStrokeColorSelected(Integer.valueOf(Color.parseColor("#FFFFFF")).intValue());
                }
                else{
                    Toast.makeText(getActivity(), R.string.maxtext, Toast.LENGTH_LONG).show();
                }
            }
        });

        this.prewedding_buttonSelectColor.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                if(VideoMaker_PreWedding_TextFragment.this.getTextViewMain() == null){
                    return;
                }
                ColorPickerDialogBuilder.with(VideoMaker_PreWedding_TextFragment.this.getActivity()).setTitle("Select color").wheelType(ColorPickerView.WHEEL_TYPE.CIRCLE).density(12).setPositiveButton((CharSequence) "OK", (ColorPickerClickListener) new ColorPickerClickListener() {
                    public void onClick(DialogInterface dialogInterface, int i, Integer[] numArr) {
                        if (VideoMaker_PreWedding_TextFragment.this.colorFragmentListener != null) {
                            VideoMaker_PreWedding_TextFragment.this.colorFragmentListener.onColorSelected(i);
                            VideoMaker_PreWedding_TextFragment.this.strokeFragmentListener.onStrokeColorSelected(i);
                        }
                    }
                }).setNegativeButton( "Cancel",  new DialogInterface.OnClickListener() {
                    public void onClick(DialogInterface dialogInterface, int i) {
                    }
                }).build().show();
            }
        });

        prewedding_btnBold.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {

                if (VideoMaker_PreWedding_TextFragment.this.prewedding_Stylelistener == null) {
                    return;
                }

                prewedding_textViewMain = getTextViewMain();
                if(prewedding_textViewMain == null){
                    return;
                }
                isItalicChecked = false;

                if(prewedding_textViewMain.getPrewedding_mStrokeWidth() >= 6){
                    VideoMaker_PreWedding_TextFragment.this.prewedding_Stylelistener.onTextStyle(3);
                    VideoMaker_PreWedding_TextFragment.this.strokeFragmentListener.onStrokeWidthChangeListener(0);
                    VideoMaker_PreWedding_TextFragment.this.prewedding_Stylelistener.onTextStyle(4);
                    btnFontWeight.setText(fontWeights.get(0));
                }else{
                    VideoMaker_PreWedding_TextFragment.this.prewedding_Stylelistener.onTextStyle(4);
                    VideoMaker_PreWedding_TextFragment.this.strokeFragmentListener.onStrokeWidthChangeListener(6);
                    btnFontWeight.setText(fontWeights.get(6));
                }
                setButtonBackgrounds(prewedding_btnBold);
            }
        });

        prewedding_btnItalic.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                if (VideoMaker_PreWedding_TextFragment.this.prewedding_Stylelistener == null) {
                    return;
                }
                prewedding_textViewMain = getTextViewMain();
                if(prewedding_textViewMain == null){
                    return;
                }
                int style = prewedding_textViewMain.getTypeface().getStyle();
                isItalicChecked = (style & Typeface.ITALIC) == 0;
                if(isItalicChecked){
                    VideoMaker_PreWedding_TextFragment.this.prewedding_Stylelistener.onTextStyle(3);
                    VideoMaker_PreWedding_TextFragment.this.strokeFragmentListener.onStrokeWidthChangeListener(0);
                    btnFontWeight.setText(fontWeights.get(0));
                }
                else{
                    VideoMaker_PreWedding_TextFragment.this.prewedding_Stylelistener.onTextStyle(4);
                }
                setButtonBackgrounds(prewedding_btnItalic);
            }
        });

        this.btnFontWeight.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                prewedding_textViewMain = getTextViewMain();
                if(prewedding_textViewMain == null){
                    return;
                }
                VideoMaker_PreWedding_TextFragment.this.prewedding_Stylelistener.onTextStyle(4);
                int textStroke = prewedding_textViewMain.getPrewedding_mStrokeWidth() + 1;
                if(textStroke > fontWeights.size()-1){
                    textStroke = 0;
                    VideoMaker_PreWedding_TextFragment.this.prewedding_Stylelistener.onTextStyle(3);
                    VideoMaker_PreWedding_TextFragment.this.strokeFragmentListener.onStrokeWidthChangeListener(textStroke);
                    VideoMaker_PreWedding_TextFragment.this.prewedding_Stylelistener.onTextStyle(4);
                }
                btnFontWeight.setText(fontWeights.get(textStroke));
                VideoMaker_PreWedding_TextFragment.this.strokeFragmentListener.onStrokeWidthChangeListener(textStroke);
                setButtonBackgrounds(btnFontWeight);
            }
        });

        return inflate;
    }


    private List<FontModel> prewedding_loadFontList() {
        ArrayList<FontModel> arrayList = new ArrayList();
        arrayList.add(new FontModel("san_regular.ttf", "San Regular"));
        arrayList.add(new FontModel("aamain.otf", "Aamain"));
        arrayList.add(new FontModel("AndesRoundedLight.otf", "Andes Rounded"));
        arrayList.add(new FontModel("Auther Typeface.otf", "Auther Typeface"));
        arrayList.add(new FontModel("BalihoScript.otf", "Baliho Script"));
        arrayList.add(new FontModel("Blooming Elegant Hand1.otf", "Blooming Elegant"));
        arrayList.add(new FontModel("BloomingElegant1.otf", "Blooming Elegant"));
        arrayList.add(new FontModel("BreeSerif.otf", "Bree Serif"));
        arrayList.add(new FontModel("Butcherandblock.otf", "Butcher Block"));
        arrayList.add(new FontModel("Cucho.otf", "Cucho"));
        arrayList.add(new FontModel("EnyoSerif-Medium.otf", "Enyo Serif"));
        arrayList.add(new FontModel("Fairy Tales.otf", "Fairy Tales"));
        arrayList.add(new FontModel("Fester Bold.otf", "Fester Bold"));
        arrayList.add(new FontModel("Fetridge.otf", "Fetridge"));
        arrayList.add(new FontModel("FS Fabrizio.ttf", "FS Fabrizio"));
        arrayList.add(new FontModel("Gotham-Medium.otf", "Gotham Medium"));
        arrayList.add(new FontModel("HapnaSlabSerif-Light.otf", "Hapna Slab"));
        arrayList.add(new FontModel("Helena.otf", "Helena"));
        arrayList.add(new FontModel("Hipsteria.ttf", "Hipsteria"));
        arrayList.add(new FontModel("iCiel Alina.otf", "iCiel Alina"));
        arrayList.add(new FontModel("iCiel Altus.otf", "iCiel Altus"));
        arrayList.add(new FontModel("iCiel Brush Up.ttf", "iCiel Brush"));
        arrayList.add(new FontModel("iciel Cadena.ttf", "iCiel Cadena"));
        arrayList.add(new FontModel("iCiel Ciaobella.otf", "iCiel Ciaobella"));
        arrayList.add(new FontModel("iCiel Crocante.otf", "iCiel Crocante"));
        arrayList.add(new FontModel("iCiel Finch bold.otf", "iCiel Finch"));
        arrayList.add(new FontModel("iCiel Grandma.otf", "iCiel Grandma"));
        arrayList.add(new FontModel("iCiel Kermel.otf", "iCiel Kermel"));
        arrayList.add(new FontModel("iCiel Koni Black.otf", "iCiel Koni"));
        arrayList.add(new FontModel("iCiel LachicPro.otf", "iCiel LachicPro"));
        arrayList.add(new FontModel("iCiel LaChicProShaded.otf", "iCiel LaChicProShaded"));
//        arrayList.add(new FontModel("iCiel Pacifico.otf", "iCiel Pacifico"));
        arrayList.add(new FontModel("iCiel Rukola.otf", "iCiel Rukola"));
        arrayList.add(new FontModel("iCiel Rukola.otf", "iCiel Rukola"));
        arrayList.add(new FontModel("iCiel Simplifica.otf", "iCiel Simplifica"));
        arrayList.add(new FontModel("iCiel TALUHLA.otf", "iCiel TALUHLA"));
        arrayList.add(new FontModel("iCielAmerigraf.otf", "iCiel Amerigraf"));
        arrayList.add(new FontModel("iCielBambola.otf", "iCiel Bambola"));
        arrayList.add(new FontModel("iCielCadena.otf", "iCiel Cadena"));
        arrayList.add(new FontModel("iCielLiebeErika.otf", "iCiel LiebeErika"));
        arrayList.add(new FontModel("iCielLOUSIANE.otf", "iCiel LOUSIANE"));
        arrayList.add(new FontModel("iCielPanton-BlackItalic.otf", "iCiel Panton"));
        arrayList.add(new FontModel("iCielParisSerif-Bold.otf", "iCiel ParisSerif"));
        arrayList.add(new FontModel("iCielPequena.otf", "iCiel Pequena"));
        arrayList.add(new FontModel("iCielSoupofJustice.otf", "iCiel SoupofJustice"));
        arrayList.add(new FontModel("Kermel-regular.ttf", "Kermel"));
        arrayList.add(new FontModel("Latinotype - Queulat Uni.otf", "Latinotype Queulat"));
        arrayList.add(new FontModel("LesFruits.ttf", "Les Fruits"));
        arrayList.add(new FontModel("Mijas-Ultra.otf", "Mijas Ultra"));
        arrayList.add(new FontModel("Nabila.ttf", "Nabila"));
        arrayList.add(new FontModel("Pony.ttf", "Pony"));
        arrayList.add(new FontModel("QX_LatypeCondensed.ttf", "QX Latype"));
        arrayList.add(new FontModel("Sanelma.otf", "Sanelma"));
        arrayList.add(new FontModel("SanFranciscoDisplay-Medium.otf", "San Francisco"));
        arrayList.add(new FontModel("ShowcaseSans.ttf", "Showcase Sans"));
        arrayList.add(new FontModel("Smoothy-Cursive.ttf", "Smoothy Cursive"));
        arrayList.add(new FontModel("Smoothy-Sans.ttf", "Smoothy Sans"));
        arrayList.add(new FontModel("Stringfellows.otf", "Stringfellows"));
        arrayList.add(new FontModel("SVN-Candlescript-Pro.otf", "SVN Candlescript"));
        arrayList.add(new FontModel("SVN-Goldeye Type.ttf", "SVN Goldeye"));
        arrayList.add(new FontModel("SVN-Journey-Bold.otf", "SVN Journey"));
        arrayList.add(new FontModel("SVN-Pepper-Hands.ttf", "SVN Pepper"));
        arrayList.add(new FontModel("SVN-The Carpenter Regular.otf", "SVN The Carpenter"));
        arrayList.add(new FontModel("UVF LH Line1 Sans Thin.ttf", "UVF LH Line1"));
        arrayList.add(new FontModel("zitroneFY.otf", "Zitrone"));
        return arrayList;
    }

    public Map<Integer, String> getFontWeightMap(){
        Map<Integer, String> fontWeights = new TreeMap<>();
        fontWeights.put(0, getString(R.string.text_0));//Thin
        fontWeights.put(1, getString(R.string.text_1));
        fontWeights.put(2, getString(R.string.text_2));
        fontWeights.put(3, getString(R.string.text_3));
        fontWeights.put(4, getString(R.string.text_4));
        fontWeights.put(5, getString(R.string.text_5));
        fontWeights.put(6, getString(R.string.text_6));
        fontWeights.put(7, getString(R.string.text_7));
        fontWeights.put(8, getString(R.string.text_8));
        return fontWeights;
    }

    @Override
    public void setTextStyle() {
        prewedding_textViewMain = getTextViewMain();
        if(prewedding_textViewMain == null){
            return;
        }
        btnFontWeight.setText(fontWeights.get(prewedding_textViewMain.getPrewedding_mStrokeWidth()));

        int fontPosition = getfontPosition();
        if(fontPosition == -1) return;
        prewedding_recyclerViewFont.scrollToPosition(fontPosition);
        prewedding_fontAdapter.setSelectedPosition(fontPosition);
    }

    private VideoMaker_PreWedding_StrokeTextView  getTextViewMain(){
        return ((VideoMaker_PreWedding_EditPhotoActivity)getActivity()).getPrewedding_textViewMain();
    }

    private int getfontPosition(){
        for (int i = 0; i < listFont.size(); i++){
            if(listFont.get(i).getFont().equals(prewedding_textViewMain.getFontFamily())){
                return i;
            }
        }
        return -1;
    }

    private void setButtonBackgrounds(TextView btnTextView){
        prewedding_btnBold.setBackgroundResource(R.drawable.bg_transparant);
        prewedding_btnItalic.setBackgroundResource(R.drawable.bg_transparant);
        btnFontWeight.setBackgroundResource(R.drawable.bg_transparant);

        if(btnTextView == prewedding_btnBold) {
            prewedding_btnBold.setBackgroundResource(R.drawable.bg_primary_rounded_text);
        }
        else if (btnTextView == prewedding_btnItalic){
            prewedding_btnItalic.setBackgroundResource(R.drawable.bg_primary_rounded_text);
        }
        else if (btnTextView == btnFontWeight){
            btnFontWeight.setBackgroundResource(R.drawable.bg_primary_rounded_text);
        }


    }
}