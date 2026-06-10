package com.example.mobileappsignin;

import android.os.Bundle;

import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Adapter;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.Spinner;
import android.widget.SpinnerAdapter;

import com.example.mobileappsignin.dao.TblBranchesDAO;
import com.example.mobileappsignin.modelo.TblBranches;

import java.lang.reflect.Array;
import java.util.List;

/**
 * A simple {@link Fragment} subclass.
 * Use the {@link Branches#newInstance} factory method to
 * create an instance of this fragment.
 */
public class Branches extends Fragment {

    // TODO: Rename parameter arguments, choose names that match
    // the fragment initialization parameters, e.g. ARG_ITEM_NUMBER
    private static final String ARG_PARAM1 = "param1";
    private static final String ARG_PARAM2 = "param2";
    Button btncontinuar;
    Spinner ddlBranches;

    // TODO: Rename and change types of parameters
    private String mParam1;
    private String mParam2;

    public Branches() {
        // Required empty public constructor
    }

    /**
     * Use this factory method to create a new instance of
     * this fragment using the provided parameters.
     *
     * @param param1 Parameter 1.
     * @param param2 Parameter 2.
     * @return A new instance of fragment Branches.
     */
    // TODO: Rename and change types and number of parameters
    public static Branches newInstance(String param1, String param2) {
        Branches fragment = new Branches();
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
        View root = inflater.inflate(R.layout.fragment_branches, container, false);

        btncontinuar = root.findViewById(R.id.btnContinuarBranches);
        ddlBranches = root.findViewById(R.id.ddlBranches);

        TblBranchesDAO branches = new TblBranchesDAO(this.getContext());
        List<TblBranches> listbranches =  branches.getAllBranches();
        if (listbranches.size()>0) {
            for (TblBranches data : listbranches
            ) {
                ArrayAdapter adapter = (ArrayAdapter)ddlBranches.getAdapter();
                ddlBranches.setSelection(adapter.getPosition(data.getBranchName()));
            }
        }
        btncontinuar.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                TblBranchesDAO branches = new TblBranchesDAO(getContext());
                switch (ddlBranches.getSelectedItem().toString()){
                    case "SAN DIEGO WHSE":
                        //GUARDAR A BD LOCAL
                        branches.clearTblBranches();
                        branches.createTblBranches("SD",
                                                    "WAREHOUSE-SAN",
                                                    "http://apps.rljones.com/RLJeWhseAPITokenWS/api/data/",
                                                    "RL JONES SAN DIEGO WHS");
                        break;
                    case "EL PASO WHSE":
                        branches.clearTblBranches();
                        branches.createTblBranches("ELP",
                                "EL PASO WHSE",
                                "http://apps.rljones.com/RLJeWhseAPITokenWS/api/data/",
                                "RL JONES CUSTOMS BROKERS OF TEXAS LLC");
                        break;
                    case "EL PASO WHSE 2":
                        branches.clearTblBranches();
                        branches.createTblBranches("EL2",
                                "EL PASO WHSE 2",
                                "http://apps.rljones.com/RLJeWhseAPITokenWS/api/data/",
                                "RL JONES CUSTOMS BROKERS OF TEXAS LLC");
                        break;
                    case "PHARR TX WHSE":
                        branches.clearTblBranches();
                        branches.createTblBranches("PHA",
                                "PHARR TX WHSE",
                                "http://apps.rljones.com/RLJeWhseAPITokenWS/api/data/",
                                "LAREDO WHSE & TRANSFER");
                        break;
                    case "NOGALES AZ, WHSE":
                        branches.clearTblBranches();
                        branches.createTblBranches("NG",
                                "NOGALES AZ, WHSE",
                                "http://apps.rljones.com/RLJeWhseAPITokenWS/api/data/",
                                "RL JONES NOGALES WHSE");
                        break;
                    case "SAN LUIS WHSE":
                        branches.clearTblBranches();
                        branches.createTblBranches("SL",
                                "SAN LUIS WHSE",
                                "http://apps.rljones.com/RLJeWhseAPITokenWS/api/data/",
                                "SAN LUIS WHSE & TRANSFER");
                        break;
                    case "SAN LUIS, INTL COLD STORAGE":
                        branches.clearTblBranches();
                        branches.createTblBranches("SLI",
                                "SAN LUIS, INTL COLD STORAGE",
                                "http://apps.rljones.com/RLJeWhseAPITokenWS/api/data/",
                                "RL JONES SAN LUIS INTL COLD");
                        break;
                    case "TECATE WHSE":
                        branches.clearTblBranches();
                        branches.createTblBranches("TCT",
                                "TECATE WHSE",
                                "http://apps.rljones.com/RLJeWhseAPITokenWS/api/data/",
                                "RL JONES TECATE WAREHOUSE");
                        break;
                    case "SANTA TERESA WHSE":
                        branches.clearTblBranches();
                        branches.createTblBranches("ST",
                                "SANTA TERESA WHSE",
                                "http://apps.rljones.com/RLJeWhseAPITokenWS/api/data/",
                                "RL JONES WAREHOUSE SANTA TERESA NM");
                        break;
                    case "LOGEN TIJUANA WHSE":
                        branches.clearTblBranches();
                        branches.createTblBranches("LT",
                                "LOGEN TIJUANA WHSE",
                                "http://apps.rljones.com/RLJeWhseAPITokenWS/api/data/",
                                "LOGEN TIJUANA");
                        break;
                    case "EL PASO WHSE 4":
                        branches.clearTblBranches();
                        branches.createTblBranches("EL4",
                                "EL PASO WHSE 4",
                                "http://apps.rljones.com/RLJeWhseAPITokenWS/api/data/",
                                "RL JONES EL PASO WHSE 4");
                        break;
                    case "CALEXICO WHSE":
                        branches.clearTblBranches();
                        branches.createTblBranches("CLX",
                                "CALEXICO WHSE",
                                "http://apps.rljones.com/RLJeWhseAPITokenWS/api/data/",
                                "RL JONES CALEXICO WHSE");
                        break;
                    case "MCALLEN WHSE":
                        branches.clearTblBranches();
                        branches.createTblBranches("MCA",
                                "MCALLEN WHSE",
                                "http://apps.rljones.com/RLJeWhseAPITokenWS/api/data/",
                                "RL JONES MCALLEN WHSE");
                        break;
                    case "EL PASO WHSE 5":
                        branches.clearTblBranches();
                        branches.createTblBranches("EL5",
                                "EL PASO WHSE 5",
                                "http://apps.rljones.com/RLJeWhseAPITokenWS/api/data/",
                                "RL JONES EL PASO WHSE 5");
                        break;
                    case "EL PASO WHSE 3":
                        branches.clearTblBranches();
                        branches.createTblBranches("EL3",
                                "EL PASO WHSE 3",
                                "http://apps.rljones.com/RLJeWhseAPITokenWS/api/data/",
                                "RL JONES EL PASO WHSE 3");
                        break;
                    default:
                        branches.clearTblBranches();
                        branches.createTblBranches("ELP",
                                "EL PASO WHSE",
                                "http://apps.rljones.com/RLJeWhseAPITokenWS/api/data/",
                                "RL JONES CUSTOMS BROKERS OF TEXAS LLC");
                        break;
                }
                Fragment idioma = new IdiomaLanguage();
                FragmentManager fragmentManager = getChildFragmentManager();
                FragmentTransaction fragmentTransaction = fragmentManager.beginTransaction();

                fragmentTransaction.replace(R.id.fragment_branches, idioma).commit();
            }

        });

        return root;
    }
}