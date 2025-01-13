package com.lesadrax.registrationclient.ui.activity;

import android.content.Intent;
import android.os.AsyncTask;
import android.os.Bundle;
import android.util.Log;
import android.widget.Toast;

import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.Fragment;
import androidx.viewpager2.widget.ViewPager2;

import com.lesadrax.registrationclient.MyApp;
import com.lesadrax.registrationclient.R;
import com.lesadrax.registrationclient.data.model.Checklist;
import com.lesadrax.registrationclient.data.model.Operation;
import com.lesadrax.registrationclient.databinding.ActivityOperationBinding;
import com.lesadrax.registrationclient.from.FormPageAdapter;
import com.lesadrax.registrationclient.from.model.FormValue;
import com.lesadrax.registrationclient.from.utils.FormFieldParser;
import com.lesadrax.registrationclient.from.utils.FormUtils;
import com.lesadrax.registrationclient.ui.SignatureActivity;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

public class OperationActivity extends AppCompatActivity {

    private Operation op;

    List<FormPageAdapter.FormPageData> pageData = new ArrayList<>();
    private int current;
    private boolean isConflit;

    private ActivityOperationBinding b;

    Checklist cbo;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        b = ActivityOperationBinding.inflate(getLayoutInflater());
        setContentView(b.getRoot());

        op = (Operation) getIntent().getSerializableExtra("DATA");
        cbo = (Checklist) getIntent().getSerializableExtra("cbo");

        Map<String, FormValue> d1 = null;
        Map<String, FormValue> d2 = null;
        Map<String, FormValue> d3 = null;
        if (op != null){
            d1 = FormFieldParser.trimData(FormFieldParser.parseFormFields(this, R.raw.form_op_1), op.getFormValues());
            d2 = FormFieldParser.trimData(FormFieldParser.parseFormFields(this, R.raw.form_op_2), op.getFormValues());
            d3 = FormFieldParser.trimData(FormFieldParser.parseFormFields(this, R.raw.form_op_3), op.getFormValues());
        }

        pageData.add(new FormPageAdapter.FormPageData(R.raw.form_op_1, d1));
        pageData.add(new FormPageAdapter.FormPageData(R.raw.form_op_2, d2));
        pageData.add(new FormPageAdapter.FormPageData(R.raw.form_op_3, d3));

        FormPageAdapter sliderAdapter = new FormPageAdapter(this, pageData);
        b.pager.setAdapter(sliderAdapter);

        b.back.setOnClickListener(v -> {
            onBackPressed();
        });

        b.pager.registerOnPageChangeCallback(new ViewPager2.OnPageChangeCallback() {
            @Override
            public void onPageScrolled(int position, float positionOffset, int positionOffsetPixels) {
                super.onPageScrolled(position, positionOffset, positionOffsetPixels);
            }

            @Override
            public void onPageSelected(int position) {
                super.onPageSelected(position);
                current = position;
            }

            @Override
            public void onPageScrollStateChanged(int state) {
                super.onPageScrollStateChanged(state);
            }
        });
        b.pager.setCurrentItem(current);
        b.pager.setUserInputEnabled(false);

        b.btn.setOnClickListener(v -> {

            Fragment currentFragment = getSupportFragmentManager().findFragmentByTag("f" + current);

            if (currentFragment instanceof FormPageAdapter.PageFragment) {
                FormPageAdapter.PageFragment pageFragment = (FormPageAdapter.PageFragment) currentFragment;

                // Call the validate() method
                Map<String, FormValue> result = pageFragment.validate();

                if (result != null) {
                    // Go to the next page if the form is valid
                    if (current + 1 < pageData.size()) {
                        if (current == 0){
                            if (result.get("conflit") != null) {
                                if (FormUtils.getInt(result.get("conflit").getValue()) == 0) {
                                    isConflit = false;
                                    b.pager.setCurrentItem(2);
                                } else {
                                    isConflit = true;
                                    b.pager.setCurrentItem(1);
                                }
                            } else {
                                isConflit = false;
                                Toast.makeText(this, "Error", Toast.LENGTH_SHORT).show();
                            }
                        } else {
                            b.pager.setCurrentItem(current + 1);
                        }
                    } else {
                        Map<String, FormValue> data = sliderAdapter.getFormData();
                        if (data != null) {
                            Log.d("OOOOOOO", data.toString());
                            save(data);
                        }
                    }
                }
            }

        });
    }

    boolean saving;
    private void save(Map<String, FormValue> data){
        if (saving) return;
        saving = true;
        AsyncTask.execute(() -> {
            Operation a = new Operation();
//            if (data.get("lastname") != null && data.get("firstname") != null) {
//                a.setName(data.get("lastname").getDisplay()
//                        +" "+
//                        data.get("firstname").getDisplay());
//            }
            if (data.get("nup") != null) {
                a.setTag(data.get("nup").getDisplay());
            }
            if (data.get("firstConflictPartyNUP") != null) {
                a.setConflitTag(data.get("firstConflictPartyNUP").getDisplay());
            }
            a.setFormValues(data);
            if (op == null){
                //MyApp.getDatabase().operationDao().insertOperation(a);
                runOnUiThread(() -> {
                    startActivity(new Intent(OperationActivity.this , SignatureActivity.class).putExtra("before", "after").putExtra("DATA", a).putExtra("cbo", cbo));
                    finish();
                });
            } else {
                a.setId(op.getId());
                MyApp.getDatabase().operationDao().updateOperation(a);
                runOnUiThread(() -> {
                    startActivity(new Intent(OperationActivity.this , OperationsActivity.class));
                    finish();
                });
            }

        });
    }

    @Override
    public void onBackPressed() {
        if (current <= 0){
            super.onBackPressed();
        }

        if (isConflit){
            b.pager.setCurrentItem(current - 1);
        } else {
            b.pager.setCurrentItem(0);
        }
    }

    @Override
    public void onActivityResult(int requestCode, int resultCode, @Nullable Intent data) {
        super.onActivityResult(requestCode, resultCode, data);
        FormUtils.FilePickerResult(this, requestCode, resultCode, data);
    }

}