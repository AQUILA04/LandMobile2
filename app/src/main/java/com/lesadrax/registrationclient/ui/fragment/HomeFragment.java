package com.lesadrax.registrationclient.ui.fragment;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;

import com.lesadrax.registrationclient.databinding.FragmentHomeBinding;
import com.lesadrax.registrationclient.ui.activity.MainActivity;

public class HomeFragment extends Fragment {

    private FragmentHomeBinding b;

    public HomeFragment() {
        // Required empty public constructor
    }


    @Override
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
    }

    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        b = FragmentHomeBinding.inflate(inflater, container, false);

        return b.getRoot();
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        if (getView() == null || getContext() == null
                || getActivity() == null)
            return;

        b.op.setOnClickListener(v -> {
            MainActivity activity = ((MainActivity)getActivity());
            if (activity != null){
                activity.replace_fragment(new OperationsFragment());
            }
        });

        b.actors.setOnClickListener(v -> {
            MainActivity activity = ((MainActivity)getActivity());
            if (activity != null){
                activity.replace_fragment(new ActorsFragment());
            }
        });

    }

    @Override
    public void onResume() {
        super.onResume();
    }

    @Override
    public void onDestroyView() {
        super.onDestroyView();
        b = null;
    }
}
