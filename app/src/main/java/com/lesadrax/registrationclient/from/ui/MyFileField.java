package com.lesadrax.registrationclient.from.ui;

import static com.lesadrax.registrationclient.from.utils.FormIntents.CAMERA_REQUEST;
import static com.lesadrax.registrationclient.from.utils.FormIntents.PICK_FILE_REQUEST;

import android.Manifest;
import android.app.Activity;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.net.Uri;
import android.provider.MediaStore;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.TextView;

import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;

import com.google.android.material.textfield.TextInputLayout;
import com.lesadrax.registrationclient.BuildConfig;
import com.lesadrax.registrationclient.R;
import com.lesadrax.registrationclient.from.utils.FormUtils;

import java.io.File;


// Custom Spinner class
public class MyFileField extends FrameLayout {

    private EditText textView;
    private TextInputLayout hintTv;
    private View close;

    private String name;
    private String mime;
    private String[] extras;

    private String path;
    private String text;
    private String hint;

    private OnSelectListener onSelectListener;

    public MyFileField(Context context) {
        super(context);
    }

    public MyFileField(Context context, @Nullable AttributeSet attrs) {
        super(context, attrs);
        init(attrs);
    }

    public MyFileField(Context context, @Nullable AttributeSet attrs, int defStyleAttr) {
        super(context, attrs, defStyleAttr);
        init(attrs);
    }

    /**
     * Builds the MySpinner view by initializing it with the provided attributes.
     */
    public void build(String name, String mime, String[] extras){
        this.name = name;
        this.mime = mime;
        this.extras = extras;

        if (this.mime == null){
            this.mime = "*/*";
        }

        init(null);
    }

    /**
     * Initializes the MySpinner view with the provided attributes.
     *
     * @param attrs The attribute set.
     */
    private void init(@Nullable AttributeSet attrs){

        if (getContext() == null)
            return;

        // Inflate the custom_spinner layout and add it to the view
        View view = LayoutInflater.from(getContext()).inflate(R.layout.custom_file_picker, null,false);
        addView(view);

        textView = view.findViewById(R.id.et);
        hintTv = view.findViewById(R.id.hint);
        close = view.findViewById(R.id.close_button);

        textView.setId(View.generateViewId());
        hintTv.setId(View.generateViewId());

        textView.setOnFocusChangeListener((v, hasFocus) -> {
            if (hasFocus){
                openFilePicker();
            }
        });
        textView.setOnClickListener(v -> {
            openFilePicker();
        });
        close.setOnClickListener(v -> {
            clear();
        });


        hintTv.setHint(getHint());

//        Typeface typeface = ResourcesCompat.getFont(getContext(), R.font.exo_semibold);
//        textView.setTypeface(typeface);

    }

    private AppCompatActivity getActivity() {
        Context context = getContext();
        while (context instanceof ContextWrapper) {
            if (context instanceof AppCompatActivity) {
                return (AppCompatActivity) context;
            }
            context = ((ContextWrapper) context).getBaseContext();
        }
        return null;
    }


    private void openFilePicker() {
        Activity activity = getActivity();
        if (activity == null) return;
        if (path == null) {
            FormUtils.openFilePicker(activity, extras, mime, name);
        } else {
            Intent intent = new Intent(activity, ImagePreviewActivity.class);
            intent.putExtra("imagePath", path);
            activity.startActivity(intent);
        }
    }



    public void clear(){
        path = null;
        text = null;
        textView.setText("");
        close.setVisibility(GONE);
//        textView.setText("Cliquez pour choisir");
    }

    public String getHint() {
        return hint;
    }

    public void setHint(String hint) {
        this.hint = hint;
    }

    public TextView getTextView() {
        return textView;
    }


    public String getText() {
        return text;
    }

    public void setText(String text) {
        textView.setText(text);
        this.text = text;

        if (!TextUtils.isEmpty(text))
            close.setVisibility(VISIBLE);
    }

    public String getPath() {
        return path;
    }

    public void setPath(String path) {
        this.path = path;
    }

    public TextInputLayout getHintTv() {
        return hintTv;
    }

    public void setOnSelectListener(OnSelectListener onSelectListener) {
        this.onSelectListener = onSelectListener;
    }

    public interface OnSelectListener {
        void onSelect(String date);
    }
}
