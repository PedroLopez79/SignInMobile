package com.example.mobileappsignin;

import android.os.Bundle;

import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;

/**
 * A simple {@link Fragment} subclass.
 * Use the {@link SignInNotificationSpanish#newInstance} factory method to
 * create an instance of this fragment.
 */
public class SignInNotificationSpanish extends Fragment {

    // TODO: Rename parameter arguments, choose names that match
    // the fragment initialization parameters, e.g. ARG_ITEM_NUMBER
    private static final String ARG_PARAM1 = "param1";
    private static final String ARG_PARAM2 = "param2";

    // TODO: Rename and change types of parameters
    private String mParam1;
    private String mParam2;
    TextView txtnotimsnSP;
    private FData comunicator;
    ImageView btnhome;

    public SignInNotificationSpanish() {
        // Required empty public constructor
    }

    /**
     * Use this factory method to create a new instance of
     * this fragment using the provided parameters.
     *
     * @param param1 Parameter 1.
     * @param param2 Parameter 2.
     * @return A new instance of fragment SignInNotificationSpanish.
     */
    // TODO: Rename and change types and number of parameters
    public static SignInNotificationSpanish newInstance(String param1, String param2) {
        SignInNotificationSpanish fragment = new SignInNotificationSpanish();
        Bundle args = new Bundle();
        args.putString(ARG_PARAM1, param1);
        args.putString(ARG_PARAM2, param2);
        fragment.setArguments(args);
        return fragment;
    }

    @Override
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        comunicator = (FData) getContext();

        if (getArguments() != null) {
            mParam1 = getArguments().getString(ARG_PARAM1);
            mParam2 = getArguments().getString(ARG_PARAM2);
        }
    }

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        // Inflate the layout for this fragment
        View root = inflater.inflate(R.layout.fragment_sign_in_notification_spanish, container, false);

        txtnotimsnSP = root.findViewById(R.id.txtSignInNotiMSN2ES);
        btnhome = root.findViewById(R.id.btnimageSignInNotiHOMEES);

        Thread thread = new Thread(){
            @Override
            public void run() {
                try{
                    sleep(7000);

                    Fragment idiomaLanguage = new IdiomaLanguage();
                    FragmentManager fragmentManager = getChildFragmentManager();
                    FragmentTransaction fragmentTransaction = fragmentManager.beginTransaction();

                    fragmentTransaction.replace(R.id.fragment_sign_in_notification_spanish, idiomaLanguage).commit();
                }catch (Exception e){

                }
            }
        }; thread.start();

        btnhome.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                thread.interrupt();

                Fragment idiomaLanguage = new IdiomaLanguage();
                FragmentManager fragmentManager = getChildFragmentManager();
                FragmentTransaction fragmentTransaction = fragmentManager.beginTransaction();

                fragmentTransaction.replace(R.id.fragment_sign_in_notification_spanish, idiomaLanguage).commit();
            }
        });

        return root;
    }
}