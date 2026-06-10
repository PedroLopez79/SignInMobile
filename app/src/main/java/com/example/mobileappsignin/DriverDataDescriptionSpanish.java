package com.example.mobileappsignin;

import android.app.AlertDialog;
import android.content.Context;
import android.content.DialogInterface;
import android.graphics.Color;
import android.os.AsyncTask;
import android.os.Bundle;

import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;

import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.inputmethod.InputMethodManager;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.AutoCompleteTextView;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;

import android.widget.Spinner;
import android.widget.Switch;
import android.widget.TextView;

import com.example.mobileappsignin.dao.TblBranchesDAO;
import com.example.mobileappsignin.modelo.TblBranches;

import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.io.OutputStreamWriter;
import java.io.UnsupportedEncodingException;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

/**
 * A simple {@link Fragment} subclass.
 * Use the {@link DriverDataDescriptionSpanish#newInstance} factory method to
 * create an instance of this fragment.
 */
public class DriverDataDescriptionSpanish extends Fragment {

    // TODO: Rename parameter arguments, choose names that match
    // the fragment initialization parameters, e.g. ARG_ITEM_NUMBER
    private static final String ARG_PARAM1 = "param1";
    private static final String ARG_PARAM2 = "param2";

    // TODO: Rename and change types of parameters
    private String mParam1;
    private String mParam2;
    private FData comunicator;
    ArrayAdapter<String> adapterCarrier;
    ArrayList<String> ListadoCarriers = new ArrayList<>();
    HashMap<String, LCarriers> listaCarriers = new HashMap<>();
    AutoCompleteTextView ddlCarriers;
    EditText edtnumerotrailer;
    Spinner ddlequipmentE;
    Button btncontinuar;
    Button btnatras;
    ImageView btnhome;
    TextView txtvequipment;
    TextView txtvnumerocamion;
    Switch teclado;
    String office;
    String url;

    public DriverDataDescriptionSpanish() {
        // Required empty public constructor
    }

    /**
     * Use this factory method to create a new instance of
     * this fragment using the provided parameters.
     *
     * @param param1 Parameter 1.
     * @param param2 Parameter 2.
     * @return A new instance of fragment DriverDataDescriptionSpanish.
     */
    // TODO: Rename and change types and number of parameters
    public static DriverDataDescriptionSpanish newInstance(String param1, String param2) {
        DriverDataDescriptionSpanish fragment = new DriverDataDescriptionSpanish();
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

        TblBranchesDAO branches = new TblBranchesDAO(this.getContext());
        List<TblBranches> listbranches =  branches.getAllBranches();
        if (listbranches.size()>0) {
            for (TblBranches data: listbranches
            ) {
                this.office = data.getBranchPrefix();
                this.url = data.getBranchURL();
            }
        }
        else
        {
            Fragment b = new Branches();
            FragmentManager fragmentManager = getChildFragmentManager();
            FragmentTransaction fragmentTransaction = fragmentManager.beginTransaction();

            fragmentTransaction.replace(R.id.fragment_driver_data_description_spanish, b).commit();
        }

        /*************************llamar metodo async para restfull LLENAR DDL CARRIERS*********/
        DriverDataDescriptionSpanish.AsyncCallWS WSMFCarriers = new DriverDataDescriptionSpanish.AsyncCallWS();//
        WSMFCarriers.execute();
        /**************************************************************************************/
    }
    public static void hideKeyboardFrom(Context context, View view)
    {
        InputMethodManager manager = (InputMethodManager) context.getSystemService(Context.INPUT_METHOD_SERVICE);
        manager.hideSoftInputFromWindow(view.getWindowToken(),0);
    }
    public static void enableKeyBoardFrom(Context context, View view)
    {
        InputMethodManager manager = (InputMethodManager) context.getSystemService(Context.INPUT_METHOD_SERVICE);
        manager.showSoftInputFromInputMethod(view.getWindowToken(), InputMethodManager.SHOW_IMPLICIT);
    }

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        // Inflate the layout for this fragment
        View root = inflater.inflate(R.layout.fragment_driver_data_description_spanish, container, false);

        btncontinuar = root.findViewById(R.id.btncontinuardriverdatadescriptionspanish);
        btnatras = root.findViewById(R.id.btnregresardriverdatadescriptionspanish);
        btnhome = root.findViewById(R.id.btnimagedriverdatadescriptionHOMESpanish);
        edtnumerotrailer = root.findViewById(R.id.edtnumerotrailer);
        ddlequipmentE = root.findViewById(R.id.ddlequipmentES);
        txtvequipment = root.findViewById(R.id.txtvequipment);
        txtvnumerocamion = root.findViewById(R.id.txtvnumerocambion);

        adapterCarrier = new ArrayAdapter<>(getContext(), R.layout.custom_list_item, R.id.text_view_list_item, ListadoCarriers);
        ddlCarriers = (AutoCompleteTextView) root.findViewById(R.id.ddlcarrier);
        adapterCarrier.setDropDownViewResource(R.layout.spinner_carrier);
        ddlCarriers.setAdapter(adapterCarrier);

        teclado = root.findViewById(R.id.Teclado2);
        if (!teclado.isChecked())
        {
            ddlCarriers.setShowSoftInputOnFocus(false);
            edtnumerotrailer.setShowSoftInputOnFocus(false);
        }
        else
        {
            ddlCarriers.setShowSoftInputOnFocus(true);
            edtnumerotrailer.setShowSoftInputOnFocus(true);
        }
        edtnumerotrailer.setOnKeyListener(new View.OnKeyListener() {
            @Override
            public boolean onKey(View view, int i, KeyEvent keyEvent) {
                String cadena = edtnumerotrailer.getText().toString().trim();
                if (keyEvent.getAction() == KeyEvent.ACTION_DOWN) {
                    if (i == KeyEvent.KEYCODE_ENTER )
                    {
                        hideKeyboardFrom(getContext(), root);
                        return true;
                    }
                    else
                    {
                        if (i == KeyEvent.KEYCODE_DEL)
                        {
                            if (cadena.equals(""))
                            {
                                hideKeyboardFrom(getContext(), root);
                                return true;
                            }
                            else {
                                return false;
                            }
                        }
                        else
                        {
                            return false;
                        }
                    }

                } else {
                    return false;
                }
            }
        });

        ddlCarriers.setOnItemClickListener(new AdapterView.OnItemClickListener() {
            @Override
            public void onItemClick(AdapterView<?> adapterView, View view, int i, long l) {
                hideKeyboardFrom(getContext(),root);
            }
        });

        ddlequipmentE.setOnFocusChangeListener(new View.OnFocusChangeListener() {
            @Override
            public void onFocusChange(View view, boolean b) {
                hideKeyboardFrom(getContext(),root);
            }
        });
        ddlequipmentE.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
            @Override
            public void onItemSelected(AdapterView<?> adapterView, View view, int i, long l) {
                ((TextView) adapterView.getChildAt(0)).setTextColor(Color.RED);
                ((TextView) adapterView.getChildAt(0)).setTextSize(20);

                if (ddlequipmentE.hasFocus())
                {
                    btncontinuar.requestFocus();
                }
            }

            @Override
            public void onNothingSelected(AdapterView<?> adapterView) {
            }
        });
        ddlequipmentE.setOnFocusChangeListener(new View.OnFocusChangeListener() {
            @Override
            public void onFocusChange(View view, boolean b) {
                if (b) {
                    if (ddlequipmentE.getWindowToken() != null) {
                        ddlequipmentE.performClick();
                    }
                }
            }
        });

        ddlCarriers.setOnKeyListener(new View.OnKeyListener() {
            @Override
            public boolean onKey(View view, int i, KeyEvent keyEvent) {
                int idx = ListadoCarriers.indexOf(ddlCarriers.getText().toString());
                if (keyEvent.getAction() == KeyEvent.ACTION_DOWN) {
                    if (i == KeyEvent.KEYCODE_ENTER )
                    {
                        if (idx > 0) {
                            hideKeyboardFrom(getContext(), root);
                            ddlCarriers.setText(ddlCarriers.getText().toString());
                            edtnumerotrailer.requestFocus();

                            return true;
                        }
                        else
                        {
                            edtnumerotrailer.requestFocus();
                            return true;
                        }
                    }
                    else
                    {
                        if (i == KeyEvent.KEYCODE_DEL)
                        {
                            if (ddlCarriers.getText().equals(""))
                            {
                                hideKeyboardFrom(getContext(), root);
                                return true;
                            }
                            else {
                                return false;
                            }
                        }
                        else
                        {
                            return false;
                        }
                    }

                } else {
                    return false;
                }
            }
        });

        btncontinuar.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                if (!ddlCarriers.getText().toString().matches("") && (!edtnumerotrailer.getText().toString().matches("")) && (!ddlequipmentE.getSelectedItem().toString().matches(""))) {
                    String carrierid = ddlCarriers.getText().toString();
                    LCarriers cid = listaCarriers.get(ddlCarriers.getText().toString());

                    if (cid == null) {
                        comunicator.innerFDataMethod("CARRIERID", "0");
                        comunicator.innerFDataMethod("CARRIERNAME", "PENDING CARRIER");
                        comunicator.innerFDataMethod("NUMEROTRAILER", edtnumerotrailer.getText().toString());
                        comunicator.innerFDataMethod("EQUIPMENT", ddlequipmentE.getSelectedItem().toString());
                    }
                    else {
                        comunicator.innerFDataMethod("CARRIERID", cid.getCarrierID().toString());
                        comunicator.innerFDataMethod("CARRIERNAME", cid.getCompanyName().toString());
                        comunicator.innerFDataMethod("NUMEROTRAILER", edtnumerotrailer.getText().toString());
                        comunicator.innerFDataMethod("EQUIPMENT", ddlequipmentE.getSelectedItem().toString());
                    }

                    DriverDataDescriptionSpanish.AsyncCallWSVerify WSVerify = new AsyncCallWSVerify();
                    WSVerify.TRUCK = edtnumerotrailer.getText().toString();
                    if (cid == null) {
                        WSVerify.CARRIER = "0";
                    }
                    else { WSVerify.CARRIER = cid.getCarrierID().toString(); }
                    WSVerify.execute();
                }
                else
                {
                    AlertDialog.Builder dialog = new AlertDialog.Builder(getContext());
                    dialog.setMessage("Aun Faltan campos requeridos !!!").setPositiveButton("Aceptar", new DialogInterface.OnClickListener() {
                        @Override
                        public void onClick(DialogInterface dialogInterface, int i) {

                        }
                    });
                    dialog.show();
                }
            }
        });
        btnatras.setOnClickListener(new View.OnClickListener(){
            @Override
            public  void onClick(View v) {
                Fragment driverDataSpanish = new DriverDataSpanish();
                FragmentManager fragmentManager = getChildFragmentManager();
                FragmentTransaction fragmentTransaction = fragmentManager.beginTransaction();

                fragmentTransaction.replace(R.id.fragment_driver_data_description_spanish, driverDataSpanish).commit();
            }
        });

        edtnumerotrailer.setOnKeyListener(new View.OnKeyListener() {
            @Override
            public boolean onKey(View view, int i, KeyEvent keyEvent) {
                String cadena = edtnumerotrailer.getText().toString().trim();
                if (keyEvent.getAction() == KeyEvent.ACTION_DOWN) {
                    if (i == KeyEvent.KEYCODE_ENTER )
                    {
                        if (!cadena.equals(""))
                        {
                            ddlequipmentE.requestFocus();
                            return false;
                        }
                        else {
                            hideKeyboardFrom(getContext(), root);
                            return true;
                        }
                    }
                    else
                    {
                        if (i == KeyEvent.KEYCODE_DEL)
                        {
                            if (cadena.equals(""))
                            {
                                hideKeyboardFrom(getContext(), root);
                                return true;
                            }
                            else {
                                return false;
                            }
                        }
                        else
                        {
                            return false;
                        }
                    }

                } else {
                    return true;
                }
            }
        });
        edtnumerotrailer.setOnFocusChangeListener(new View.OnFocusChangeListener() {
            @Override
            public void onFocusChange(View view, boolean b) {
                if (!b)
                {
                    hideKeyboardFrom(getContext(),root);
                }
            }
        });

        txtvnumerocamion.setOnTouchListener(new View.OnTouchListener() {
            @Override
            public boolean onTouch(View view, MotionEvent motionEvent) {
                hideKeyboardFrom(getContext(),root);
                return true;
            }
        });

        txtvequipment.setOnTouchListener(new View.OnTouchListener() {
            @Override
            public boolean onTouch(View view, MotionEvent motionEvent) {
                hideKeyboardFrom(getContext(),root);
                return true;
            }
        });

        btnhome.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Fragment idiomaLanguage = new IdiomaLanguage();
                FragmentManager fragmentManager = getChildFragmentManager();
                FragmentTransaction fragmentTransaction = fragmentManager.beginTransaction();

                fragmentTransaction.replace(R.id.fragment_driver_data_description_spanish, idiomaLanguage).commit();
            }
        });

        root.setOnTouchListener(new View.OnTouchListener() {
            @Override
            public boolean onTouch(View view, MotionEvent motionEvent) {
                return true;
            }
        });

        ddlCarriers.requestFocus();

        return root;
    }

    private class AsyncCallWS extends AsyncTask<Void, Void, Void> {
        @Override
        protected void onPreExecute() {
            //Log.i(TAG, "onPreExecute");
        }

        @Override
        protected Void doInBackground(Void... params) {
            //Log.i(TAG, "doInBackground");
            RestFullCallGetCarriers();
            return null;
        }

        @Override
        protected void onPostExecute(Void result) {

        }
    }

    private class AsyncCallWSVerify extends AsyncTask<Void, Void, Void>{
        private String TRUCK;
        private String CARRIER;
        private String resultado;
        @Override
        protected void onPreExecute() {
            //Log.i(TAG, "onPreExecute");
        }

        @Override
        protected Void doInBackground(Void... params) {
            String dato = RestFullCallVerifyTruckCarrier(TRUCK,CARRIER);

            if (dato.equals("OK")) {
                resultado = dato;
            }
            else
            {
                resultado = dato;
            }
            return null;
        }

        @Override
        protected void onPostExecute(Void result) {
            if (resultado.equals("NOTOK")) {
                AlertDialog.Builder dialog = new AlertDialog.Builder(getContext());
                dialog.setMessage("El numero de Camion ya se encuentra activo y aun no se ha procesado !!!").setPositiveButton("Aceptar", new DialogInterface.OnClickListener() {
                    @Override
                    public void onClick(DialogInterface dialogInterface, int i) {

                    }
                });
                dialog.show();
            }
            else
            {
                Fragment driverDataDescription2Spanish = new DriverDataDescription2Spanish();
                FragmentManager fragmentManager = getChildFragmentManager();
                FragmentTransaction fragmentTransaction = fragmentManager.beginTransaction();

                fragmentTransaction.replace(R.id.fragment_driver_data_description_spanish, driverDataDescription2Spanish).commit();
            }
        }
    }

    private void RestFullCallGetCarriers()  {
        String token = "CYu1gLBg_TBDa5HWP2pHyqneq5ClQSqTLl2Edo0_jc_WlOWAkF4t-W1hOBfUmgexoBUFQecuo9DlJBYsXomPzT4Imx6FlzrT5frZhmmlGY4nHRoUZvBFjeRj5pmQwSSv0FJ3S2qXVqNCznhdOuFWCoUlOQfNmoEw5lf-MOd2LOOeiG0n1AXjG4EU4SUnbtALylpTYFTZFwWkfjYuY6PedSjXNCBgoFqEjm3l4MGM34fYNbWj_ixbLC6y0QLAcUMEmJfIaWzQ4D9KUWRtUQhFc2OTajxmjIppbSoi4obAdA_A5WnzaB6SdismOCM9si13ZbzK_TLLP62OdiKi9m8J7A";
        String result = "";
        try {

            String url = "http://apps.rljones.com/RLJeWhseAPITokenWS/api/data/GetDataGenericELP";
            if (!this.office.equals("SD"))
            {
                url = "http://apps.rljones.com/RLJeWhseAPITokenWS/api/data/GetDataGenericELP";
            }
            else
            {
                url = "http://apps.rljones.com/RLJeWhseAPITokenWS/api/data/GetDataGeneric";
            }

            HttpURLConnection httpcon = null;
            try {
                httpcon = (HttpURLConnection) ((new URL(url).openConnection()));
                httpcon.setDoOutput(true);
                httpcon.setDoInput(true);
                httpcon.setRequestProperty("Content-Type", "application/json");
                httpcon.setRequestProperty("Authorization", "Bearer " + token);
                httpcon.setRequestMethod("POST");
                httpcon.connect();
//Write
                JSONObject params = new JSONObject();
                try {
                    if (this.office.equals("SD")) {
                        params.put("query", "SELECT CARRIERID, CompanyName FROM tblCarrier");
                    }
                    else
                    {
                        if (this.office.equals("EL2"))
                        {
                            params.put("query", "SELECT CARRIERID, CompanyName FROM tblCarrier INNER JOIN tblBranches ON tblBranches.bid = tblCarrier.BranchID WHERE tblBranches.BranchPrefix ='ELP'");
                        }
                        else {
                            params.put("query", "SELECT CARRIERID, CompanyName FROM tblCarrier INNER JOIN tblBranches ON tblBranches.bid = tblCarrier.BranchID WHERE tblBranches.BranchPrefix ='"+this.office+"'");
                        }
                    }
                } catch (JSONException e) {
                    throw new RuntimeException(e);
                }

                OutputStream os = httpcon.getOutputStream();
                BufferedWriter writer = new BufferedWriter(new OutputStreamWriter(os, "UTF-8"));

                writer.write(params.toString());
                writer.flush();
                writer.close();
                os.close();
//Read
                BufferedReader br = new BufferedReader(new InputStreamReader(httpcon.getInputStream(), "UTF-8"));
                String line = null;
                StringBuilder sb = new StringBuilder();
                while ((line = br.readLine()) != null) {
                    sb.append(line);
                }
                br.close();
                result = sb.toString();

                if (result != null)
                {
                    JSONObject rec = new JSONObject(result);
                    JSONArray jsonArray = rec.optJSONArray("DataOutPut");

                    for (int i=0; i<jsonArray.length();i++)
                    {
                        JSONObject jdata = jsonArray.getJSONObject(i);
                        listaCarriers.put(jdata.optString("COMPANYNAME"),new LCarriers(jdata.optString("CARRIERID"),jdata.optString("COMPANYNAME")));
                        ListadoCarriers.add(jdata.optString("COMPANYNAME"));
                    }
                }
            } catch (UnsupportedEncodingException e) {
                e.printStackTrace();
            } catch (IOException e) {
                try {
                    int statusCode = httpcon.getResponseCode();
                    //Log.e("",""+statusCode);
                } catch (Exception eee) {
                    eee.printStackTrace();
                }
                e.printStackTrace();
            } catch (JSONException e) {
                throw new RuntimeException(e);
            }
        } finally {

        }
    }
    public String RestFullCallVerifyTruckCarrier(String TRUCK, String CARRIER){
        String token = "CYu1gLBg_TBDa5HWP2pHyqneq5ClQSqTLl2Edo0_jc_WlOWAkF4t-W1hOBfUmgexoBUFQecuo9DlJBYsXomPzT4Imx6FlzrT5frZhmmlGY4nHRoUZvBFjeRj5pmQwSSv0FJ3S2qXVqNCznhdOuFWCoUlOQfNmoEw5lf-MOd2LOOeiG0n1AXjG4EU4SUnbtALylpTYFTZFwWkfjYuY6PedSjXNCBgoFqEjm3l4MGM34fYNbWj_ixbLC6y0QLAcUMEmJfIaWzQ4D9KUWRtUQhFc2OTajxmjIppbSoi4obAdA_A5WnzaB6SdismOCM9si13ZbzK_TLLP62OdiKi9m8J7A";
        String result = "";
        try {

            String url = "http://apps.rljones.com/RLJeWhseAPITokenWS/api/data/verifyTruckCarrier";

            HttpURLConnection httpcon = null;
            try {
                httpcon = (HttpURLConnection) ((new URL(url).openConnection()));
                httpcon.setDoOutput(true);
                httpcon.setDoInput(true);
                httpcon.setRequestProperty("Content-Type", "application/json");
                httpcon.setRequestProperty("Authorization", "Bearer " + token);
                httpcon.setRequestMethod("POST");
                httpcon.connect();
//Write
                JSONObject params = new JSONObject();

                try {
                        params.put("query", TRUCK + "|" + CARRIER);
                } catch (JSONException e) {
                    throw new RuntimeException(e);
                }

                OutputStream os = httpcon.getOutputStream();
                BufferedWriter writer = new BufferedWriter(new OutputStreamWriter(os, "UTF-8"));

                writer.write(params.toString());
                writer.flush();
                writer.close();
                os.close();
//Read
                BufferedReader br = new BufferedReader(new InputStreamReader(httpcon.getInputStream(), "UTF-8"));
                String line = null;
                StringBuilder sb = new StringBuilder();
                while ((line = br.readLine()) != null) {
                    sb.append(line);
                }
                br.close();
                result = sb.toString();

                JSONObject mainObject = new JSONObject(result);
                String  dataoutput = mainObject.getString("DataOutPut");


                if (result != null) {
                    result = dataoutput;
                }
            } catch (UnsupportedEncodingException e) {
                e.printStackTrace();
            } catch (IOException e) {
                try {
                    int statusCode = httpcon.getResponseCode();

                } catch (Exception eee) {
                    eee.printStackTrace();
                }
                e.printStackTrace();
            } catch (JSONException e) {
                throw new RuntimeException(e);
            }
        } finally {

        }
        return result;
    }
}