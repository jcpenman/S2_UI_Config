package com.webmethods.caf.orderassets;

import java.util.ArrayList;
import java.util.Iterator;

public class OrderAssetsdatabaseView  extends   com.webmethods.caf.faces.bean.BasePortletPageBean {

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
	private String drop_id;
	private String selectedAsset;
	private com.webmethods.caf.orderassets.RecordOrderAssets recordAssets = null;
	private java.util.ArrayList<String[]> contentsOrderArray = null;
	private com.webmethods.caf.wsclient.bsu_config.wsd.getdeploymentrecordbyassettype_wsd.GetDeploymentRecordByAssetType_WSC getDeploymentRecordByAssetType = null;
	private com.webmethods.caf.wsclient.bsu_config.wsd.getdropdeploymentsealedcount_wsd.GetDropDeploymentSealedCount_WSC getDropDeploymentSealedCount = null;
	private transient com.webmethods.caf.faces.data.object.BoundPropertiesSelectItemGroupProvider deployment_recordsProvider = null;
	private static final String[][] INITIALIZE_PROPERTY_BINDINGS = new String[][] {
	};
	private static final String[][] CONTENTSORDERARRAY_PROPERTY_BINDINGS = new String[][] {
	};
	private static final String[][] GETDROPDEPLOYMENTSEALEDCOUNT_PROPERTY_BINDINGS = new String[][] {
		{"#{getDropDeploymentSealedCount.authCredentials.requiresAuth}", "true"},
		{"#{getDropDeploymentSealedCount.autoRefresh}", "false"},
		{"#{getDropDeploymentSealedCount.endpointAddress}", "#{environment[\"wsclient-endpointAddress\"]}/ws/BSU_Config.WSD:getDropDeploymentSealedCount_WSD"},
		{"#{getDropDeploymentSealedCount.authCredentials.userName}", "#{environment[\"wsclient-username\"]}"},
		{"#{getDropDeploymentSealedCount.authCredentials.password}", "#{environment[\"wsclient-password\"]}"},
	};
	private static final String[][] GETDEPLOYMENTRECORDBYASSETTYPE_PROPERTY_BINDINGS = new String[][] {
		{"#{getDeploymentRecordByAssetType.authCredentials.requiresAuth}", "true"},
		{"#{getDeploymentRecordByAssetType.socketTimeout}", "300000"},
		{"#{getDeploymentRecordByAssetType.autoRefresh}", "false"},
		{"#{getDeploymentRecordByAssetType.endpointAddress}", "#{environment[\"wsclient-endpointAddress\"]}/ws/BSU_Config.WSD:getDeploymentRecordByAssetType_WSD"},
		{"#{getDeploymentRecordByAssetType.authCredentials.userName}", "#{environment[\"wsclient-username\"]}"},
		{"#{getDeploymentRecordByAssetType.authCredentials.password}", "#{environment[\"wsclient-password\"]}"},
	};
	private static final String[][] DEPLOYMENT_RECORDSPROVIDER_PROPERTY_BINDINGS = new String[][] {
		{"#{deployment_recordsProvider.rowVariable}", "deployment_record"},
		{"#{deployment_recordsProvider.valueBinding}", "#{deployment_record.drop_content_order_id}"},
		{"#{deployment_recordsProvider.labelBinding}", "#{deployment_record.filename}"},
		{"#{deployment_recordsProvider.array}", "#{OrderAssetsdatabaseView.getDeploymentRecordByAssetType.result.deployment_records}"},
	};
	private transient com.webmethods.caf.wsclient.bsu_config.wsd.updatedropcontentsorder_wsd.UpdateDropContentsOrderDB_WSC updateDropContentsOrderDB = null;
	private static final String[][] UPDATEDROPCONTENTSORDERDB_PROPERTY_BINDINGS = new String[][] {
		{"#{updateDropContentsOrderDB.authCredentials.authenticationMethod}", "1"},
		{"#{updateDropContentsOrderDB.authCredentials.requiresAuth}", "true"},
		{"#{updateDropContentsOrderDB.endpointAddress}", "#{environment[\"wsclient-endpointAddress\"]}/ws/BSU_Config.WSD:updateDropContentsOrder_WSD"},
		{"#{updateDropContentsOrderDB.authCredentials.userName}", "#{environment[\"wsclient-username\"]}"},
		{"#{updateDropContentsOrderDB.authCredentials.password}", "#{environment[\"wsclient-password\"]}"},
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

	public ArrayList<String[]> getContentsOrderArray()  {
		if (contentsOrderArray == null) {
			contentsOrderArray = new ArrayList<String[]>();
		}
	
	    resolveDataBinding(CONTENTSORDERARRAY_PROPERTY_BINDINGS, contentsOrderArray, "contentsOrderArray", false, false);
		return contentsOrderArray;
	}

	public void setContentsOrderArray(ArrayList<String[]> contentsOrderArray)  {
		this.contentsOrderArray = contentsOrderArray;
	}

	public com.webmethods.caf.wsclient.bsu_config.wsd.getdropdeploymentsealedcount_wsd.GetDropDeploymentSealedCount_WSC getGetDropDeploymentSealedCount()  {
		if (getDropDeploymentSealedCount == null) {
		    getDropDeploymentSealedCount = (com.webmethods.caf.wsclient.bsu_config.wsd.getdropdeploymentsealedcount_wsd.GetDropDeploymentSealedCount_WSC)resolveExpression("#{GetDropDeploymentSealedCount}");
		}
	
	    resolveDataBinding(GETDROPDEPLOYMENTSEALEDCOUNT_PROPERTY_BINDINGS, getDropDeploymentSealedCount, "getDropDeploymentSealedCount", false, false);
		return getDropDeploymentSealedCount;
	}

	public com.webmethods.caf.wsclient.bsu_config.wsd.getdeploymentrecordbyassettype_wsd.GetDeploymentRecordByAssetType_WSC getGetDeploymentRecordByAssetType()  {
		if (getDeploymentRecordByAssetType == null) {
		    getDeploymentRecordByAssetType = (com.webmethods.caf.wsclient.bsu_config.wsd.getdeploymentrecordbyassettype_wsd.GetDeploymentRecordByAssetType_WSC)resolveExpression("#{GetDeploymentRecordByAssetType}");
		}
	
	    resolveDataBinding(GETDEPLOYMENTRECORDBYASSETTYPE_PROPERTY_BINDINGS, getDeploymentRecordByAssetType, "getDeploymentRecordByAssetType", false, false);
		return getDeploymentRecordByAssetType;
	}
	
	public com.webmethods.caf.faces.data.object.BoundPropertiesSelectItemGroupProvider getDeployment_recordsProvider()  {
		if (deployment_recordsProvider == null) {
		    deployment_recordsProvider = (com.webmethods.caf.faces.data.object.BoundPropertiesSelectItemGroupProvider)resolveExpression("#{Deployment_recordsProvider}");
		}
	
	    resolveDataBinding(DEPLOYMENT_RECORDSPROVIDER_PROPERTY_BINDINGS, deployment_recordsProvider, "deployment_recordsProvider", false, false);
		return deployment_recordsProvider;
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
	    
		Iterator<String[]> itAssets = recordAssets.getAssets().iterator();
		
		while (itAssets.hasNext()){
			String[] asset = itAssets.next();		
			this.updateAssetOrder(asset);			
		}
		
		return OUTCOME_OK;
	}

	@Override
	protected void beforeRenderResponse() {
		super.beforeRenderResponse();
        this.getGetDropDeploymentSealedCount().refresh();
        if(!this.getGetDropDeploymentSealedCount().getResult().getSealed_count().equals("0")){
            this.getGetDeploymentRecordByAssetType().getParameters().getGetDeploymentRecordByAssetType().setAssetType("DB");   
            this.getGetDeploymentRecordByAssetType().refresh();        	
        	this.setDrop_id(this.getGetDeploymentRecordByAssetType().getResult().getDrop_id());
            int orderLen = Integer.parseInt(this.getGetDeploymentRecordByAssetType().getResult().getTotalDeploymentRecords());                       
            this.setContentsOrderArray(null);
            for (int i = 0 ; i < orderLen; i++){    
            	String file = this.getGetDeploymentRecordByAssetType().getResult().getDeployment_records()[i].getFilename();
            	String contentsOrderId = this.getGetDeploymentRecordByAssetType().getResult().getDeployment_records()[i].getDrop_content_order_id();
            	String orderId = this.getGetDeploymentRecordByAssetType().getResult().getDeployment_records()[i].getDeploy_order();
            	String contentsId = this.getGetDeploymentRecordByAssetType().getResult().getDeployment_records()[i].getContents_id();
            	String[] contentsArray = {file, contentsOrderId, orderId, this.getDrop_id(), contentsId};
            	this.getContentsOrderArray().add(contentsArray);
            	contentsArray = null;        	
            }
            if (recordAssets == null) {        
            	recordAssets =  new com.webmethods.caf.orderassets.RecordOrderAssets(); 
        		Iterator<String[]> itAssets = this.getContentsOrderArray().iterator();
        		while (itAssets.hasNext()){
        			String[] asset = itAssets.next();    		
                	String[] newArray = {asset[0], asset[1], asset[2], this.getDrop_id(), asset[4]};    			    			
                	recordAssets.addAsset(newArray);            	
        		}   
            }          	
        }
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
		
		this.getUpdateDropContentsOrderDB().getParameters().getUpdateDropContentsOrder().setContents_id_in(newerList[4]);
		this.getUpdateDropContentsOrderDB().getParameters().getUpdateDropContentsOrder().setDeploy_order_in(newerList[2]);
		this.getUpdateDropContentsOrderDB().getParameters().getUpdateDropContentsOrder().setDrop_content_order_id_in(newerList[1]);
		this.getUpdateDropContentsOrderDB().getParameters().getUpdateDropContentsOrder().setDrop_id_in(newerList[3]);	
		this.getUpdateDropContentsOrderDB().refresh();
		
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

	public com.webmethods.caf.wsclient.bsu_config.wsd.updatedropcontentsorder_wsd.UpdateDropContentsOrderDB_WSC getUpdateDropContentsOrderDB()  {
		if (updateDropContentsOrderDB == null) {
		    updateDropContentsOrderDB = (com.webmethods.caf.wsclient.bsu_config.wsd.updatedropcontentsorder_wsd.UpdateDropContentsOrderDB_WSC)resolveExpression("#{UpdateDropContentsOrderDB}");
		}
	
	    resolveDataBinding(UPDATEDROPCONTENTSORDERDB_PROPERTY_BINDINGS, updateDropContentsOrderDB, "updateDropContentsOrderDB", false, false);
		return updateDropContentsOrderDB;
	}

	
}










