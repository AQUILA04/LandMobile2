package com.lesadrax.registrationclient.ui.activity;

import android.app.ProgressDialog;
import android.os.Bundle;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.gkemon.XMLtoPDF.PdfGenerator;
import com.gkemon.XMLtoPDF.PdfGeneratorListener;
import com.gkemon.XMLtoPDF.model.FailureResponse;
import com.gkemon.XMLtoPDF.model.SuccessResponse;
import com.google.gson.Gson;
import com.lesadrax.registrationclient.R;
import com.lesadrax.registrationclient.data.model.ActorModel;
import com.lesadrax.registrationclient.data.model.ActorType;
import com.lesadrax.registrationclient.data.model.Role;
import com.lesadrax.registrationclient.data.model.UinDetailResponse;
import com.lesadrax.registrationclient.data.model.Operation;
import com.lesadrax.registrationclient.data.model.OperationDetail;
import com.lesadrax.registrationclient.data.model.UinDetailRequest;
import com.lesadrax.registrationclient.data.network.ApiService;
import com.lesadrax.registrationclient.data.network.RetrofitClient;
import com.lesadrax.registrationclient.databinding.ActivityPvactivityBinding;

import com.lesadrax.registrationclient.sessionManager.SessionManager;
import com.lesadrax.registrationclient.ui.adapter.ActorInPVAdapter;

import org.json.JSONObject;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.List;

import okhttp3.ResponseBody;
import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class VerbalProcessActivity extends AppCompatActivity {

    ActivityPvactivityBinding b;
    private String area = "", prefecture = "", canton = "", commune = "", village = "", place ="", pointAttention = "";
    private PdfGenerator.XmlToPDFLifecycleObserver xmlToPDFLifecycleObserver;
    Operation op;

    List<String> uin;

    List<ActorModel> checklistActors;

    OperationDetail operationDetail;

    ProgressDialog progressDialog;

    int ID = 0;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        b = ActivityPvactivityBinding.inflate(getLayoutInflater());
        setContentView(b.getRoot());

        progressDialog = new ProgressDialog(this);
        xmlToPDFLifecycleObserver = new PdfGenerator.XmlToPDFLifecycleObserver(this);
        getLifecycle().addObserver(xmlToPDFLifecycleObserver);


        ID = getIntent().getIntExtra("ID", 0);
        //
        uin = new ArrayList<>();
        checklistActors = new ArrayList<>();
        getDetail();
        //
        b.back.setOnClickListener(v->{
             onBackPressed();
        });
        b.print.setOnClickListener(v->{
            generatePDF();
        });
    }

    public void generatePDF(){
        LayoutInflater vi = (LayoutInflater) VerbalProcessActivity.this.getSystemService(VerbalProcessActivity.this.LAYOUT_INFLATER_SERVICE);
        View v = vi.inflate(R.layout.print_pv, null);
        TextView region, prefectureP,  communeP, cantonP, villageP, pointAttentionP, topoAndSocial, maireAndSocial, owner, limitrophe, owner2, emailAddress, quality;
        RecyclerView actorsRecycler;
        region = (TextView) v.findViewById(R.id.region);
        region.setText("REGION DE "+operationDetail.getRegion());
        /**/
        prefectureP = (TextView)v.findViewById(R.id.prefecture);
        prefectureP.setText("PREFECTURE DE "+operationDetail.getPrefecture());
        communeP = v.findViewById(R.id.commune);
        communeP.setText("COMMUNE DE "+operationDetail.getCommune());
        cantonP = v.findViewById(R.id.canton);
        cantonP.setText("CANTON  "+operationDetail.getCanton());
        villageP = v.findViewById(R.id.village);
        villageP.setText("VILLAGE "+operationDetail.getLocality());
        pointAttentionP = v.findViewById(R.id.point_attention);
        pointAttentionP.setText(operationDetail.getConflict().getPointOfAttention());
        actorsRecycler = v.findViewById(R.id.actors_recycler);
        topoAndSocial = v.findViewById(R.id.topo_and_social);
        maireAndSocial = v.findViewById(R.id.maire_and_social);
        owner = v.findViewById(R.id.proprietaire);
        owner2 = v.findViewById(R.id.proprietaire_2);
        limitrophe = v.findViewById(R.id.limitrophe);
        emailAddress = v.findViewById(R.id.email_address);
        quality = v.findViewById(R.id.quality);

        Calendar c = Calendar.getInstance();
        ActorModel topographe = getSpecificActor(uin.get(5));
        ActorModel socialLand = getSpecificActor(uin.get(7));
        ActorModel proprietaire = getSpecificActor(uin.get(3));
        ActorModel limitropheN = getSpecificActor(uin.get(8));
        ActorModel limitropheS = getSpecificActor(uin.get(9));
        ActorModel limitropheE = getSpecificActor(uin.get(10));
        ActorModel limitropheO = getSpecificActor(uin.get(11));
        String identificationNumber = "", identificationType = "", email = "", address = "", phoneNumber = "";
        if(proprietaire.getIdentificationDocNumber() != null){
            identificationNumber = proprietaire.getIdentificationDocNumber();
            identificationType = proprietaire.getIdentificationDocType();
        }
        else{
            identificationNumber = "-----";
            identificationType = "-----";
        }

        if(proprietaire.getPrimaryPhone() != null)
            phoneNumber = proprietaire.getPrimaryPhone();
        else if(proprietaire.getContact() != null)
            phoneNumber = proprietaire.getContact();
        else
            phoneNumber = "-------";

        if(proprietaire.getAddress() != null)
            address = proprietaire.getAddress();
        else
            address = "-----";

        if(proprietaire.getEmail() != null)
            email = proprietaire.getEmail();
        else
            email = "-----";

        int month = c.get(Calendar.MONTH) +1;

        //
        emailAddress.setText("Demeurant à : "+address+"; tél : "+phoneNumber+"; Email : "+email);

        topoAndSocial.setText("L’an "+ c.get(Calendar.YEAR)+" et le "+c.get(Calendar.DAY_OF_MONTH)+"/"+c.get(Calendar.MONTH)+1+" , nous soussignés, M. / Mme "+topographe.getName()+" "+topographe.getFirstname());
        maireAndSocial.setText("Technicien.ne topographe et M. / Mme " +socialLand.getName()+" "+socialLand.getFirstname()+" Agent socio foncier, commissionnés par la mairie de "+operationDetail.getCommune());
        owner.setText("Attendu M. / Mme "+proprietaire.getName()+" "+proprietaire.getFirstname()+" et ses limitrophes : les intéressés ayant été dûment prévenus de l’heure et du jour des opérations de cartographie, d’abornement des limites, de constatation et d’enregistrement des droits fonciers de sa parcelle.");
        owner2.setText("M. / Mme "+proprietaire.getName()+""+proprietaire.getFirstname()+"Document d’identification N° "+proprietaire.getIdentificationDocNumber()+" type: "+proprietaire.getIdentificationDocType());
        limitrophe.setText("Après avoir reconnu les limites et la consistance générale de la parcelle qui est un terrain de forme "+operationDetail.getLandForm()+", limité au Nord par "+limitropheN.getLastname()+" "+limitropheN.getFirstname()+"; au Sud par "+limitropheS.getLastname()+" "+limitropheS.getFirstname()+"; à l’Est par "+limitropheE.getLastname()+" "+limitropheE.getFirstname()+"; et à l’Ouest par "+limitropheO.getLastname()+" "+limitropheO.getFirstname()+" avec une superficie de "+operationDetail.getSurface()+" mètres carrés");
        quality.setText("Qualité du déclarant : "+ Role.getRoleNameByCode(proprietaire.getRole()));
        LinearLayoutManager lm = new LinearLayoutManager(VerbalProcessActivity.this);
        actorsRecycler.setLayoutManager(lm);

        ActorInPVAdapter adapter = new ActorInPVAdapter(checklistActors, true);
        actorsRecycler.setAdapter(adapter);
        adapter.notifyDataSetChanged();

        PdfGenerator.getBuilder()
                .setContext(VerbalProcessActivity.this)
                .fromViewSource()
                .fromView(v)
                .setFileName("test")
                .setFolderNameOrPath("CardForder")
                .savePDFSharedStorage(xmlToPDFLifecycleObserver)
                .actionAfterPDFGeneration(PdfGenerator.ActionAfterPDFGeneration.OPEN)
                .build(new PdfGeneratorListener() {
                    @Override
                    public void onFailure(FailureResponse failureResponse) {
                        super.onFailure(failureResponse);
                        Log.d("*L1", "====> "+failureResponse.getErrorMessage());
                    }

                    @Override
                    public void showLog(String log) {
                        super.showLog(log);
                        Log.d("*L2", "====> "+log);

                    }

                    @Override
                    public void onStartPDFGeneration() {

                    }

                    @Override
                    public void onFinishPDFGeneration() {


                    }

                    @Override
                    public void onSuccess(SuccessResponse response) {
                        super.onSuccess(response);
                        Log.d("****Succes", "====> "+response.getPath());
                    }
                });
    }


    public void getDetail(){
        progressDialog.setMessage("Chargement des données...");
        progressDialog.setCancelable(false); // Ne pas pouvoir l'annuler
        progressDialog.show();
        String token = new SessionManager(this).getAccessToken();
        Log.d("****Token", "=====> "+token);
        System.out.println(token);
        System.out.println("ID : "+ID);
        ApiService apiService = RetrofitClient.getClient(token).create(ApiService.class);

        b.progressPan.setVisibility(View.VISIBLE);
        apiService.getOp(ID)
                .enqueue(new Callback<ResponseBody>() {
                    @Override
                    public void onResponse(@NonNull Call<ResponseBody> call, @NonNull Response<ResponseBody> response) {

                        if (response.isSuccessful() && response.body() != null) {

                            try {
                                String jsonString = response.body().string();
                                JSONObject jsonObject = new JSONObject(jsonString);

                                // Access "data" key
                                JSONObject dataObject = jsonObject.getJSONObject("data");

                                Gson gson = new Gson();
                                operationDetail = gson.fromJson(dataObject.toString(), OperationDetail.class);

                                Log.d("****Mode", "=======> "+operationDetail.getNup());
                                uin.add(operationDetail.getFirstCheckListOperation().getMayorUIN());
                                uin.add(operationDetail.getFirstCheckListOperation().getTraditionalChiefUIN());
                                uin.add(operationDetail.getFirstCheckListOperation().getNotableUIN());
                                uin.add(operationDetail.getFirstCheckListOperation().getOwnerUIN());
                                uin.add(operationDetail.getFirstCheckListOperation().getGeometerUIN());
                                uin.add(operationDetail.getFirstCheckListOperation().getTopographerUIN());
                                uin.add(operationDetail.getFirstCheckListOperation().getSocialLandAgentUIN());
                                uin.add(operationDetail.getFirstCheckListOperation().getInterestedThirdPartyUIN());
                                for(int i = 0; i< operationDetail.getFirstCheckListOperation().getBorderingList().size(); i++){
                                    uin.add(operationDetail.getFirstCheckListOperation().getBorderingList().get(i).getUin());
                                }
                                Log.d("******", "====> "+uin.size());

                                apiService.uinDetailInfo(new UinDetailRequest(uin)).enqueue(new Callback<UinDetailResponse>() {
                                    @Override
                                    public void onResponse(Call<UinDetailResponse> call, Response<UinDetailResponse> response) {

                                        if(response.isSuccessful() && response.body() != null){

                                             checklistActors = response.body().getData();
                                             Log.d("*****R", "=====> "+response.body().toString());

                                             buildPV(operationDetail);
                                        }
                                    }

                                    @Override
                                    public void onFailure(Call<UinDetailResponse> call, Throwable t) {

                                        runOnUiThread(() -> {
                                            progressDialog.dismiss();
                                            Toast.makeText(VerbalProcessActivity.this, t.getMessage(), Toast.LENGTH_SHORT).show();
                                        });
                                    }
                                });
                                //b.progressPan.setVisibility(View.GONE);

                            } catch (Exception e){
                                Toast.makeText(VerbalProcessActivity.this, "Erreur", Toast.LENGTH_SHORT).show();
                                finish();
                                e.printStackTrace();
                            }

                        } else {
                            System.out.println("Erreur : " + response.code());
                            Toast.makeText(VerbalProcessActivity.this, "Erreur Dans la réception des données", Toast.LENGTH_SHORT).show();
                            finish();
                            try {
                                Log.d("*****Error", "=====> INIT NOT RESPONSE "+response.errorBody().string());
                            } catch (IOException e) {
                                throw new RuntimeException(e);
                            }
                        }
                    }

                    @Override
                    public void onFailure(@NonNull Call<ResponseBody> call, @NonNull Throwable t) {
                        progressDialog.dismiss();
//                      t.printStackTrace();
                        Log.d("PPPPP", t.getMessage());
                        Toast.makeText(VerbalProcessActivity.this, "Network error", Toast.LENGTH_SHORT).show();
                        finish();
                    }
                });

    }

    public void buildPV(OperationDetail operationDetail){
        Calendar c = Calendar.getInstance();
        ActorModel topographe = getSpecificActor(uin.get(5));
        ActorModel socialLand = getSpecificActor(uin.get(7));
        ActorModel proprietaire = getSpecificActor(uin.get(3));
        ActorModel limitropheN = getSpecificActor(uin.get(8));
        ActorModel limitropheS = getSpecificActor(uin.get(9));
        ActorModel limitropheE = getSpecificActor(uin.get(10));
        ActorModel limitropheO = getSpecificActor(uin.get(11));
        String identificationNumber = "", identificationType = "", email = "", address = "", phoneNumber = "";
        if(proprietaire.getIdentificationDocNumber() != null){
            identificationNumber = proprietaire.getIdentificationDocNumber();
            identificationType = proprietaire.getIdentificationDocType();
        }
        else{
            identificationNumber = "-----";
            identificationType = "-----";
        }

        if(proprietaire.getContact() != null)
            phoneNumber = proprietaire.getContact();
        else
            phoneNumber = "-----";

        if(proprietaire.getAddress() != null)
            address = proprietaire.getAddress();
        else
            address = "-----";

        if(proprietaire.getEmail() != null)
            email = proprietaire.getEmail();
        else
            email = "-----";

        int month = c.get(Calendar.MONTH) +1;

        //
        b.printPv.region.setText("REGION DE "+operationDetail.getRegion());
        b.printPv.prefecture.setText("PREFECTURE DE "+operationDetail.getPrefecture());
        b.printPv.commune.setText("COMMUNE DE "+operationDetail.getCommune());
        b.printPv.canton.setText("Canton "+operationDetail.getCanton());
        b.printPv.village.setText("Village "+operationDetail.getLocality());
        b.printPv.pointAttention.setText(operationDetail.getConflict().getPointOfAttention());
        b.printPv.topoAndSocial.setText("L’an "+ c.get(Calendar.YEAR)+" et le "+c.get(Calendar.DAY_OF_MONTH)+"/"+month+" , nous soussignés, M. / Mme "+topographe.getName()+" "+topographe.getFirstname());
        b.printPv.maireAndSocial.setText("Technicien.ne topographe et M. / Mme " +socialLand.getName()+" "+socialLand.getFirstname()+" Agent socio foncier, commissionnés par la mairie de "+operationDetail.getCommune());
        b.printPv.proprietaire.setText("Attendu M. / Mme "+proprietaire.getName()+" "+proprietaire.getFirstname()+" et ses limitrophes : les intéressés ayant été dûment prévenus de l’heure et du jour des opérations de cartographie, d’abornement des limites, de constatation et d’enregistrement des droits fonciers de sa parcelle.");
        b.printPv.proprietaire2.setText("M. / Mme "+proprietaire.getName()+""+proprietaire.getFirstname()+" Document d’identification N° "+identificationNumber+" type: "+identificationType);
        b.printPv.limitrophe.setText("Après avoir reconnu les limites et la consistance générale de la parcelle qui est un terrain de forme "+operationDetail.getLandForm()+", limité au Nord par "+limitropheN.getLastname()+" "+limitropheN.getFirstname()+"; au Sud par "+limitropheS.getLastname()+" "+limitropheS.getFirstname()+"; à l’Est par "+limitropheE.getLastname()+" "+limitropheE.getFirstname()+"; et à l’Ouest par "+limitropheO.getLastname()+" "+limitropheO.getFirstname()+" avec une superficie de "+operationDetail.getSurface()+" mètres carré");
        b.printPv.emailAddress.setText("Demeurant à : "+address+"; tél : "+phoneNumber+"; Email : "+email);
        b.printPv.quality.setText("Qualité du déclarant : "+ Role.getRoleNameByCode(proprietaire.getRole()));
        LinearLayoutManager lm = new LinearLayoutManager(VerbalProcessActivity.this);

        b.printPv.actorsRecycler.setLayoutManager(lm);

        ActorInPVAdapter adapter = new ActorInPVAdapter(checklistActors, true);
        b.printPv.actorsRecycler.setAdapter(adapter);
        adapter.notifyDataSetChanged();
        progressDialog.dismiss();

    }


    public ActorModel getSpecificActor(String uin) {
        for (ActorModel actor : checklistActors) {
            if (actor.getUin().equals(uin)) {
                return actor;
            }
        }
        return new ActorModel("", "", "", "", ""); // Si anucun acteur correspondant n'est trouvé
    }

}