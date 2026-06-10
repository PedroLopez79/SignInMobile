package com.example.mobileappsignin.dao;

import android.content.Context;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
import android.util.Log;

import androidx.annotation.Nullable;

public class AdminSqLiteOpenHelper extends SQLiteOpenHelper {
    private static final String TAG = "AdminSqLiteOpenHelper";

    //columnas tblTrips
    public static final String TABLE_TBLBRANCHES     = "TblBranches";
    public static final String COLUMN_DSIDBRANCH           = "IDBRANCH";
    public static final String COLUMN_DSBRANCHPREFIX       = "BRANCHPREFIX";
    public static final String COLUMN_DSBRANCHNAME         = "BRANCHNAME";
    public static final String COLUMN_DSBRANCHURL          = "BRANCHURL";
    public static final String COLUMN_DSWAREHOUSENAME      = "WAREHOUSENAME";

    private static final String SQL_CREATE_TABLE_BRANCHES = "CREATE TABLE " + TABLE_TBLBRANCHES + " ("
            + COLUMN_DSIDBRANCH      + " INTEGER PRIMARY KEY AUTOINCREMENT, "
            + COLUMN_DSBRANCHPREFIX      + " TEXT, "
            + COLUMN_DSBRANCHNAME        + " TEXT, "
            + COLUMN_DSBRANCHURL         + " TEXT, "
            + COLUMN_DSWAREHOUSENAME     + " TEXT "
            + ");";

    private static final String DATABASENAME = "MFLDB.db";
    private static final int DATABASE_VERSION= 1;

    public AdminSqLiteOpenHelper(@Nullable Context context, @Nullable String name, @Nullable SQLiteDatabase.CursorFactory factory, int version) {
        super(context, DATABASENAME, factory, DATABASE_VERSION);
    }

    public AdminSqLiteOpenHelper(Context context)
    {
        super(context, DATABASENAME, null, DATABASE_VERSION);
    }

    @Override
    public void onCreate(SQLiteDatabase sqLiteDatabase) {
        try {
            sqLiteDatabase.execSQL(SQL_CREATE_TABLE_BRANCHES);
        }
        catch(IllegalArgumentException e)
        {
            String mensaje = e.getMessage();
        }
    }

    @Override
    public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        Log.w(TAG,
                "Upgrading the database from version " + oldVersion + " to "+ newVersion);
        // clear all data
        db.execSQL("DROP TABLE IF EXISTS " + TABLE_TBLBRANCHES);
        // recreate the tables
        onCreate(db);
    }
}
