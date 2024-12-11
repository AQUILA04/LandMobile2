package com.lesadrax.registrationclient.ui;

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

import com.gkemon.XMLtoPDF.PdfGenerator;
import com.gkemon.XMLtoPDF.PdfGeneratorListener;
import com.gkemon.XMLtoPDF.model.FailureResponse;
import com.gkemon.XMLtoPDF.model.SuccessResponse;
import com.google.android.material.textview.MaterialTextView;
import com.lesadrax.registrationclient.R;
import com.lesadrax.registrationclient.data.model.Operation;
import com.lesadrax.registrationclient.databinding.ActivityPvactivityBinding;
import com.lesadrax.registrationclient.databinding.FormCheckListBinding;
import com.lesadrax.registrationclient.from.utils.FormDataUtils;

public class PVActivity extends AppCompatActivity {
    ActivityPvactivityBinding b;
    private String area = "", prefecture = "", canton = "", commune = "", village = "", place ="", pointAttention = "";
    private PdfGenerator.XmlToPDFLifecycleObserver xmlToPDFLifecycleObserver;
     Operation op;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
       b = ActivityPvactivityBinding.inflate(getLayoutInflater());
        setContentView(b.getRoot());
        op = (Operation) getIntent().getSerializableExtra("DATA");
        xmlToPDFLifecycleObserver = new PdfGenerator.XmlToPDFLifecycleObserver(this);
        getLifecycle().addObserver(xmlToPDFLifecycleObserver);

        area = FormDataUtils.getFormValueDisplay(op.getFormValues(), "region");
        prefecture = FormDataUtils.getFormValueDisplay(op.getFormValues(), "prefecture");
        commune = FormDataUtils.getFormValueDisplay(op.getFormValues(), "commune");
        village = FormDataUtils.getFormValueDisplay(op.getFormValues(), "village");
        canton = FormDataUtils.getFormValueDisplay(op.getFormValues(), "canton");
        place = FormDataUtils.getFormValueDisplay(op.getFormValues(), "place");
        pointAttention = FormDataUtils.getFormValueDisplay(op.getFormValues(), "pointAttention");

        b.printPv.region.setText("REGION DE "+area);
        b.printPv.prefecture.setText("PREFECTURE DE "+prefecture);
        b.printPv.commune.setText("COMMUNE DE "+commune);
        b.printPv.canton.setText("CANTON  "+canton);
        b.printPv.village.setText("VILLAGE "+village);
        b.printPv.pointAttention.setText(pointAttention);

        b.print.setOnClickListener(v->{
            generatePDF();
        });
    }

    public void generatePDF(){
        LayoutInflater vi = (LayoutInflater) getApplicationContext().getSystemService(PVActivity.this.LAYOUT_INFLATER_SERVICE);
        View v = vi.inflate(R.layout.test, null);
        TextView region, prefectureP,  communeP, cantonP, villageP, pointAttentionP;

        region = (TextView) v.findViewById(R.id.region);
        region.setText("REGION DE "+area);
         /**/
        prefectureP = (TextView)v.findViewById(R.id.prefecture);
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