package com.example.mobileappsignin;

import static android.content.Intent.getIntent;

import android.app.AlertDialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.graphics.Color;
import android.os.AsyncTask;
import android.os.Bundle;

import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;

import android.provider.MediaStore;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.inputmethod.InputMethodManager;
import android.widget.AdapterView;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.RadioButton;
import android.widget.RadioGroup;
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
import java.util.HashMap;
import java.util.List;

/**
 * A simple {@link Fragment} subclass.
 * Use the {@link DriverDataDescription2Spanish#newInstance} factory method to
 * create an instance of this fragment.
 */
public class DriverDataDescription2Spanish extends Fragment {

    // TODO: Rename parameter arguments, choose names that match
    // the fragment initialization parameters, e.g. ARG_ITEM_NUMBER
    private static final String ARG_PARAM1 = "param1";
    private static final String ARG_PARAM2 = "param2";

    // TODO: Rename and change types of parameters
    private String mParam1;
    private String mParam2;
    private FData comunicator;
    Button btncontinuar;
    Button btnatras;
    ImageView btnhome;
    RadioGroup rdGroupE;
    TextView txtPCSE;
    EditText edtPCSE;
    TextView txtUOME;
    Spinner ddlUOME;
    TextView txtLoadingNumE;
    EditText edtLoadingNumE;
    Switch teclado;
    String office;
    String url;

    public DriverDataDescription2Spanish() {
        // Required empty public constructor
    }

    /**
     * Use this factory method to create a new instance of
     * this fragment using the provided parameters.
     *
     * @param param1 Parameter 1.
     * @param param2 Parameter 2.
     * @return A new instance of fragment DriverDataDescription2Spanish.
     */
    // TODO: Rename and change types and number of parameters
    public static DriverDataDescription2Spanish newInstance(String param1, String param2) {
        DriverDataDescription2Spanish fragment = new DriverDataDescription2Spanish();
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
        View root = inflater.inflate(R.layout.fragment_driver_data_description2_spanish, container, false);

        btncontinuar = root.findViewById(R.id.btncontinuardriverdatadescription2spanish);
        btnatras = root.findViewById(R.id.btnregresardriverdatadescription2spanish);
        btnhome = root.findViewById(R.id.btnimagedriverdatadescription2HOMESpanish);

        rdGroupE = root.findViewById(R.id.rdGroup);
        txtPCSE = root.findViewById(R.id.txtPCS);
        edtPCSE = root.findViewById(R.id.edtPCS);
        txtUOME = root.findViewById(R.id.txtUOM);
        ddlUOME = root.findViewById(R.id.ddlUOM);
        txtLoadingNumE = root.findViewById(R.id.txtNumeroCarga);
        edtLoadingNumE = root.findViewById(R.id.edtNumeroCarga);

        ddlUOME.setOnFocusChangeListener(new View.OnFocusChangeListener() {
            @Override
            public void onFocusChange(View view, boolean b) {
                hideKeyboardFrom(getContext(),root);
            }
        });
        ddlUOME.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
            @Override
            public void onItemSelected(AdapterView<?> adapterView, View view, int i, long l) {
                ((TextView) adapterView.getChildAt(0)).setTextColor(Color.RED);
                ((TextView) adapterView.getChildAt(0)).setTextSize(20);

                if (ddlUOME.hasFocus())
                {
                    edtLoadingNumE.requestFocus();
                }
            }

            @Override
            public void onNothingSelected(AdapterView<?> adapterView) {
            }
        });
        ddlUOME.setOnFocusChangeListener(new View.OnFocusChangeListener() {
            @Override
            public void onFocusChange(View view, boolean b) {
                if (b) {
                    if (ddlUOME.getWindowToken() != null) {
                        ddlUOME.performClick();
                    }
                }
            }
        });

        teclado = root.findViewById(R.id.Teclado3);
        if (!teclado.isChecked())
        {
            edtPCSE.setShowSoftInputOnFocus(false);
            //edtLoadingNumE.setShowSoftInputOnFocus(false);
        }
        else
        {
            edtPCSE.setShowSoftInputOnFocus(true);
            //edtLoadingNumE.setShowSoftInputOnFocus(true);
        }

        edtPCSE.setOnKeyListener(new View.OnKeyListener() {
            @Override
            public boolean onKey(View view, int i, KeyEvent keyEvent) {
                String cadena = edtPCSE.getText().toString().trim();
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
        edtLoadingNumE.setOnKeyListener(new View.OnKeyListener() {
            @Override
            public boolean onKey(View view, int i, KeyEvent keyEvent) {
                String cadena = edtLoadingNumE.getText().toString().trim();
                if (keyEvent.getAction() == KeyEvent.ACTION_DOWN) {
                    if (i == KeyEvent.KEYCODE_ENTER) {
                        hideKeyboardFrom(getContext(), root);
                        return true;
                    } else {
                        if (i == KeyEvent.KEYCODE_DEL) {
                            if (cadena.equals("")) {
                                hideKeyboardFrom(getContext(), root);
                                return true;
                            } else {
                                return false;
                            }
                        } else {
                            return false;
                        }
                    }
                } //else {
                  //  if (i >= 7 && i<= 16 || (i == 67 && !edtLoadingNumE.getText().toString().trim().equals(""))) {
                  //      return false;
                  //  }
                  //  else
                  //  {
                  //      hideKeyboardFrom(getContext(), root);
                  //      return true;
                  //  }
                //}
                return false;
            }
        });

        btncontinuar.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                RadioButton selected = (RadioButton)root.findViewById(rdGroupE.getCheckedRadioButtonId());
                String radiovalue = "";
                if (selected!=null) {
                    radiovalue = selected.getText().toString();
                }
                if (selected != null && (!edtPCSE.getText().toString().matches("")) && (!ddlUOME.getSelectedItem().toString().matches(""))) {
                    /***REGISTRO EN SIGN IN DEL CHOFER*******/
                    DriverDataDescription2Spanish.AsyncCallWS WSMFSignIn = new DriverDataDescription2Spanish.AsyncCallWS();//
                    WSMFSignIn.movtype = radiovalue;
                    WSMFSignIn.pcs = edtPCSE.getText().toString();
                    WSMFSignIn.uom = ddlUOME.getSelectedItem().toString();

                    if (edtLoadingNumE.getText().toString().matches(""))
                        WSMFSignIn.loadingnumber = "0";
                    else
                        WSMFSignIn.loadingnumber = edtLoadingNumE.getText().toString();

                    WSMFSignIn.execute();
                    /****************************************/
                }
                else
                {
                    AlertDialog.Builder dialog = new AlertDialog.Builder(getContext());
                    dialog.setMessage("Please Type in Missing Fields To complete Sign In !!!").setPositiveButton("Close", new DialogInterface.OnClickListener() {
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
                Fragment driverDataDescriptionSpanish = new DriverDataDescriptionSpanish();
                FragmentManager fragmentManager = getChildFragmentManager();
                FragmentTransaction fragmentTransaction = fragmentManager.beginTransaction();

                fragmentTransaction.replace(R.id.fragment_driver_data_description2_spanish, driverDataDescriptionSpanish).commit();
            }
        });

        btnhome.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Fragment idiomaLanguage = new IdiomaLanguage();
                FragmentManager fragmentManager = getChildFragmentManager();
                FragmentTransaction fragmentTransaction = fragmentManager.beginTransaction();

                fragmentTransaction.replace(R.id.fragment_driver_data_description2_spanish, idiomaLanguage).commit();
            }
        });

        root.setOnTouchListener(new View.OnTouchListener() {
            @Override
            public boolean onTouch(View view, MotionEvent motionEvent) {
                hideKeyboardFrom(getContext(),root);
                return true;
            }
        });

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

            fragmentTransaction.replace(R.id.fragment_driver_data_description2_spanish, b).commit();
        }

        edtPCSE.requestFocus();

        return root;
    }
    private class AsyncCallWS extends AsyncTask<Void, Void, Void> {
        private String movtype;
        private String pcs;
        private String uom;
        private String loadingnumber;
        @Override
        protected void onPreExecute() {
            //Log.i(TAG, "onPreExecute");
        }

        @Override
        protected Void doInBackground(Void... params) {
            //Log.i(TAG, "doInBackground");
            RestFullCallSignIn(this.movtype,this.pcs,this.uom,this.loadingnumber);
            return null;
        }

        @Override
        protected void onPostExecute(Void result) {

        }
    }

    private void RestFullCallSignIn(String movtype, String pcs, String uom, String loadingnumber) {
        String token = "CYu1gLBg_TBDa5HWP2pHyqneq5ClQSqTLl2Edo0_jc_WlOWAkF4t-W1hOBfUmgexoBUFQecuo9DlJBYsXomPzT4Imx6FlzrT5frZhmmlGY4nHRoUZvBFjeRj5pmQwSSv0FJ3S2qXVqNCznhdOuFWCoUlOQfNmoEw5lf-MOd2LOOeiG0n1AXjG4EU4SUnbtALylpTYFTZFwWkfjYuY6PedSjXNCBgoFqEjm3l4MGM34fYNbWj_ixbLC6y0QLAcUMEmJfIaWzQ4D9KUWRtUQhFc2OTajxmjIppbSoi4obAdA_A5WnzaB6SdismOCM9si13ZbzK_TLLP62OdiKi9m8J7A";
        String result = "";
        try {

            String url = "http://apps.rljones.com/RLJeWhseAPITokenWS/api/data/SignINELP";
            if (this.office.equals("SD")) {
                url = this.url + "/SignINSD";
            }
            else
            {
                url = this.url + "/SignINELP";
            }

            String Nombre = comunicator.getFDataMethod("Nombre");
            String Apellido = comunicator.getFDataMethod("Apellido");
            String Telefono = comunicator.getFDataMethod("Telefono");
            String CARRIERID = comunicator.getFDataMethod("CARRIERID");
            String CARRIERNAME =  comunicator.getFDataMethod("CARRIERNAME");
            String NUMEROTRAILER = comunicator.getFDataMethod("NUMEROTRAILER");
            String EQUIPMENT = comunicator.getFDataMethod("EQUIPMENT");

            HashMap<String, LCarriers> listaCarriers = new HashMap<>();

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

                String createofficecustomer = "PENDING"+this.office;
                try {
                    if (this.office.equals("ELP")) {
                        params.put("query", "" + Nombre + " " + Apellido + "|PENDINGCUS|PENDINGCUS|" + CARRIERID + "|" + CARRIERNAME + "|" + movtype + "|NORMAL|" + pcs + "|" + uom + "|96|''|0|''|0|0|N|''|''|96|''|''|''|''|manager|" + NUMEROTRAILER + "|" + Telefono + "|0|0|" + EQUIPMENT + "|" + this.office + "|"+loadingnumber);
                    }
                    else {
                        if (this.office.equals("EL2")) {
                            params.put("query", "" + Nombre + " " + Apellido + "|" + createofficecustomer + "|" + createofficecustomer + "|" + CARRIERID + "|" + CARRIERNAME + "|" + movtype + "|NORMAL|" + pcs + "|" + uom + "|96|''|0|''|0|0|D|''|''|96|''|''|''|''|manager|" + NUMEROTRAILER + "|" + Telefono + "|0|0|" + EQUIPMENT + "|ELP|"+loadingnumber);
                        }
                        else
                        {
                            params.put("query", "" + Nombre + " " + Apellido + "|" + createofficecustomer + "|" + createofficecustomer + "|" + CARRIERID + "|" + CARRIERNAME + "|" + movtype + "|NORMAL|" + pcs + "|" + uom + "|96|''|0|''|0|0|N|''|''|96|''|''|''|''|manager|" + NUMEROTRAILER + "|" + Telefono + "|0|0|" + EQUIPMENT + "|" + this.office + "|"+loadingnumber);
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

                if (result != null) {

                    String data = result.toString();

                    /**************PANTALLA DE NOTIFICACION DEL SIGN IN CON ID O FOLIO DATO *************/
                    comunicator.innerFDataMethod("Nombre","");
                    comunicator.innerFDataMethod("Apellido","");
                    comunicator.innerFDataMethod("Telefono","");
                    comunicator.innerFDataMethod("CARRIERID","");
                    comunicator.innerFDataMethod("CARRIERNAME","");
                    comunicator.innerFDataMethod("NUMEROTRAILER","");
                    comunicator.innerFDataMethod("EQUIPMENT","");

                    comunicator.innerFDataMethod("MSN", data);

                    Fragment signInNotificationSP = new SignInNotificationSpanish();
                    FragmentManager fragmentManager = getChildFragmentManager();
                    FragmentTransaction fragmentTransaction = fragmentManager.beginTransaction();

                    fragmentTransaction.replace(R.id.fragment_driver_data_description2_spanish, signInNotificationSP).commit();
                    /************************************************************************************/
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
            }
        } finally {

        }
    }
}