package com.example.mobileappsignin;

import androidx.appcompat.app.AppCompatActivity;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.Fragment;

import android.content.Intent;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;

import com.example.mobileappsignin.dao.TblBranchesDAO;
import com.example.mobileappsignin.modelo.TblBranches;

import java.util.List;

public class SplashScreen extends AppCompatActivity implements FData {
    public String Nombre = "";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_splash_screen);

        com.airbnb.lottie.LottieAnimationView lottie = findViewById(R.id.lottietruck);
        lottie.setBackgroundColor(getResources().getColor(android.R.color.transparent));

        Thread thread = new Thread(){
            @Override
            public void run() {
                try{
                    sleep(5000);

                    /*CONSULTAR TABLA LOCAL SI YA SELECCIONADA LA OFICINA(BRANCH)*/
                    TblBranchesDAO Branches = new TblBranchesDAO(getBaseContext());
                    List<TblBranches> listado = Branches.getAllBranches();
                    if (listado.size()>0)
                    {
                        Fragment language = new IdiomaLanguage();
                        getSupportFragmentManager().beginTransaction().replace(R.id.fragment_frame, language, language.getClass().getSimpleName()).addToBackStack(null).commit();
                    }
                    else
                    {
                        Fragment branches = new Branches();
                        getSupportFragmentManager().beginTransaction().replace(R.id.fragment_frame, branches, branches.getClass().getSimpleName()).addToBackStack(null).commit();
                    }
                    /*************************************************************/
                }catch (Exception e){

                }
            }
        }; thread.start();

        ConstraintLayout layout = findViewById(R.id.fragment_frame);

        Button btncontinuar = layout.findViewById(R.id.btncontinue);
        btncontinuar.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Fragment language = new IdiomaLanguage();
                getSupportFragmentManager().beginTransaction().replace(R.id.fragment_frame, language, language.getClass().getSimpleName()).addToBackStack(null).commit();
                thread.interrupt();
            }
        });

        layout.setOnTouchListener(new View.OnTouchListener() {
            @Override
            public boolean onTouch(View view, MotionEvent motionEvent) {
                /*CONSULTAR TABLA LOCAL SI YA SELECCIONADA LA OFICINA(BRANCH)*/
                TblBranchesDAO Branches = new TblBranchesDAO(getBaseContext());
                List<TblBranches> listado = Branches.getAllBranches();
                if (listado.size()>0)
                {
                    Fragment language = new IdiomaLanguage();
                    getSupportFragmentManager().beginTransaction().replace(R.id.fragment_frame, language, language.getClass().getSimpleName()).addToBackStack(null).commit();
                }
                else
                {
                    Fragment branches = new Branches();
                    getSupportFragmentManager().beginTransaction().replace(R.id.fragment_frame, branches, branches.getClass().getSimpleName()).addToBackStack(null).commit();
                }
                /*************************************************************/
                thread.interrupt();
                return true;
            }
        });

        Intent i = new Intent(Intent.ACTION_MAIN);
        i.addCategory(Intent.CATEGORY_HOME);
    }

    @Override
    public void innerFDataMethod(String Variable, String Data) {
        Intent i = getIntent();
        Bundle bundle = new Bundle();
        bundle.putString(Variable, Data);
        i.putExtras(bundle);
    }
    @Override
    public String getFDataMethod(String Variable) {
        Intent i = getIntent();
        Bundle bndl = i.getExtras();
        String id = bndl.getString(Variable);
        return id;
    }
    @Override
    public boolean onKeyDown(int keyCode, KeyEvent event)
    {
        boolean result = false;
        switch (event.getKeyCode()) {
            case KeyEvent.KEYCODE_MENU:
                result = true;
                break;
            case KeyEvent.KEYCODE_VOLUME_UP:
                result = true;
                break;
            case KeyEvent.KEYCODE_VOLUME_DOWN:
                result = true;
                break;
            case KeyEvent.KEYCODE_BACK:
                result = true;
                break;
            case KeyEvent.KEYCODE_HOME:
                result = false;
                break;
            default:
                result = false;
                break;
        }
        return result;
    }
}