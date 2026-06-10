package com.example.mobileappsignin;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseExpandableListAdapter;
import android.widget.Spinner;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public class CustomExpandableListAdapterCarrier extends BaseExpandableListAdapter {
    private Context context;
    private List<String> listTitulo;
    private HashMap<String, LCarriers> expandablListDetalle;
    private String TCarrierID, TCompanyName;
    ArrayList<String> listadocarrier = new ArrayList<>();
    Spinner ddlcarrier;
    public CustomExpandableListAdapterCarrier(Context context, List<String> listTitulo, HashMap<String, LCarriers> expandablListDetalle)
    {
        this.context = context;
        this.listTitulo = listTitulo;
        this.expandablListDetalle = expandablListDetalle;
    }
    @Override
    public int getGroupCount() {
        return 0;
    }

    @Override
    public int getChildrenCount(int i) {
        return 0;
    }

    @Override
    public Object getGroup(int i) {
        return null;
    }

    @Override
    public Object getChild(int i, int i1) {
        return null;
    }

    @Override
    public long getGroupId(int i) {
        return 0;
    }

    @Override
    public long getChildId(int i, int i1) {
        return 0;
    }

    @Override
    public boolean hasStableIds() {
        return false;
    }

    @Override
    public View getGroupView(int i, boolean b, View view, ViewGroup viewGroup) {
        return null;
    }

    @Override
    public View getChildView(int i, int i1, boolean b, View view, ViewGroup viewGroup) {
        return null;
    }

    @Override
    public boolean isChildSelectable(int i, int i1) {
        return false;
    }
}
