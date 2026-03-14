package com.lesadrax.registrationclient.ui.activity;

import static com.lesadrax.registrationclient.data.model.RoleEnum.RoleType.INFORMAL_GROUP;
import static com.lesadrax.registrationclient.data.model.RoleEnum.RoleType.PHYSICAL_PERSON;
import static com.lesadrax.registrationclient.data.model.RoleEnum.RoleType.PHYSICAL_PERSON2;
import static com.lesadrax.registrationclient.data.model.RoleEnum.RoleType.PRIVATE_LEGAL_ENTITY;
import static com.lesadrax.registrationclient.data.model.RoleEnum.RoleType.PUBLIC_LEGAL_ENTITY;

import android.content.Intent;
import android.os.AsyncTask;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.Fragment;
import androidx.viewpager2.widget.ViewPager2;

import com.lesadrax.registrationclient.MyApp;
import com.lesadrax.registrationclient.R;
import com.lesadrax.registrationclient.data.model.Actor;
import com.lesadrax.registrationclient.data.model.ActorModel;
import com.lesadrax.registrationclient.data.model.Checklist;
import com.lesadrax.registrationclient.data.model.Operation;
import com.lesadrax.registrationclient.data.network.ApiService;
import com.lesadrax.registrationclient.data.network.RetrofitClient;
import com.lesadrax.registrationclient.databinding.ActivityOperationBinding;
import com.lesadrax.registrationclient.from.FormPageAdapter;
import com.lesadrax.registrationclient.from.model.FormField;
import com.lesadrax.registrationclient.from.model.FormValue;
import com.lesadrax.registrationclient.from.utils.FormBackup;
import com.lesadrax.registrationclient.from.utils.FormFieldParser;
import com.lesadrax.registrationclient.from.utils.FormUtils;
import com.lesadrax.registrationclient.sessionManager.SessionManager;
import com.lesadrax.registrationclient.ui.SignatureActivity;

import org.json.JSONObject;

import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;

import okhttp3.ResponseBody;
import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class OperationActivity extends AppCompatActivity {

    private Operation op;

    List<FormPageAdapter.FormPageData> pageData = new ArrayList<>();
    private int current;
    private boolean isConflit;

    private ActivityOperationBinding b;

    Checklist cbo;
    int id = 0;
    String jsonString = "";
    List<ActorModel> receivedList;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        b = ActivityOperationBinding.inflate(getLayoutInflater());
        setContentView(b.getRoot());

        op = (Operation) getIntent().getSerializableExtra("DATA");
        cbo = (Checklist) getIntent().getSerializableExtra("cbo");
        id = getIntent().getIntExtra("ID", 0);
        receivedList = (List<ActorModel>) getIntent().getSerializableExtra("actor_list_key");


        b.back.setOnClickListener(v -> {
            onBackPressed();
        });

        if (id == 0){
            build(null);
        } else {
            b.title.setText("Modifier");
            loadData(id);
        }
    }

    private void loadData(long id) {

        String token = new SessionManager(this).getAccessToken();
        System.out.println(token);
        System.out.println("ID : "+id);
        ApiService apiService = RetrofitClient.getClient(token).create(ApiService.class);

        b.progressPan.setVisibility(View.VISIBLE);
        apiService.getOp(id)
                .enqueue(new Callback<ResponseBody>() {
                    @Override
                    public void onResponse(@NonNull Call<ResponseBody> call, @NonNull Response<ResponseBody> response) {
                        b.progressPan.setVisibility(View.GONE);
                        if (response.isSuccessful() && response.body() != null) {

                            try {
                                String jsonString = response.body().string();
                                Log.d("******end", "======> "+jsonString);
                                JSONObject jsonObject = new JSONObject(jsonString);

                                // Access "data" key
                                JSONObject dataObject = jsonObject.getJSONObject("data");
                                List<FormField> fields = new ArrayList<>();


                                List<FormField> f1 = FormFieldParser.parseFormFields(OperationActivity.this, R.raw.form_op_1);
                                List<FormField> f2 = FormFieldParser.parseFormFields(OperationActivity.this, R.raw.form_op_2);
                                List<FormField> f3 = FormFieldParser.parseFormFields(OperationActivity.this, R.raw.form_op_3);

                                fields.addAll(f1);
                                fields.addAll(f2);
                                fields.addAll(f3);

                                Map<String, FormValue> backupData = FormBackup.backup(dataObject, fields);


                                op = new Operation();
                                op.setFormValues(backupData);

                                Map<String, String> dynamics = new HashMap<>();
                                dynamics.put("prefecture", dataObject.getString("prefecture"));
                                dynamics.put("commune", dataObject.getString("commune"));
                                dynamics.put("canton", dataObject.getString("canton"));

                                build(dynamics);


                            } catch (Exception e){
                                Toast.makeText(OperationActivity.this, "Erreur", Toast.LENGTH_SHORT).show();
                                finish();
                                e.printStackTrace();
                            }

                        } else {
                            System.out.println("Erreur : " + response.code());
                            Toast.makeText(OperationActivity.this, "Erreur", Toast.LENGTH_SHORT).show();
                            finish();
                            try {
                                Log.d("*Error", "=====> INIT NOT RESPONSE "+response.errorBody().string());
                            } catch (IOException e) {
                                throw new RuntimeException(e);
                            }
                        }
                    }

                    @Override
                    public void onFailure(@NonNull Call<ResponseBody> call, @NonNull Throwable t) {
                        b.progressPan.setVisibility(View.GONE);
//                        t.printStackTrace();
                        Log.d("PPPPP", t.getMessage());
                        Toast.makeText(OperationActivity.this, "Network error", Toast.LENGTH_SHORT).show();
                        finish();
                    }
                });

    }

    private void build(Map<String, String> dynamics){

        Map<String, FormValue> d1 = null;
        Map<String, FormValue> d2 = null;
        Map<String, FormValue> d3 = null;
        if (op != null){
            d1 = FormFieldParser.trimData(FormFieldParser.parseFormFields(this, R.raw.form_op_1), op.getFormValues());
            d2 = FormFieldParser.trimData(FormFieldParser.parseFormFields(this, R.raw.form_op_2), op.getFormValues());
            d3 = FormFieldParser.trimData(FormFieldParser.parseFormFields(this, R.raw.form_op_3), op.getFormValues());
        }

        pageData.add(new FormPageAdapter.FormPageData(R.raw.form_op_1, d1, dynamics));
        pageData.add(new FormPageAdapter.FormPageData(R.raw.form_op_2, d2));
        pageData.add(new FormPageAdapter.FormPageData(R.raw.form_op_3, d3));

        FormPageAdapter sliderAdapter = new FormPageAdapter(this, pageData);
        b.pager.setAdapter(sliderAdapter);

        b.pager.registerOnPageChangeCallback(new ViewPager2.OnPageChangeCallback() {
            @Override
            public void onPageScrolled(int position, float positionOffset, int positionOffsetPixels) {
                super.onPageScrolled(position, positionOffset, positionOffsetPixels);
            }

            @Override
            public void onPageSelected(int position) {
                super.onPageSelected(position);
                current = position;
                Log.d("*****Page", "====> "+current);
                if(current == 0){
                    b.title.setText("Constatation");

                }
                else if(current > 0){
                    b.title.setText("Conflit");
                }

                if(current <2){
                    b.btn.setText("Suivant");
                }
                else{
                    b.btn.setText("Valider");
                }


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
                            if (result.get("hasConflict") != null) {
                                if (FormUtils.getInt(result.get("hasConflict").getValue()) == 0) {
                                    isConflit = false;
                                    b.pager.setCurrentItem(2);
                                    b.title.setText("Constatation");
                                } else {
                                    isConflit = true;
                                    b.title.setText("Conflit");
                                    b.pager.setCurrentItem(1);
                                }
                            } else {
                                b.title.setText("Constatation");
                                isConflit = false;
                                Toast.makeText(this, "Error", Toast.LENGTH_SHORT).show();
                            }
                        } else {
                            b.pager.setCurrentItem(current + 1);
                        }
                    } else {
                        if (id == 0) {
                            Map<String, FormValue> data = sliderAdapter.getFormData();
                            if (data != null) {
                                Log.d("OOOOOOO", data.toString());
                                save(data);
                            }
                        } else {
                            // TODO call api to update data
                            Log.d("*Enter", "=======> " );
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
                a.setChecklistBeforeOperation(cbo);
                a.setActors(receivedList);
                MyApp.getDatabase().operationDao().insertOperation(a);
                Log.d("*****Enter", "=======>Here ");
                runOnUiThread(() -> {
                    //startActivity(new Intent(OperationActivity.this , SignatureActivity.class).putExtra("before", "after").putExtra("DATA", a).putExtra("cbo", cbo));
                    startActivity(new Intent(OperationActivity.this , OperationsActivity.class));
                    finish();
                });
            } else {
                a.setId(op.getId());
                a.setChecklistBeforeOperation(op.getChecklistBeforeOperation());
                a.setChecklistAfterOperation(op.getChecklistAfterOperation());
                MyApp.getDatabase().operationDao().updateOperation(a);
                runOnUiThread(() -> {
                    startActivity(new Intent(OperationActivity.this , OperationsActivity.class));
                    finishAffinity();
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