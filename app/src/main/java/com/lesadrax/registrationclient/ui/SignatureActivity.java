package com.lesadrax.registrationclient.ui;

import android.app.AlertDialog;
import android.app.ProgressDialog;
import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.PopupWindow;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.google.android.material.textview.MaterialTextView;
import com.lesadrax.registrationclient.R;
import com.lesadrax.registrationclient.data.model.Actor;
import com.lesadrax.registrationclient.databinding.FormCheckListBinding;
import com.lesadrax.registrationclient.from.model.FormValue;
import com.lesadrax.registrationclient.from.utils.FingerManager;
import com.lesadrax.registrationclient.databinding.FormCheckListBinding;
import com.lesadrax.registrationclient.ui.activity.OperationActivity;
import com.lesadrax.registrationclient.ui.adapter.RolesAdapter;
import com.lesadrax.registrationclient.ui.adapter.SquareAdapter;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.Objects;

public class SignatureActivity extends AppCompatActivity  implements RolesAdapter.OnRoleDeleteListener{

    ArrayList<String> roles;
    ArrayList<String> fingerNames;
    RolesAdapter rolesAdapter;
    private FormCheckListBinding b;
    Boolean[] validated;
    List<Boolean> validateActors;
    int pos = -1;
    FingerManager fingerManager;
    Actor actor;
    Map<String, FormValue> data;
    SquareAdapter adapter;
    List<Integer> items;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        b = FormCheckListBinding.inflate(getLayoutInflater());
        setContentView(b.getRoot());
        //

        b.addRole.setOnClickListener(v->{
            showAddRolePopup();
        });
        if(getIntent().getStringExtra("before") != null && Objects.equals(getIntent().getStringExtra("before"), "before")){
            b.title.setText("CheckList avant Opérations");
        }
        else{
            b.title.setText("CheckList après Opération");
        }
        roles = new ArrayList<>();
        fingerNames = new ArrayList<>();
        //
        fingerManager = new FingerManager(this);
        //

        //
        roles.add("Maire/représentant");
        roles.add("Chef traditionnel / Coutumier");
        roles.add("Notable du lieu");
        roles.add("Géomètre de la mairie");
        roles.add("Propriétaire/ Mandataire");
        roles.add("Limitrophe Nord");
        roles.add("Limitrophe Sud");
        roles.add("Limitrophe Est");
        roles.add("Limitrophe Ouest");
        roles.add("Tiers Intéressé");
        //
        GridLayoutManager layoutManager = new GridLayoutManager(this, 3);
        b.actorsValidate.setLayoutManager(layoutManager);

        // Créer une liste de données
        items = new ArrayList<>();
        validateActors = new ArrayList<>();
        for (int i = 0; i < roles.size(); i++) {
            items.add(i + 1); // Index + 1
            validateActors.add(false);
        }

        // Configurer l'adaptateur
        adapter = new SquareAdapter(this, items);
        b.actorsValidate.setAdapter(adapter);
        adapter.notifyDataSetChanged();
        //
        fingerNames.add("Pouce Gauche");
        fingerNames.add("Index Gauche");
        fingerNames.add("Majeur Gauche");
        fingerNames.add("Annulaire Gauche");
        fingerNames.add("Auriculaire Gauche");
        fingerNames.add("Pouce Droit");
        fingerNames.add("Index Droit");
        fingerNames.add("Majeur Droit");
        fingerNames.add("Annulaire Droit");
        fingerNames.add("Auriculaire Droit");
        //
        ArrayAdapter<String> roleAdapter = new ArrayAdapter<>(this, R.layout.spinner_item, roles);
        ArrayAdapter<String> fingerAdapter = new ArrayAdapter<>(this, R.layout.spinner_item, fingerNames);
        b.roleList.setAdapter(roleAdapter);
        validated = new Boolean[10];
        b.handList.setAdapter(fingerAdapter);
        Arrays.fill(validated, false);

        b.roleList.setOnItemClickListener((parent, view, position, id) -> {
            pos = position;
            Log.d("******PoZI", pos+" "+position);
            b.fingerImage.setImageResource(R.drawable.fg_icon);
        });

        validateCheckList();

    }

    private void validateCheckList(){
        //
        b.btn.setOnClickListener(v->{
            Log.d("****validate", "====> "+validated[9]);
             for(int i = 0; i<validated.length; i++) {
                 if (!validateActors.get(i)) {
                     Toast.makeText(this, "Toutes les personnes doivent être validées.", Toast.LENGTH_SHORT).show();
                     return;
                 }
             }

            if(getIntent().getStringExtra("before") != null && Objects.equals(getIntent().getStringExtra("before"), "before")){
                startActivity(new Intent(this, OperationActivity.class).putExtra("before", "before"));
                finish();
            }
            else{
                finish();
            }

        });

        b.scan.setOnClickListener(v->{
            if(b.roleList.getText().toString().trim().isEmpty() || b.uin.getText().toString().trim().isEmpty() || b.handList.getText().toString().trim().isEmpty()){
                Toast.makeText(this, "Le Rôle et le NIU sont obligatoires", Toast.LENGTH_SHORT);
            }
            else{
                b.fingerImage.setImageResource(R.drawable.scanned_image_finger);
            }
        });

        b.validate.setOnClickListener(v->{
            if(pos >= 0){
                adapter.updatePosition(pos);
                validateActors.set(pos, true);
                ProgressDialog progressDialog = new ProgressDialog(this);
                progressDialog.setMessage("Chargement en cours...");
                progressDialog.setCancelable(false); // Ne pas pouvoir l'annuler
                progressDialog.show();

                // Simulation d'une tâche de 10 secondes
                new Handler().postDelayed(() -> {
                    progressDialog.dismiss(); // Fermer le ProgressDialog
                    showPopup(); // Afficher le popup
                }, 3000); // 10 sec
            }

        });
    }


    private void showPopup() {
        // Construire le layout personnalisé
        LinearLayout layout = new LinearLayout(this);
        layout.setOrientation(LinearLayout.VERTICAL);
        layout.setPadding(50, 50, 50, 50);

        // TextView pour le Nom
        MaterialTextView nomTextView = new MaterialTextView(this);
        nomTextView.setText("Nom: DUPONT");
        nomTextView.setTextSize(18);
        layout.addView(nomTextView);

        // TextView pour le Prénom
        MaterialTextView prenomTextView = new MaterialTextView(this);
        prenomTextView.setText("Prénom: JOE");
        prenomTextView.setTextSize(18);
        layout.addView(prenomTextView);

        // Bouton OK
        Button okButton = new Button(this);
        okButton.setText("OK");
        layout.addView(okButton);

        // Créer une AlertDialog
        AlertDialog.Builder builder = new AlertDialog.Builder(this);
        builder.setTitle("Information")
                .setView(layout)
                .setCancelable(false); // Ne pas permettre d'annuler avec le bouton retour

        AlertDialog dialog = builder.create();

        // Action sur le bouton OK
        okButton.setOnClickListener(view -> dialog.dismiss());

        dialog.show();


    }


    public void validateItem(int pos){

        switch (pos){
            case 0:
                b.square1.setBackgroundResource(R.drawable.square_border_green);
                validated[0] = true;
                break;
            case 1:
                b.square2.setBackgroundResource(R.drawable.square_border_green);
                validated[1] = true;
                break;
            case 2:
                b.square3.setBackgroundResource(R.drawable.square_border_green);
                validated[2] = true;
                break;
            case 3:
                b.square4.setBackgroundResource(R.drawable.square_border_green);
                validated[3] = true;
                break;
            case 4:
                b.square5.setBackgroundResource(R.drawable.square_border_green);
                validated[4] = true;
                break;
            case 5:
                b.square6.setBackgroundResource(R.drawable.square_border_green);
                validated[5] = true;
                break;
            case 6:
                b.square7.setBackgroundResource(R.drawable.square_border_green);
                validated[6] = true;
                break;
            case 7:
                b.square8.setBackgroundResource(R.drawable.square_border_green);
                validated[7] = true;
                break;
            case 8:
                b.square9.setBackgroundResource(R.drawable.square_border_green);
                validated[8] = true;
                break;
            case 9:
                b.square10.setBackgroundResource(R.drawable.square_border_green);
                validated[9] = true;
                break;
        }

    }

    private void showAddRolePopup() {
        // Inflate le layout du popup
        View popupView = LayoutInflater.from(this).inflate(R.layout.popup, null);

        // Initialisation des composants du popup
        ImageView ivClose = popupView.findViewById(R.id.iv_close);
        RecyclerView rvRoles = popupView.findViewById(R.id.rv_roles);
        EditText etNewRole = popupView.findViewById(R.id.et_new_role);
        Button btnSaveRole = popupView.findViewById(R.id.btn_save_role);

        // Configuration de la RecyclerView
        rolesAdapter = new RolesAdapter(roles, this);
        rvRoles.setLayoutManager(new LinearLayoutManager(this));
        rvRoles.setAdapter(rolesAdapter);

        // Création et affichage du PopupWindow
        final PopupWindow popupWindow = new PopupWindow(popupView,
                RecyclerView.LayoutParams.MATCH_PARENT,
                RecyclerView.LayoutParams.WRAP_CONTENT,
                true);
        popupWindow.showAtLocation(b.addRole, android.view.Gravity.CENTER, 0, 0);

        // Action pour fermer le popup
        ivClose.setOnClickListener(v -> popupWindow.dismiss());

        // Action pour ajouter un nouveau rôle
        btnSaveRole.setOnClickListener(v -> {
            String newRole = etNewRole.getText().toString().trim();
            if (!newRole.isEmpty()) {
                roles.add(newRole);
                rolesAdapter.notifyDataSetChanged();
                etNewRole.setText("");
                items.add(roles.size());
                adapter.notifyDataSetChanged();
                Toast.makeText(this, "Rôle ajouté avec succès!", Toast.LENGTH_SHORT).show();
            } else {
                Toast.makeText(this, "Veuillez entrer un rôle.", Toast.LENGTH_SHORT).show();
            }
        });
    }

    @Override
    public void onDeleteRole(int position) {
        // Supprimer l'élément de la liste
        roles.remove(position);

        // Notifier l'adaptateur de la suppression
        rolesAdapter.notifyItemRemoved(position);
        rolesAdapter.notifyItemRangeChanged(position, roles.size());
        roles.size();
        items.remove(roles.size());
        validateActors.remove(position);
        adapter.notifyDataSetChanged();
    }

}