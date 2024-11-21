//package com.lesadrax.registrationclient.from.ui;
//
//import android.content.Context;
//import android.content.res.TypedArray;
//import android.util.AttributeSet;
//import android.view.LayoutInflater;
//import android.view.View;
//import android.widget.CheckBox;
//import android.widget.FrameLayout;
//import android.widget.LinearLayout;
//import android.widget.RadioButton;
//import android.widget.TextView;
//
//import androidx.annotation.Nullable;
//
//import com.lesadrax.registrationclient.R;
//import com.lesadrax.registrationclient.from.model.FormField;
//
//// Custom toggleView class
//public class MyChecks extends FrameLayout {
//
//    private LinearLayout list;
//    private TextView hintTv;
//
//    private FormField.FormOption[] options;
//    private String hint;
//
//    private boolean isPasswordVisible = true;
//
//
//    private OnSwitchedListener onSwitchedListener;
//
//    public MyChecks(Context context) {
//        super(context);
//    }
//
//    public MyChecks(Context context, @Nullable AttributeSet attrs) {
//        super(context, attrs);
//        init(attrs);
//    }
//
//    public MyChecks(Context context, @Nullable AttributeSet attrs, int defStyleAttr) {
//        super(context, attrs, defStyleAttr);
//        init(attrs);
//    }
//
//    /**
//     * Builds the MyToggleView with the provided options and initializes it with the attributes.
//     */
//    public void build(FormField.FormOption[] options){
//        this.options = options;
//
//        init(null);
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
//        // Inflate the custom_toggle layout and add it to the view
//        View view = LayoutInflater.from(getContext()).inflate(R.layout.custom_checks, null,false);
//        addView(view);
//
//        hintTv = view.findViewById(R.id.hint);
//        list = view.findViewById(R.id.option_list);
//        hintTv.setText(hint);
//
//        for (int i = 0; i < options.length; i++){
//
//            CheckBox box = new CheckBox(getContext());
//            box.setText(options[i].getName());
//
//            int finalI = i;
//            box.setOnCheckedChangeListener((buttonView, isChecked) -> {
//
//                if (isChecked)
//                    if (onSwitchedListener != null)
//                        onSwitchedListener.onSwitched(options[finalI]);
//
//            });
//
//            list.addView(box);
//        }
//
//    }
//
//
//    public String getHint() {
//        return hint;
//    }
//
//    public void setHint(String hint) {
//        this.hint = hint;
//    }
//
//    public boolean isPasswordVisible() {
//        return isPasswordVisible;
//    }
//
//    public void setPasswordVisible(boolean passwordVisible) {
//        isPasswordVisible = passwordVisible;
//    }
//
//    public TextView getHintTv() {
//        return hintTv;
//    }
//
//    public void setHintTv(TextView hintTv) {
//        this.hintTv = hintTv;
//    }
//
//    public void setOnSwitchedListener(OnSwitchedListener onSwitchedListener) {
//        this.onSwitchedListener = onSwitchedListener;
//    }
//
//    /**
//     * The listener interface for handling the switch event.
//     */
//    public interface OnSwitchedListener {
//        /**
//         * Called when the switch is toggled between options.
//         */
//        void onSwitched(FormField.FormOption option);
//    }
//
//}
