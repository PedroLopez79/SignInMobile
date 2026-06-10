package com.example.mobileappsignin.modelo;

public class TblBranches {
    public static final String TAG = "TblBranches";
    private static final long serialVersionUID = -7406082437623008161L;

    public long mId;
    public String mBranchPrefix;
    public String mBranchName;
    public String mBranchURL;
    public String mWareHouseName;

    public TblBranches(){

    }
    public TblBranches(String mbranchprefix, String mbranchname, String mbranchurl, String mwarehousename)
    {
        this.mBranchPrefix = mbranchprefix;
        this.mBranchName = mbranchname;
        this.mBranchURL = mbranchurl;
        this.mWareHouseName = mwarehousename;
    }

    public long getId() {
        return mId;
    }
    public void setId(long mId) { this.mId = mId; }

    public String getBranchPrefix() { return mBranchPrefix; }
    public void setBranchPrefix(String mbranchprefix){ this.mBranchPrefix = mbranchprefix; }
    public String getBranchName() { return mBranchName; }
    public void setBranchName(String mbranchname) { this.mBranchName = mbranchname; }
    public String getBranchURL() { return mBranchURL; }
    public void setBranchURL(String mbranchurl) { this.mBranchURL = mbranchurl; }
    public String getWareHouseName() { return mWareHouseName; }
    public void setWareHouseName(String mwarehousename) { this.mWareHouseName = mwarehousename; }
}
