package com.example.mobileappsignin;

import android.app.AlertDialog;
import android.content.Context;
import android.content.DialogInterface;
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
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.Switch;

/**
 * A simple {@link Fragment} subclass.
 * Use the {@link DriverDataEnglish#newInstance} factory method to
 * create an instance of this fragment.
 */
public class DriverDataEnglish extends Fragment {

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
    EditText PrimerNombre;
    EditText Apellidos;
    EditText Telefono;
    Switch teclado;

    public DriverDataEnglish() {
        // Required empty public constructor
    }

    /**
     * Use this factory method to create a new instance of
     * this fragment using the provided parameters.
     *
     * @param param1 Parameter 1.
     * @param param2 Parameter 2.
     * @return A new instance of fragment DriverDataEnglish.
     */
    // TODO: Rename and change types and number of parameters
    public static DriverDataEnglish newInstance(String param1, String param2) {
        DriverDataEnglish fragment = new DriverDataEnglish();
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
        View root = inflater.inflate(R.layout.fragment_driver_data_english, container, false);

        btncontinuar = root.findViewById(R.id.btncontinuardriverdataenglish);
        btnatras = root.findViewById(R.id.btnregresardriverdataenglish);
        btnhome = root.findViewById(R.id.btnimagedriverdataEnglishHOME);

        PrimerNombre = root.findViewById(R.id.edtPrimerNombreE);
        Apellidos = root.findViewById(R.id.edtApellidosE);
        Telefono = root.findViewById(R.id.edtTelefonoE);

        teclado = root.findViewById(R.id.Keyboard1);
        if (!teclado.isChecked())
        {
            PrimerNombre.setShowSoftInputOnFocus(false);
            Apellidos.setShowSoftInputOnFocus(false);
            Telefono.setShowSoftInputOnFocus(false);
        }
        else
        {
            PrimerNombre.setShowSoftInputOnFocus(true);
            Apellidos.setShowSoftInputOnFocus(true);
            Telefono.setShowSoftInputOnFocus(true);
        }

        PrimerNombre.setOnKeyListener(new View.OnKeyListener() {
            @Override
            public boolean onKey(View view, int i, KeyEvent keyEvent) {
                String cadena = PrimerNombre.getText().toString().trim();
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
        Apellidos.setOnKeyListener(new View.OnKeyListener() {
            @Override
            public boolean onKey(View view, int i, KeyEvent keyEvent) {
                String cadena = Apellidos.getText().toString().trim();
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
        Telefono.setOnKeyListener(new View.OnKeyListener() {
            @Override
            public boolean onKey(View view, int i, KeyEvent keyEvent) {
                String cadena = Telefono.getText().toString().trim();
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

        teclado.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                if (!teclado.isChecked())
                {
                    PrimerNombre.setShowSoftInputOnFocus(false);
                    Apellidos.setShowSoftInputOnFocus(false);
                    Telefono.setShowSoftInputOnFocus(false);
                }
                else
                {
                    PrimerNombre.setShowSoftInputOnFocus(true);
                    Apellidos.setShowSoftInputOnFocus(true);
                    Telefono.setShowSoftInputOnFocus(true);
                }
            }
        });

        PrimerNombre.setOnFocusChangeListener(new View.OnFocusChangeListener() {
            @Override
            public void onFocusChange(View view, boolean b) {
                hideKeyboardFrom(getContext(),root);
            }
        });
        Apellidos.setOnFocusChangeListener(new View.OnFocusChangeListener() {
            @Override
            public void onFocusChange(View view, boolean b) {
                hideKeyboardFrom(getContext(),root);
            }
        });
        Telefono.setOnFocusChangeListener(new View.OnFocusChangeListener() {
            @Override
            public void onFocusChange(View view, boolean b) {
                hideKeyboardFrom(getContext(),root);
            }
        });

        btncontinuar.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if ((!PrimerNombre.getText().toString().matches("") && !Apellidos.getText().toString().matches("") && !Telefono.getText().toString().matches(""))) {
                    Fragment driverDataDescriptionEnglish = new DriverDataDescriptionEnglish();
                    FragmentManager fragmentManager = getChildFragmentManager();
                    FragmentTransaction fragmentTransaction = fragmentManager.beginTransaction();

                    comunicator.innerFDataMethod("Nombre", PrimerNombre.getText().toString());
                    comunicator.innerFDataMethod("Apellido", Apellidos.getText().toString());
                    comunicator.innerFDataMethod("Telefono", Telefono.getText().toString());

                    fragmentTransaction.replace(R.id.fragment_driverdataenglish, driverDataDescriptionEnglish).commit();
                }
                else
                {
                    AlertDialog.Builder dialog = new AlertDialog.Builder(getContext());
                    dialog.setMessage("Please Type in Missing Fields !!!").setPositiveButton("Close", new DialogInterface.OnClickListener() {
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
                Fragment idiomaLanguage = new IdiomaLanguage();
                FragmentManager fragmentManager = getChildFragmentManager();
                FragmentTransaction fragmentTransaction = fragmentManager.beginTransaction();

                fragmentTransaction.replace(R.id.fragment_driverdataenglish, idiomaLanguage).commit();
            }
        });

        btnhome.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Fragment idiomaLanguage = new IdiomaLanguage();
                FragmentManager fragmentManager = getChildFragmentManager();
                FragmentTransaction fragmentTransaction = fragmentManager.beginTransaction();

                fragmentTransaction.replace(R.id.fragment_driverdataenglish, idiomaLanguage).commit();
            }
        });

        root.setOnTouchListener(new View.OnTouchListener() {
            @Override
            public boolean onTouch(View view, MotionEvent motionEvent) {
                hideKeyboardFrom(getContext(),root);
                return true;
            }
        });

        PrimerNombre.requestFocus();

        return root;
    }
}