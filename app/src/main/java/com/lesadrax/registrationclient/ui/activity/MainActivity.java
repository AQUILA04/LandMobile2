package com.lesadrax.registrationclient.ui.activity;

import android.Manifest;
import android.content.Context;
import android.content.Intent;
import android.os.Build;
import android.os.Bundle;
import android.os.Environment;
import android.provider.Settings;
import android.view.MenuItem;

import androidx.activity.EdgeToEdge;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.GravityCompat;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentTransaction;
import androidx.recyclerview.widget.LinearLayoutManager;

import com.google.android.material.navigation.NavigationView;
import com.karumi.dexter.Dexter;
import com.karumi.dexter.MultiplePermissionsReport;
import com.karumi.dexter.PermissionToken;
import com.karumi.dexter.listener.PermissionRequest;
import com.karumi.dexter.listener.multi.MultiplePermissionsListener;
import com.lesadrax.registrationclient.R;
import com.lesadrax.registrationclient.databinding.ActivityMainBinding;
import com.lesadrax.registrationclient.ui.adapter.OperationAdapter;
import com.lesadrax.registrationclient.ui.fragment.ActorsFragment;
import com.lesadrax.registrationclient.ui.fragment.ConflitsFragment;
import com.lesadrax.registrationclient.ui.fragment.HomeFragment;
import com.lesadrax.registrationclient.ui.fragment.OperationsFragment;

import java.util.List;

public class MainActivity extends AppCompatActivity implements NavigationView.OnNavigationItemSelectedListener {

    private ActivityMainBinding b;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        b = ActivityMainBinding.inflate(getLayoutInflater());
        setContentView(b.getRoot());
        checkPermission(this);
        if (savedInstanceState != null){
            String tag = savedInstanceState.getString("CUR_FRAG");
            replace_fragment_by_tag(tag);
        }else {
            replace_fragment(new HomeFragment());
        }

        b.nav.nvView.setNavigationItemSelectedListener(this);

        b.menu.setOnClickListener(v -> {
            b.drawerLayout.openDrawer(GravityCompat.START);
        });



    }

    public void replace_fragment(Fragment fragment) {
        String tag = fragment.getClass().getSimpleName();
        FragmentTransaction tr = getSupportFragmentManager().beginTransaction();

        Fragment curFrag = getSupportFragmentManager().getPrimaryNavigationFragment();
        Fragment cacheFrag = getSupportFragmentManager().findFragmentByTag(tag);

        if (curFrag != null) {
            curFrag.onPause();
            tr.hide(curFrag);
        }

        if (cacheFrag == null) {
            tr.add(R.id.frame, fragment, tag);
        } else {
            tr.show(cacheFrag);
            if (cacheFrag.getView() != null)
                cacheFrag.onResume();
            fragment = cacheFrag;
        }

        tr.setPrimaryNavigationFragment(fragment);
        tr.commit();
    }


    public void replace_fragment_by_tag(String tag) {

        if (tag == null){
            replace_fragment(new HomeFragment());
            return;
        }

        if (tag.equals(OperationsFragment.class.getSimpleName())) {
            replace_fragment(new OperationsFragment());
        } else if (tag.equals(ActorsFragment.class.getSimpleName())) {
            replace_fragment(new ActorsFragment());
        } else {
            replace_fragment(new HomeFragment());
        }

    }


    @Override
    public boolean onNavigationItemSelected(@NonNull MenuItem item) {

        int id = item.getItemId();

        if (id == R.id.nav_op){
            replace_fragment(new OperationsFragment());
        } else if (id == R.id.nav_actors){
            replace_fragment(new ActorsFragment());
        } else if (id == R.id.nav_conflit){
            replace_fragment(new ConflitsFragment());
        } else {
            replace_fragment(new HomeFragment());
        }

        b.drawerLayout.closeDrawer(GravityCompat.START);

        return true;
    }


    public static   void checkPermission(Context context){
        Dexter.withContext(context)
                .withPermissions(
                        Manifest.permission.CAMERA,
                        Manifest.permission.WRITE_EXTERNAL_STORAGE,
                        Manifest.permission.READ_EXTERNAL_STORAGE,
                        Manifest.permission.MANAGE_EXTERNAL_STORAGE
                ).withListener(new MultiplePermissionsListener() {
                    @Override public void onPermissionsChecked(MultiplePermissionsReport report) {/* ... */}
                    @Override public void onPermissionRationaleShouldBeShown(List<PermissionRequest> permissions, PermissionToken token) {/* ... */}
                }).check();
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.R) {
            if (!Environment.isExternalStorageManager()) {
                Intent intent = new Intent(Settings.ACTION_MANAGE_ALL_FILES_ACCESS_PERMISSION);
                context.startActivity(intent);
                return;
            }
        }
    }

}