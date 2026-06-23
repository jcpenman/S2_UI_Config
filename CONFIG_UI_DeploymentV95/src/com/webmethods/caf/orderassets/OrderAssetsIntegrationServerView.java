package com.webmethods.caf.orderassets;

import java.util.Iterator;

public class OrderAssetsIntegrationServerView  extends   com.webmethods.caf.faces.bean.BasePortletPageBean {

	/**
	 * Determines if a de-serialized file is compatible with this class.
	 *
	 * Maintainers must change this value if and only if the new version
	 * of this class is not compatible with old versions. See Sun docs
	 * for <a href=http://java.sun.com/j2se/1.5.0/docs/guide/serialization/spec/version.html> 
	 * details. </a>
	 */
	private static final long serialVersionUID = 1L;
	private com.webmethods.caf.orderassets.OrderAssets orderAssets = null;
	private com.webmethods.caf.orderassets.RecordOrderAssets recordIsAssets = null;		
	private String drop_id;
	private String selectedAsset;
	private java.util.ArrayList<String[]> contentsOrderArray = null;
	private com.webmethods.caf.wsclient.bsu_config.wsd.getdropdeploymentsealedcount_wsd.GetDropDeploymentSealedCount_WSC getDropDeploymentSealedCount = null;
	private transient com.webmethods.caf.wsclient.bsu_config.wsd.getdeploymentrecordbyassettype_wsd.GetDeploymentRecordByAssetTypeIS_WSC getDeploymentRecordByAssetTypeIS = null;
	private static final String[][] INITIALIZE_PROPERTY_BINDINGS = new String[][] {
	};
	private static final String[][] CONTENTSORDERARRAY_PROPERTY_BINDINGS = new String[][] {
	};
	private static final String[][] GETDROPDEPLOYMENTSEALEDCOUNT_PROPERTY_BINDINGS = new String[][] {
		{"#{getDropDeploymentSealedCount.authCredentials.requiresAuth}", "true"},
		{"#{getDropDeploymentSealedCount.autoRefresh}", "false"},
		{"#{getDropDeploymentSealedCount.authCredentials.userName}", "#{environment[\"wsclient-username\"]}"},
		{"#{getDropDeploymentSealedCount.authCredentials.password}", "#{environment[\"wsclient-password\"]}"},
		{"#{getDropDeploymentSealedCount.endpointAddress}", "#{environment[\"wsclient-endpointAddress\"]}/ws/BSU_Config.WSD:getDropDeploymentSealedCount_WSD"},
	};
	private static final String[][] GETDEPLOYMENTRECORDBYASSETTYPEIS_PROPERTY_BINDINGS = new String[][] {
		{"#{getDeploymentRecordByAssetTypeIS.authCredentials.authenticationMethod}", "1"},
		{"#{getDeploymentRecordByAssetTypeIS.authCredentials.requiresAuth}", "true"},
		{"#{getDeploymentRecordByAssetTypeIS.endpointAddress}", "#{environment[\"wsclient-endpointAddress\"]}/ws/BSU_Config.WSD:getDeploymentRecordByAssetType_WSD"},
		{"#{getDeploymentRecordByAssetTypeIS.authCredentials.userName}", "#{environment[\"wsclient-username\"]}"},
		{"#{getDeploymentRecordByAssetTypeIS.authCredentials.password}", "#{environment[\"wsclient-password\"]}"},
		{"#{getDeploymentRecordByAssetTypeIS.autoRefresh}", "false"},
	};
	private transient com.webmethods.caf.faces.data.object.BoundPropertiesSelectItemGroupProvider deployment_is_recordsProvider = null;
	private static final String[][] DEPLOYMENT_IS_RECORDSPROVIDER_PROPERTY_BINDINGS = new String[][] {
		{"#{deployment_is_recordsProvider.rowVariable}", "deployment_record"},
		{"#{deployment_is_recordsProvider.valueBinding}", "#{deployment_record.drop_content_order_id}"},
		{"#{deployment_is_recordsProvider.labelBinding}", "#{deployment_record.filename}"},
		{"#{deployment_is_recordsProvider.array}", "#{OrderAssetsIntegrationServerView.getDeploymentRecordByAssetTypeIS.result.deployment_records}"},
	};
	private transient com.webmethods.caf.wsclient.bsu_config.wsd.updatedropcontentsorder_wsd.UpdateDropContentsOrderIS_WSC updateDropContentsOrderIS = null;
	private static final String[][] UPDATEDROPCONTENTSORDERIS_PROPERTY_BINDINGS = new String[][] {
		{"#{updateDropContentsOrderIS.authCredentials.authenticationMethod}", "1"},
		{"#{updateDropContentsOrderIS.authCredentials.requiresAuth}", "true"},
		{"#{updateDropContentsOrderIS.endpointAddress}", "#{environment[\"wsclient-endpointAddress\"]}/ws/BSU_Config.WSD:updateDropContentsOrder_WSD"},
		{"#{updateDropContentsOrderIS.authCredentials.userName}", "#{environment[\"wsclient-username\"]}"},
		{"#{updateDropContentsOrderIS.authCredentials.password}", "#{environment[\"wsclient-password\"]}"},
	};
	/**
	 * Initialize page
	 */
	public String initialize() {
		try {
		    resolveDataBinding(INITIALIZE_PROPERTY_BINDINGS, null, "initialize", true, false);

			return OUTCOME_OK;
		} catch (Exception e) {
			error(e);
			log(e);
			return OUTCOME_ERROR; 
		}	
	}
		
	public com.webmethods.caf.orderassets.OrderAssets getOrderAssets()  {
		if (orderAssets == null) {
		    orderAssets = (com.webmethods.caf.orderassets.OrderAssets)resolveExpression("#{OrderAssets}");
		}
		return orderAssets;
	}

	public String getDrop_id()  {
		
		return drop_id;
	}

	public void setDrop_id(String drop_id)  {
		this.drop_id = drop_id;
	}

	public String getSelectedAsset()  {
		
		return selectedAsset;
	}

	public void setSelectedAsset(String selectedAsset)  {
		this.selectedAsset = selectedAsset;
	}

	public java.util.ArrayList<String[]> getContentsOrderArray()  {
		if (contentsOrderArray == null) {
			contentsOrderArray = new java.util.ArrayList<String[]>();
		}
	
	    resolveDataBinding(CONTENTSORDERARRAY_PROPERTY_BINDINGS, contentsOrderArray, "contentsOrderArray", false, false);
		return contentsOrderArray;
	}

	public void setContentsOrderArray(java.util.ArrayList<String[]> contentsOrderArray)  {
		this.contentsOrderArray = contentsOrderArray;
	}

	public com.webmethods.caf.wsclient.bsu_config.wsd.getdropdeploymentsealedcount_wsd.GetDropDeploymentSealedCount_WSC getGetDropDeploymentSealedCount()  {
		if (getDropDeploymentSealedCount == null) {
		    getDropDeploymentSealedCount = (com.webmethods.caf.wsclient.bsu_config.wsd.getdropdeploymentsealedcount_wsd.GetDropDeploymentSealedCount_WSC)resolveExpression("#{GetDropDeploymentSealedCount}");
		}
	
	    resolveDataBinding(GETDROPDEPLOYMENTSEALEDCOUNT_PROPERTY_BINDINGS, getDropDeploymentSealedCount, "getDropDeploymentSealedCount", false, false);
		return getDropDeploymentSealedCount;
	}

	public com.webmethods.caf.wsclient.bsu_config.wsd.getdeploymentrecordbyassettype_wsd.GetDeploymentRecordByAssetTypeIS_WSC getGetDeploymentRecordByAssetTypeIS()  {
		if (getDeploymentRecordByAssetTypeIS == null) {
		    getDeploymentRecordByAssetTypeIS = (com.webmethods.caf.wsclient.bsu_config.wsd.getdeploymentrecordbyassettype_wsd.GetDeploymentRecordByAssetTypeIS_WSC)resolveExpression("#{GetDeploymentRecordByAssetTypeIS}");
		}
	
	    resolveDataBinding(GETDEPLOYMENTRECORDBYASSETTYPEIS_PROPERTY_BINDINGS, getDeploymentRecordByAssetTypeIS, "getDeploymentRecordByAssetTypeIS", false, false);
		return getDeploymentRecordByAssetTypeIS;
	}

	public com.webmethods.caf.faces.data.object.BoundPropertiesSelectItemGroupProvider getDeployment_is_recordsProvider()  {
		if (deployment_is_recordsProvider == null) {
		    deployment_is_recordsProvider = (com.webmethods.caf.faces.data.object.BoundPropertiesSelectItemGroupProvider)resolveExpression("#{Deployment_is_recordsProvider}");
		}
	
	    resolveDataBinding(DEPLOYMENT_IS_RECORDSPROVIDER_PROPERTY_BINDINGS, deployment_is_recordsProvider, "deployment_is_recordsProvider", false, false);
		return deployment_is_recordsProvider;
	}

	public String upOrderAssetsAction() {
		
		stepUpOrderList(this.getSelectedAsset());	// Step up the list
		
		return OUTCOME_OK;
	}

	public String downOrderAssetsAction() {
			
		stepDownOrderList(this.getSelectedAsset()); // Step down the list
		
		return OUTCOME_OK;
	}

	public String confirmAction() {
		
		Iterator<String[]> itAssets = recordIsAssets.getAssets().iterator();
		
		while (itAssets.hasNext()){
			String[] asset = itAssets.next();		
			this.updateAssetOrder(asset);			
		}
		
		return OUTCOME_OK;
	}

	@Override
	protected void beforeRenderResponse() {		
		
	    this.getGetDropDeploymentSealedCount().refresh();
	    
	    if(!this.getGetDropDeploymentSealedCount().getResult().getSealed_count().equals("0")){
	
			this.getGetDeploymentRecordByAssetTypeIS().getParameters().getGetDeploymentRecordByAssetType().setAssetType("IS");    
	        this.getGetDeploymentRecordByAssetTypeIS().refresh();
	        
	        this.setDrop_id(this.getGetDeploymentRecordByAssetTypeIS().getResult().getDrop_id());
	        int orderLen = Integer.parseInt(this.getGetDeploymentRecordByAssetTypeIS().getResult().getTotalDeploymentRecords());
	        
	        this.setContentsOrderArray(null);
	        
	        for (int i = 0 ; i < orderLen; i++){    
	        
	        	String file = this.getGetDeploymentRecordByAssetTypeIS().getResult().getDeployment_records()[i].getFilename();
	        	String contentsOrderId = this.getGetDeploymentRecordByAssetTypeIS().getResult().getDeployment_records()[i].getDrop_content_order_id();
	        	String orderId = this.getGetDeploymentRecordByAssetTypeIS().getResult().getDeployment_records()[i].getDeploy_order();
	        	String contentsId = this.getGetDeploymentRecordByAssetTypeIS().getResult().getDeployment_records()[i].getContents_id();
	        	String[] contentsArray = {file, contentsOrderId, orderId, this.getDrop_id(), contentsId};
	        	this.getContentsOrderArray().add(contentsArray);
	        	contentsArray = null;        	
	        }      
	
	        if (recordIsAssets == null) {        
	        	
	        	recordIsAssets =  new com.webmethods.caf.orderassets.RecordOrderAssets(); 
	    		Iterator<String[]> itAssets = this.getContentsOrderArray().iterator();
	    		
	    		while (itAssets.hasNext()){
	    			String[] asset = itAssets.next();    		
	            	String[] newArray = {asset[0], asset[1], asset[2], asset[3], asset[4]};    			    			
	            	recordIsAssets.addAsset(newArray);            	
	    		}   
	        }             	
	    }				
		                  
		super.beforeRenderResponse();
	}

	/**
	 * Steps Asset down the way
	 * @param drop_content_order_id
	 */
	private void stepDownOrderList(String drop_content_order_id) {
		
		String[] previousAsset = new String[5];
		String previousOrderId = "";
		boolean found = false;
		
		Iterator<String[]> orderIt = this.getContentsOrderArray().iterator();											

		while(orderIt.hasNext()) {
			
			 String[] currentAsset = orderIt.next();
			 						 
			 if(found) { // Switch order
				 previousOrderId = previousAsset[2];
				 previousAsset[2] = currentAsset[2];
				 currentAsset[2] = previousOrderId; 
				 this.updateAssetOrder(currentAsset);
				 this.updateAssetOrder(previousAsset);
				 break;				 
			 } else {
				 if (currentAsset[1].equalsIgnoreCase(drop_content_order_id)) {	
					 found = true;
					 previousAsset = this.createStringOrderArray(currentAsset);					  
				 } 				 
			 }			 		
		}
	}
	
	/**
	 * Steps Asset up the way
	 * @param drop_content_order_id
	 */
	private void stepUpOrderList(String drop_content_order_id) {
	
		String [] previousAsset = new String[5];		
		String previousOrderId = "";
		
		Iterator<String[]> orderIt = this.getContentsOrderArray().iterator();											
	
		int count = 0;
		while(orderIt.hasNext()) {
						
			String[] currentAsset = orderIt.next();						
			
			if (currentAsset[1].equalsIgnoreCase(drop_content_order_id)) {					
				
				if(count == 0) { // Exit if first asset has been selected
					break;
				} else { // Switch order
					previousOrderId = previousAsset[2];
					previousAsset[2] = currentAsset[2];	
					currentAsset[2] = previousOrderId; 
					this.updateAssetOrder(currentAsset);
					this.updateAssetOrder(previousAsset);
					break;						
					
				}				
			
			}
			previousAsset = this.createStringOrderArray(currentAsset);
			count++;	
		}	
	}

	/**
	 * UpdateAssetOrder takes a string array and updates the drop contents order
	 * @param newerList
	 */
	private void updateAssetOrder(String[] newerList) {
		
		this.getUpdateDropContentsOrderIS().getParameters().getUpdateDropContentsOrder().setContents_id_in(newerList[4]);		
		this.getUpdateDropContentsOrderIS().getParameters().getUpdateDropContentsOrder().setDeploy_order_in(newerList[2]);
		this.getUpdateDropContentsOrderIS().getParameters().getUpdateDropContentsOrder().setDrop_content_order_id_in(newerList[1]);
		this.getUpdateDropContentsOrderIS().getParameters().getUpdateDropContentsOrder().setDrop_id_in(newerList[3]);
		this.getUpdateDropContentsOrderIS().refresh();
		
	}	

	/**
	 * 
	 * @param orderList
	 * @return returns an array list. Used to get round the 'by reference' problem with arrays. 
	 */
	private String [] createStringOrderArray( String[] orderList) {
		
		String[] asset = {orderList[0], orderList[1], orderList[2], orderList[3], orderList[4]};		
		return asset;
	}

	public com.webmethods.caf.wsclient.bsu_config.wsd.updatedropcontentsorder_wsd.UpdateDropContentsOrderIS_WSC getUpdateDropContentsOrderIS()  {
		if (updateDropContentsOrderIS == null) {
		    updateDropContentsOrderIS = (com.webmethods.caf.wsclient.bsu_config.wsd.updatedropcontentsorder_wsd.UpdateDropContentsOrderIS_WSC)resolveExpression("#{UpdateDropContentsOrderIS}");
		}
	
	    resolveDataBinding(UPDATEDROPCONTENTSORDERIS_PROPERTY_BINDINGS, updateDropContentsOrderIS, "updateDropContentsOrderIS", false, false);
		return updateDropContentsOrderIS;
	}

	
}