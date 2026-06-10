package com.example.mobileappsignin.dao;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.SQLException;
import android.database.sqlite.SQLiteDatabase;
import android.util.Log;

import com.example.mobileappsignin.modelo.TblBranches;

import java.util.ArrayList;
import java.util.List;

public class TblBranchesDAO {
    public static final String TAG = "TblBranchesDAO";

    private SQLiteDatabase mDatabase;
    private AdminSqLiteOpenHelper mDbHelper;
    private Context mContext;

    private String[] mAllColumns = {
            AdminSqLiteOpenHelper.COLUMN_DSIDBRANCH,
            AdminSqLiteOpenHelper.COLUMN_DSBRANCHPREFIX,
            AdminSqLiteOpenHelper.COLUMN_DSBRANCHNAME,
            AdminSqLiteOpenHelper.COLUMN_DSBRANCHURL,
            AdminSqLiteOpenHelper.COLUMN_DSWAREHOUSENAME,
    };

    public TblBranchesDAO(Context context){
        this.mContext = context;
        mDbHelper = new AdminSqLiteOpenHelper(context);

        //open database
        try{
            open();
        } catch (SQLException e){
            Log.e(TAG, "Excepcion de SQL al abrir base de datos " + e.getMessage());
        }
    }

    public void open() throws SQLException{
        mDatabase = mDbHelper.getWritableDatabase();
    }

    public void close() {
        mDatabase.close();
    }

    public TblBranches createTblBranches(String BRANCHPREFIX, String BRANCHNAME, String BRANCHURL, String WAREHOUSENAME) {
        ContentValues values = new ContentValues();
        values.put(AdminSqLiteOpenHelper.COLUMN_DSBRANCHPREFIX, BRANCHPREFIX);
        values.put(AdminSqLiteOpenHelper.COLUMN_DSBRANCHNAME, BRANCHNAME);
        values.put(AdminSqLiteOpenHelper.COLUMN_DSBRANCHURL, BRANCHURL);
        values.put(AdminSqLiteOpenHelper.COLUMN_DSWAREHOUSENAME, WAREHOUSENAME);
        long insertId = mDatabase
                .insert(AdminSqLiteOpenHelper.TABLE_TBLBRANCHES, null, values);
        Cursor cursor = mDatabase.query(AdminSqLiteOpenHelper.TABLE_TBLBRANCHES, mAllColumns,
                AdminSqLiteOpenHelper.COLUMN_DSIDBRANCH + " = " + insertId, null, null,
                null, null);
        cursor.moveToFirst();
        TblBranches newTblBranch = cursorToTblBranches(cursor);
        cursor.close();
        return newTblBranch;
    }

    public void deleteTblTrips(TblBranches branch) {
        long id = branch.getId();
        System.out.println("the deleted employee has the id: " + id);
        mDatabase.delete(AdminSqLiteOpenHelper.TABLE_TBLBRANCHES, null, null);
    }

    public void clearTblBranches() {
        mDatabase.delete(AdminSqLiteOpenHelper.TABLE_TBLBRANCHES, null, null);
    }

    public List<TblBranches> getAllBranches() {
        List<TblBranches> listBranches = new ArrayList<TblBranches>();

        Cursor cursor = mDatabase.query(AdminSqLiteOpenHelper.TABLE_TBLBRANCHES, mAllColumns,
                null, null, null, null, null);

        try {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                TblBranches branches = cursorToTblBranches(cursor);
                listBranches.add(branches);
                cursor.moveToNext();
            }
        } catch (Exception e) {
            Log.d(TAG, "Error while trying to get posts from database");
        } finally {
            if (cursor != null && !cursor.isClosed()) {
                cursor.close();
            }
        }
        return listBranches;
    }

    public List<TblBranches> getTripXBranchNum(String branchpnum) {
        List<TblBranches> listBranches = new ArrayList<TblBranches>();

        Cursor cursor = mDatabase.query(AdminSqLiteOpenHelper.TABLE_TBLBRANCHES, mAllColumns,
                AdminSqLiteOpenHelper.COLUMN_DSIDBRANCH + " = ?",
                new String[] { String.valueOf(branchpnum) }, null, null, null);

        try {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                TblBranches branch = cursorToTblBranches(cursor);
                listBranches.add(branch);
                cursor.moveToNext();
            }
        } catch (Exception e) {
            Log.d(TAG, "Error while trying to get posts from database");
        } finally {
            if (cursor != null && !cursor.isClosed()) {
                cursor.close();
            }
        }
        return listBranches;
    }

    public List<TblBranches> getAllTripsxBranchID(Integer branchid) {
        List<TblBranches> listBranches = new ArrayList<>();

        Cursor cursor = mDatabase.query(AdminSqLiteOpenHelper.TABLE_TBLBRANCHES, mAllColumns,
                AdminSqLiteOpenHelper.COLUMN_DSIDBRANCH + " = ?",
                new String[] { String.valueOf(branchid) }, null, null, null);

        try {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                TblBranches branch = cursorToTblBranches(cursor);
                listBranches.add(branch);
                cursor.moveToNext();
            }
        }catch (Exception e) {
            Log.d(TAG, "Error while trying to get posts from database");
        } finally {
            if (cursor != null && !cursor.isClosed()) {
                cursor.close();
            }
        }
        return listBranches;
    }

    private TblBranches cursorToTblBranches(Cursor cursor) {
        TblBranches branch = new TblBranches();
        branch.setId(cursor.getLong(0));
        branch.setBranchPrefix(cursor.getString(1));
        branch.setBranchName (cursor.getString(2));
        branch.setBranchURL(cursor.getString(3));
        branch.setWareHouseName(cursor.getString(4));

        return branch;
    }
}
