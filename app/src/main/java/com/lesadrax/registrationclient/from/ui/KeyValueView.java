//package com.lesadrax.registrationclient.from.ui;
//
//import android.content.Context;
//import android.util.AttributeSet;
//import android.view.LayoutInflater;
//import android.view.View;
//import android.widget.FrameLayout;
//import android.widget.ImageView;
//import android.widget.RadioButton;
//import android.widget.TextView;
//
//import androidx.annotation.Nullable;
//
//
//// Custom toggleView class
//public class KeyValueView extends FrameLayout {
//
//    ImageView iconIv;
//    TextView keyTv;
//    TextView valueTv;
//
//    private int icon;
//    private String key;
//    private String value;
//    public KeyValueView(Context context) {
//        super(context);
//        init(null);
//    }
//
//    public KeyValueView(Context context, @Nullable AttributeSet attrs) {
//        super(context, attrs);
//        init(attrs);
//    }
//    public KeyValueView(Context context, @Nullable AttributeSet attrs, int defStyleAttr) {
//        super(context, attrs, defStyleAttr);
//        init(attrs);
//    }
//
//    /**
//     * Builds the MyToggleView with the provided options and initializes it with the attributes.
//     */
//    public View build(String key, String value, int icon){
//        this.icon = icon;
//        this.key = key;
//        this.value = value;
//
//        iconIv.setImageResource(icon);
//        keyTv.setText(key);
//        valueTv.setText(value);
//        return this;
//    }
//
//    /**
//     * Initializes the MyToggleView with the provided attributes.
//     *
//     * @param attrs The attribute set.
//     */
//    private void init(@Nullable AttributeSet attrs){
//
//        if (getContext() == null)
//            return;
//
//        // Retrieve attribute values from XML
//
//        // Inflate the custom_toggle layout and add it to the view
//        View view = LayoutInflater.from(getContext()).inflate(R.layout.custom_value_view, null,false);
//        addView(view);
//
//        iconIv = view.findViewById(R.id.icon);
//        keyTv = view.findViewById(R.id.key);
//        valueTv = view.findViewById(R.id.value);
//
//    }
//}
