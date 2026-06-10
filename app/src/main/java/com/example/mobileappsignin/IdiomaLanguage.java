package com.example.mobileappsignin;

import android.content.Context;
import android.content.DialogInterface;
import android.media.Image;
import android.os.Bundle;

import androidx.appcompat.app.AlertDialog;
import androidx.fragment.app.Fragment;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;
import androidx.lifecycle.ViewModelProvider;

/**
 * A simple {@link Fragment} subclass.
 * Use the {@link IdiomaLanguage#newInstance} factory method to
 * create an instance of this fragment.
 */
public class IdiomaLanguage extends Fragment  {

    // TODO: Rename parameter arguments, choose names that match
    // the fragment initialization parameters, e.g. ARG_ITEM_NUMBER
    private static final String ARG_PARAM1 = "param1";
    private static final String ARG_PARAM2 = "param2";

    // TODO: Rename and change types of parameters
    private String mParam1;
    private String mParam2;
    ImageView imgenglish;
    ImageView imgspanish;
    Button btnSelectOffice;
    String passwordresult ;

    public IdiomaLanguage() {
        // Required empty public constructor
    }

    /**
     * Use this factory method to create a new instance of
     * this fragment using the provided parameters.
     *
     * @param param1 Parameter 1.
     * @param param2 Parameter 2.
     * @return A new instance of fragment IdiomaLanguage.
     */
    // TODO: Rename and change types and number of parameters
    public static IdiomaLanguage newInstance(String param1, String param2) {
        IdiomaLanguage fragment = new IdiomaLanguage();
        Bundle args = new Bundle();
        args.putString(ARG_PARAM1, param1);
        args.putString(ARG_PARAM2, param2);
        fragment.setArguments(args);
        return fragment;
    }

    @Override
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        if (getArguments() != null) {
            mParam1 = getArguments().getString(ARG_PARAM1);
            mParam2 = getArguments().getString(ARG_PARAM2);
        }
    }

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        // Inflate the layout for this fragment
        View root = inflater.inflate(R.layout.fragment_idioma_language, container, false);

        this.passwordresult = "";
        imgenglish = (ImageView) root.findViewById(R.id.imgenglish);
        imgspanish = (ImageView) root.findViewById(R.id.imgspanish);
        imgenglish.bringToFront();
        imgspanish.bringToFront();
        btnSelectOffice = (Button) root.findViewById(R.id.btnSelectOffice);

        btnSelectOffice.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {

                askForPassword();

            }
        });

        imgspanish.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Fragment driverdataspanish = new DriverDataSpanish();
                FragmentManager fragmentManager = getChildFragmentManager();
                FragmentTransaction fragmentTransaction = fragmentManager.beginTransaction();

                fragmentTransaction.replace(R.id.fragment_idioma_language, driverdataspanish).commit();
            }
        });


        imgenglish.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Fragment driverdataenglish = new DriverDataEnglish();
                FragmentManager fragmentManager = getChildFragmentManager();
                FragmentTransaction fragmentTransaction = fragmentManager.beginTransaction();

                fragmentTransaction.replace(R.id.fragment_idioma_language, driverdataenglish).commit();

            }
        });

        return root;
    }

    public void askForPassword()
    {
        final boolean[] resul = {false};
        AlertDialog.Builder builder =  new AlertDialog.Builder(this.getContext());
        builder.setTitle("Password");
        final EditText input = new EditText(this.getContext());
        LinearLayout.LayoutParams lp = new LinearLayout.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, LinearLayout.LayoutParams.MATCH_PARENT);
        input.setLayoutParams(lp);
        builder.setView(input);
        builder.setPositiveButton("Submit", new DialogInterface.OnClickListener() {
            @Override
            public void onClick(DialogInterface dialogInterface, int i) {
                String textinput = String.valueOf(input.getText());
                if (String.valueOf(input.getText()).equals("1979"))
                {
                    Fragment b = new Branches();
                    FragmentManager fragmentManager = getChildFragmentManager();
                    FragmentTransaction fragmentTransaction = fragmentManager.beginTransaction();

                    fragmentTransaction.replace(R.id.fragment_idioma_language, b).commit();
                }
                else
                {
                    passwordresult = "NO";
                }
            }
        });
        builder.show();

    }
}