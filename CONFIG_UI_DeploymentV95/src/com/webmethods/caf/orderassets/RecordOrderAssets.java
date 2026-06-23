package com.webmethods.caf.orderassets;

import java.util.ArrayList;

public class RecordOrderAssets {
	
	private ArrayList<String[]> assets = new ArrayList<String[]>();
	
	public RecordOrderAssets() {
		super();		
	}

	public ArrayList<String[]> getAssets() {
		return assets;
	}

	public void setAssets(ArrayList<String[]> assets) {
		this.assets = assets;
	}

	public void addAsset(String[] Asset) {		
		this.assets.add(Asset);		
	}

}
