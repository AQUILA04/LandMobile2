package com.lesadrax.registrationclient.ui.activity;

import static com.lesadrax.registrationclient.from.utils.FormIntents.TEXT_PICKER_REQUEST;

import android.content.Intent;
import android.os.AsyncTask;
import android.os.Bundle;
import android.view.View;
import android.widget.ArrayAdapter;

import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;

import com.lesadrax.registrationclient.MyApp;
import com.lesadrax.registrationclient.R;
import com.lesadrax.registrationclient.data.model.Actor;
import com.lesadrax.registrationclient.data.model.RoleEnum;
import com.lesadrax.registrationclient.databinding.ActivityAddActorBinding;
import com.lesadrax.registrationclient.from.FormView;
import com.lesadrax.registrationclient.from.model.FormField;
import com.lesadrax.registrationclient.from.model.FormValue;
import com.lesadrax.registrationclient.from.ui.MyCustomPickerField;
import com.lesadrax.registrationclient.from.utils.FormDataUtils;
import com.lesadrax.registrationclient.from.utils.FormUtils;
import com.lesadrax.registrationclient.ui.FingerActivity;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class AddActorActivity extends AppCompatActivity {

    private Actor actor;
    private List<RoleEnum> roles = new ArrayList<>();

    private ActivityAddActorBinding b;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        b = ActivityAddActorBinding.inflate(getLayoutInflater());
        setContentView(b.getRoot());

        actor = (Actor) getIntent().getSerializableExtra("ACTOR");

        b.formPp.setRes(R.raw.form_actor_pp);
        b.formPp2.setRes(R.raw.form_actor_pp2);
        b.formPrivate.setRes(R.raw.form_actor_pm_private);
        b.formPublic.setRes(R.raw.form_actor_pm_public);
        b.formGi.setRes(R.raw.form_actor_gi);

        b.formPp.build();
        b.formPp2.build();
        b.formPrivate.build();
        b.formPublic.build();
        b.formGi.build();

        buildRoleSpinner();

        if (actor != null){
            FormValue role = FormDataUtils.getFormValue(actor.getFormValues(), "role");
            FormValue roleType = FormDataUtils.getFormValue(actor.getFormValues(), "roleType");

            if (roleType != null) {
                Object name = roleType.getValue();
                if (name.equals(RoleEnum.RoleType.PHYSICAL_PERSON.name())){
                    b.formPp.buildField(actor.getFormValues());
                    b.formPp.setVisibility(View.VISIBLE);
                } else if (name.equals(RoleEnum.RoleType.PRIVATE_LEGAL_ENTITY.name())){ /// PP Moral Privé
                    b.formPrivate.buildField(actor.getFormValues());
                    b.formPrivate.setVisibility(View.VISIBLE);
                } else if (name.equals(RoleEnum.RoleType.PUBLIC_LEGAL_ENTITY.name())){ /// PP Moral Public
                    b.formPublic.buildField(actor.getFormValues());
                    b.formPublic.setVisibility(View.VISIBLE);
                } else if (name.equals(RoleEnum.RoleType.INFORMAL_GROUP.name())){ /// Groupe Inf
                    b.formGi.buildField(actor.getFormValues());
                    b.formGi.setVisibility(View.VISIBLE);
                } else if (name.equals(RoleEnum.RoleType.PHYSICAL_PERSON2.name())){ /// Agent
                    b.formPp2.buildField(actor.getFormValues());
                    b.formPp2.setVisibility(View.VISIBLE);
                }

                for (RoleEnum o : roles){
                    if (o.name().equals(role.getValue()))
                        selectedRoleItem = o;
                }

                b.roleEt.setText(role.getDisplay(), false);
            }
        }

        b.back.setOnClickListener(v -> {
            onBackPressed();
        });
        b.btn.setOnClickListener(v -> {

            b.roleHint.setErrorEnabled(false);
            if (selectedRoleItem == null){
                b.roleHint.setError(getString(R.string.champ_requis));
                return;
            }

            Map<String, FormValue> data = null;


            if (selectedRoleItem.getType() == RoleEnum.RoleType.PHYSICAL_PERSON){
                data = b.formPp.getFormData();
            } else if (selectedRoleItem.getType() == RoleEnum.RoleType.PRIVATE_LEGAL_ENTITY){ /// PP Moral Privé
                data = b.formPrivate.getFormData();
            } else if (selectedRoleItem.getType() == RoleEnum.RoleType.PUBLIC_LEGAL_ENTITY){ /// PP Moral Public
                data = b.formPublic.getFormData();
            } else if (selectedRoleItem.getType() == RoleEnum.RoleType.INFORMAL_GROUP){ /// Groupe Inf
                data = b.formGi.getFormData();
            } else if (selectedRoleItem.getType() == RoleEnum.RoleType.PHYSICAL_PERSON2){ /// Agent
                data = b.formPp2.getFormData();
            }

            if (data != null) {
                save(data);
            }
        });


        settingPicker(b.formGi,"identifiantUniqueRepresentant1");
        settingPicker(b.formGi,"identifiantUniqueRepresentant2");
        settingPicker(b.formGi,"identifiantUniqueRepresentant3");
        settingPicker(b.formPrivate,"numeroIdentifiantUniqueRepresentant");
    }


    private void save(Map<String, FormValue> data){
        AsyncTask.execute(() -> {

            Actor a = new Actor();

            a.setRole(selectedRoleItem.getTag());

            if ((selectedRoleItem.getType() == RoleEnum.RoleType.PHYSICAL_PERSON)
                    || (selectedRoleItem.getType() == RoleEnum.RoleType.PHYSICAL_PERSON2)){
                a.setPerson(true);
                if (data.get("lastname") != null && data.get("firstname") != null) {
                    a.setName(data.get("lastname").getDisplay()
                            +" "+
                            data.get("firstname").getDisplay());
                }
            }

            data.put("role", new FormValue(selectedRoleItem.name(),selectedRoleItem.getTag(),selectedRoleItem.name(), "string"));
            data.put("roleType", new FormValue(selectedRoleItem.getType().name(),selectedRoleItem.getType().name(), selectedRoleItem.getType().name(), "string"));
            if(actor != null && actor.getFormValues().get("fingerFirstName") != null){
                data.put("fingerFirstName", actor.getFormValues().get("fingerFirstName"));
                data.put("fingerSecondName", actor.getFormValues().get("fingerSecondName"));
                data.put("fingerThirdName", actor.getFormValues().get("fingerThirdName"));
                data.put("fingerThirdImage", actor.getFormValues().get("fingerThirdImage"));
                data.put("fingerFirstImage", actor.getFormValues().get("fingerFirstImage"));
                data.put("fingerSecondImage", actor.getFormValues().get("fingerSecondImage"));
            }

            a.setFormValues(data);
            if(actor != null){
                a.setId(actor.getId());
                a.setTag(actor.getTag());
            }
            else{
                String nui = "LAND-"+System.currentTimeMillis();
                a.setTag(nui);
                data.put("nui", new FormValue(nui,nui,nui, "string"));
            }
           /*
            if (actor == null){
                String nui = "LAND-"+System.currentTimeMillis();
                a.setTag(nui);
                data.put("nui", new FormValue(nui,nui,nui));
                a.setFormValues(data);
                MyApp.getDatabase().actorDao().insertActor(a);
                // CALL YOUR ACTIVITY,
            } else {
                a.setId(actor.getId());
                a.setFormValues(data);
                MyApp.getDatabase().actorDao().updateActor(a);
            }
            */

            startActivity(new Intent(this, FingerActivity.class).putExtra("ACTOR", a));
            //finish();
        });
    }

    private RoleEnum selectedRoleItem;
    private void buildRoleSpinner(){

        roles.addAll(Arrays.asList(RoleEnum.values()));

        ArrayAdapter<String> adapter = new ArrayAdapter<>(this, R.layout.spinner_item, roles.stream()
                .map(RoleEnum::getTag)
                .collect(Collectors.toList()));

        b.roleEt.setAdapter(adapter);
        adapter.notifyDataSetChanged();


        b.roleEt.setOnItemClickListener((parent, view1, position, id) -> {

                String selection = (String) parent.getItemAtPosition(position);

                for (int i = 0; i < roles.size(); i++) {

                    if (roles.get(i).getTag().equals(selection)) {

                        selectedRoleItem = roles.get(i);

                        hideForms();
                        if (selectedRoleItem.getType() == RoleEnum.RoleType.PHYSICAL_PERSON){
                            b.formPp.setVisibility(View.VISIBLE);
                        } else if (selectedRoleItem.getType() == RoleEnum.RoleType.PRIVATE_LEGAL_ENTITY){ /// PP Moral Privé
                            b.formPrivate.setVisibility(View.VISIBLE);
                        } else if (selectedRoleItem.getType() == RoleEnum.RoleType.PUBLIC_LEGAL_ENTITY){ /// PP Moral Public
                            b.formPublic.setVisibility(View.VISIBLE);
                        } else if (selectedRoleItem.getType() == RoleEnum.RoleType.INFORMAL_GROUP){ /// Groupe Inf
                            b.formGi.setVisibility(View.VISIBLE);
                        } else if (selectedRoleItem.getType() == RoleEnum.RoleType.PHYSICAL_PERSON2){ /// Actor
                            b.formPp2.setVisibility(View.VISIBLE);
                        }

                        break;
                    }
                }

        });

    }

    private void hideForms(){
        b.formPp.setVisibility(View.GONE);
        b.formPp2.setVisibility(View.GONE);
        b.formPrivate.setVisibility(View.GONE);
        b.formPublic.setVisibility(View.GONE);
        b.formGi.setVisibility(View.GONE);
    }

    private void settingPicker(FormView formView, String tag){
        MyCustomPickerField pickerField = formView.finCustomPickerField(tag);
        if (pickerField != null) {
            pickerField.setOnRequestPickListener(() -> {
                Intent intent = new Intent(this, ActorPickerActivity.class);
                intent.putExtra("fieldId", tag);
                startActivityForResult(intent, TEXT_PICKER_REQUEST);
            });
        }
    }

    @Override
    public void onActivityResult(int requestCode, int resultCode, @Nullable Intent data) {
        super.onActivityResult(requestCode, resultCode, data);
        FormUtils.FilePickerResult(this, requestCode, resultCode, data);
    }

}