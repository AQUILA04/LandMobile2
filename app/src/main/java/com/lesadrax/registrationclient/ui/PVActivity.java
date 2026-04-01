package com.lesadrax.registrationclient.ui;

import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.recyclerview.widget.LinearLayoutManager;

import com.gkemon.XMLtoPDF.PdfGenerator;
import com.gkemon.XMLtoPDF.PdfGeneratorListener;
import com.gkemon.XMLtoPDF.model.FailureResponse;
import com.gkemon.XMLtoPDF.model.SuccessResponse;
import com.lesadrax.registrationclient.R;
import com.lesadrax.registrationclient.data.model.ActorModel;
import com.lesadrax.registrationclient.data.model.Operation;
import com.lesadrax.registrationclient.data.model.Role;
import com.lesadrax.registrationclient.databinding.ActivityPvactivityBinding;
import com.lesadrax.registrationclient.from.utils.FormDataUtils;
import com.lesadrax.registrationclient.ui.adapter.ActorInPVAdapter;

import java.util.Calendar;
import java.util.List;

public class PVActivity extends AppCompatActivity {
    ActivityPvactivityBinding b;
    private String area = "", prefecture = "", canton = "", commune = "", village = "", place ="", pointAttention = "", surface = "", landForm ="";
    private PdfGenerator.XmlToPDFLifecycleObserver xmlToPDFLifecycleObserver;

    List<ActorModel> actorModels;
     Operation op;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
       b = ActivityPvactivityBinding.inflate(getLayoutInflater());
        setContentView(b.getRoot());
        b.title.setText("PV PROVISOIRE");
        op = (Operation) getIntent().getSerializableExtra("DATA");
        actorModels = op.getActors();
        xmlToPDFLifecycleObserver = new PdfGenerator.XmlToPDFLifecycleObserver(this);
        getLifecycle().addObserver(xmlToPDFLifecycleObserver);

        area = FormDataUtils.getFormValueDisplay(op.getFormValues(), "region");
        prefecture = FormDataUtils.getFormValueDisplay(op.getFormValues(), "prefecture");
        commune = FormDataUtils.getFormValueDisplay(op.getFormValues(), "commune");
        village = FormDataUtils.getFormValueDisplay(op.getFormValues(), "locality");
        canton = FormDataUtils.getFormValueDisplay(op.getFormValues(), "canton");
        place = FormDataUtils.getFormValueDisplay(op.getFormValues(), "place");
        surface = FormDataUtils.getFormValueDisplay(op.getFormValues(), "surface");
        landForm = FormDataUtils.getFormValueDisplay(op.getFormValues(), "landForm");
        pointAttention = FormDataUtils.getFormValueDisplay(op.getFormValues(), "pointAttention");

        b.print.setText("Valider");

        ActorModel topographe = actorModels.get(5);
        ActorModel socialLand = actorModels.get(7);
        ActorModel proprietaire = actorModels.get(3);
        ActorModel limitropheN = actorModels.get(8);
        ActorModel limitropheS = actorModels.get(9);
        ActorModel limitropheE = actorModels.get(10);
        ActorModel limitropheO = actorModels.get(11);

        b.printPv.region.setText("REGION DE "+area);
        b.printPv.prefecture.setText("PREFECTURE DE "+prefecture);
        b.printPv.commune.setText("COMMUNE DE "+commune);
        b.printPv.canton.setText("CANTON  "+canton);
        b.printPv.village.setText("VILLAGE "+village);
        b.printPv.pointAttention.setText(pointAttention);
        Calendar c = Calendar.getInstance();
        int month = c.get(Calendar.MONTH) +1;
        String contact = "", docNumber = "", doctype = "";

        b.printPv.topoAndSocial.setText("L’an "+ c.get(Calendar.YEAR)+" et le "+c.get(Calendar.DAY_OF_MONTH)+"/"+month+" , nous soussignés, M. / Mme "+topographe.getLastname()+" "+topographe.getFirstname());
        b.printPv.maireAndSocial.setText("Technicien.ne topographe et M. / Mme " +socialLand.getLastname()+" "+socialLand.getFirstname()+" Agent socio foncier, commissionnés par la mairie de "+commune);
        b.printPv.proprietaire.setText("Attendu M. / Mme "+proprietaire.getLastname()+" "+proprietaire.getFirstname()+" et ses limitrophes : les intéressés ayant été dûment prévenus de l’heure et du jour des opérations de cartographie, d’abornement des limites, de constatation et d’enregistrement des droits fonciers de sa parcelle.");
        b.printPv.proprietaire2.setText("M. / Mme "+proprietaire.getLastname()+" "+proprietaire.getFirstname()+" Document d’identification N° "+proprietaire.getIdentificationDocNumber()+" type: "+proprietaire.getIdentificationDocType());
        b.printPv.limitrophe.setText("Après avoir reconnu les limites et la consistance générale de la parcelle qui est un terrain de forme "+landForm+", limité au Nord par "+limitropheN.getLastname()+" "+limitropheN.getFirstname()+"; au Sud par "+limitropheS.getLastname()+" "+limitropheS.getFirstname()+"; à l’Est par "+limitropheE.getLastname()+" "+limitropheE.getFirstname()+"; et à l’Ouest par "+limitropheO.getLastname()+" "+limitropheO.getFirstname()+" avec une superficie de "+surface+" mètres carré");
        b.printPv.emailAddress.setText("Demeurant à : "+proprietaire.getAddress()+"; tél : "+proprietaire.getContact()+"; Email : "+proprietaire.getEmail());
        b.printPv.quality.setText("Qualité du déclarant : "+ Role.getRoleNameByCode(proprietaire.getRole()));

        LinearLayoutManager lm = new LinearLayoutManager(PVActivity.this);
        b.printPv.actorsRecycler.setLayoutManager(lm);

        ActorInPVAdapter adapter = new ActorInPVAdapter(actorModels);
        b.printPv.actorsRecycler.setAdapter(adapter);
        adapter.notifyDataSetChanged();


        b.back.setOnClickListener(v->{
            onBackPressed();
        });
        b.print.setOnClickListener(v->{
            //generatePDF();
            startActivity(new Intent(PVActivity.this , SignatureActivity.class).putExtra("before", "after").putExtra("DATA", op));
            finish();

        });
    }

    public void generatePDF(){
        LayoutInflater vi = (LayoutInflater) getApplicationContext().getSystemService(PVActivity.this.LAYOUT_INFLATER_SERVICE);
        View v = vi.inflate(R.layout.test, null);
        TextView region, prefectureP,  communeP, cantonP, villageP, pointAttentionP;

        region = v.findViewById(R.id.region);
        region.setText("REGION DE "+area);
         /**/
        prefectureP = v.findViewById(R.id.prefecture);
        prefectureP.setText("PREFECTURE DE "+prefecture);
        communeP = v.findViewById(R.id.commune);
        communeP.setText("COMMUNE DE "+commune);
        cantonP = v.findViewById(R.id.canton);
        cantonP.setText("CANTON  "+canton);
        villageP = v.findViewById(R.id.village);
        villageP.setText("VILLAGE "+village);
        pointAttentionP = v.findViewById(R.id.point_attention);
        pointAttentionP.setText(pointAttention);

        PdfGenerator.getBuilder()
                .setContext(PVActivity.this)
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
}