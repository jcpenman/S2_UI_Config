/**
 * 
 */
package com.webmethods.caf.sealdropdeployment;

/**
 * @author BSU-User
 *
 */

public class SealDropDeploymentDefaultviewView  extends   com.webmethods.caf.faces.bean.BasePageBean {

	/**
	 * Determines if a de-serialized file is compatible with this class.
	 *
	 * Maintainers must change this value if and only if the new version
	 * of this class is not compatible with old versions. See Sun docs
	 * for <a href=http://java.sun.com/j2se/1.5.0/docs/guide/serialization/spec/version.html> 
	 * details. </a>
	 */
	private static final long serialVersionUID = 1L;
	private static final String[][] INITIALIZE_PROPERTY_BINDINGS = new String[][] {
	};
	private transient com.webmethods.caf.sealdropdeployment.SealDropDeployment sealDropDeployment = null;
	private transient com.webmethods.caf.wsclient.bsu_config.wsd.getdropdeploymentsealedcount_wsd.GetDropDeploymentSealedCount_WSC getDropDeploymentSealedCount = null;
	private transient com.webmethods.caf.wsclient.bsu_config.wsd.getdropdeploymentrecord_wsd.GetDropDeploymentRecord_WSC getDropDeploymentRecord = null;
	private transient com.webmethods.caf.wsclient.bsu_config.wsd.updatedropdeployment_wsd.UpdateDropDeployment_WSC updateDropDeployment = null;
	
	
	private static final String[][] GETDROPDEPLOYMENTSEALEDCOUNT_PROPERTY_BINDINGS = new String[][] {
		{"#{getDropDeploymentSealedCount.authCredentials.authenticationMethod}", "1"},
		{"#{getDropDeploymentSealedCount.authCredentials.requiresAuth}", "true"},
		{"#{getDropDeploymentSealedCount.autoRefresh}", "false"},
		{"#{getDropDeploymentSealedCount.endpointAddress}", "#{environment[\"wsclient-endpointAddress\"]}/ws/BSU_Config.WSD:getDropDeploymentSealedCount_WSD"},
		{"#{getDropDeploymentSealedCount.authCredentials.userName}", "#{environment[\"wsclient-username\"]}"},
		{"#{getDropDeploymentSealedCount.authCredentials.password}", "#{environment[\"wsclient-password\"]}"},
	};

	private static final String[][] GETDROPDEPLOYMENTRECORD_PROPERTY_BINDINGS = new String[][] {
		{"#{getDropDeploymentRecord.authCredentials.authenticationMethod}", "1"},
		{"#{getDropDeploymentRecord.authCredentials.requiresAuth}", "true"},
		{"#{getDropDeploymentRecord.autoRefresh}", "false"},
		{"#{getDropDeploymentRecord.endpointAddress}", "#{environment[\"wsclient-endpointAddress\"]}/ws/BSU_Config.WSD:getDropDeploymentRecord_WSD"},
		{"#{getDropDeploymentRecord.authCredentials.userName}", "#{environment[\"wsclient-username\"]}"},
		{"#{getDropDeploymentRecord.authCredentials.password}", "#{environment[\"wsclient-password\"]}"},
	};
	
	private java.lang.Boolean dropExists;
	private java.lang.String drop_id;
	private java.lang.String deployment_description;
	private java.lang.String success_message;
	private static final String[][] UPDATEDROPDEPLOYMENT_PROPERTY_BINDINGS = new String[][] {
		{"#{updateDropDeployment.authCredentials.authenticationMethod}", "1"},
		{"#{updateDropDeployment.authCredentials.requiresAuth}", "true"},
		{"#{updateDropDeployment.autoRefresh}", "false"},
		{"#{updateDropDeployment.endpointAddress}", "#{environment[\"wsclient-endpointAddress\"]}/ws/BSU_Config.WSD:updateDropDeployment_WSD"},
		{"#{updateDropDeployment.authCredentials.userName}", "#{environment[\"wsclient-username\"]}"},
		{"#{updateDropDeployment.authCredentials.password}", "#{environment[\"wsclient-password\"]}"},
		{"#{updateDropDeployment.parameters.updateDropDeployment.user_in}", "#{facesContext.externalContext.userPrincipal.name}"},
		{"#{updateDropDeployment.parameters.updateDropDeployment.drop_id_in}", "#{SealDropDeploymentDefaultviewView.drop_id}"},
		{"#{updateDropDeployment.parameters.updateDropDeployment.discription_in}", "#{SealDropDeploymentDefaultviewView.getDropDeploymentRecord.result.assetDeploymentInfo.description}"},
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

	public com.webmethods.caf.sealdropdeployment.SealDropDeployment getSealDropDeployment()  {
		if (sealDropDeployment == null) {
		    sealDropDeployment = (com.webmethods.caf.sealdropdeployment.SealDropDeployment)resolveExpression("#{SealDropDeployment}");
		}
		return sealDropDeployment;
	}
	
	public com.webmethods.caf.wsclient.bsu_config.wsd.getdropdeploymentsealedcount_wsd.GetDropDeploymentSealedCount_WSC getGetDropDeploymentSealedCount()  {
		if (getDropDeploymentSealedCount == null) {
		    getDropDeploymentSealedCount = (com.webmethods.caf.wsclient.bsu_config.wsd.getdropdeploymentsealedcount_wsd.GetDropDeploymentSealedCount_WSC)resolveExpression("#{GetDropDeploymentSealedCount}");
		}
	
	    resolveDataBinding(GETDROPDEPLOYMENTSEALEDCOUNT_PROPERTY_BINDINGS, getDropDeploymentSealedCount, "getDropDeploymentSealedCount", false, false);
		return getDropDeploymentSealedCount;
	}

	public com.webmethods.caf.wsclient.bsu_config.wsd.getdropdeploymentrecord_wsd.GetDropDeploymentRecord_WSC getGetDropDeploymentRecord()  {
		if (getDropDeploymentRecord == null) {
		    getDropDeploymentRecord = (com.webmethods.caf.wsclient.bsu_config.wsd.getdropdeploymentrecord_wsd.GetDropDeploymentRecord_WSC)resolveExpression("#{GetDropDeploymentRecord}");
		}
	
	    resolveDataBinding(GETDROPDEPLOYMENTRECORD_PROPERTY_BINDINGS, getDropDeploymentRecord, "getDropDeploymentRecord", false, false);
		return getDropDeploymentRecord;
	}
	
	public com.webmethods.caf.wsclient.bsu_config.wsd.updatedropdeployment_wsd.UpdateDropDeployment_WSC getUpdateDropDeployment()  {
		if (updateDropDeployment == null) {
		    updateDropDeployment = (com.webmethods.caf.wsclient.bsu_config.wsd.updatedropdeployment_wsd.UpdateDropDeployment_WSC)resolveExpression("#{UpdateDropDeployment}");
		}
	
	    resolveDataBinding(UPDATEDROPDEPLOYMENT_PROPERTY_BINDINGS, updateDropDeployment, "updateDropDeployment", false, false);
		return updateDropDeployment;
	}

	public java.lang.Boolean getDropExists()  {
		
		return dropExists;
	}

	public void setDropExists(java.lang.Boolean dropExists)  {
		this.dropExists = dropExists;
	}

	public java.lang.String getDrop_id()  {
		
		return drop_id;
	}

	public void setDrop_id(java.lang.String drop_id)  {
		this.drop_id = drop_id;
	}

	public java.lang.String getDeployment_description()  {
		
		return deployment_description;
	}

	public void setDeployment_description(java.lang.String deployment_description)  {
		this.deployment_description = deployment_description;
	}

	public java.lang.String getSuccess_message()  {
		
		return success_message;
	}

	public void setSuccess_message(java.lang.String success_message)  {
		this.success_message = success_message;
	}
	
	@Override
	protected void beforeRenderResponse() {
		this.getGetDropDeploymentRecord().refresh();
		this.getGetDropDeploymentSealedCount().refresh();
		
		if(this.getGetDropDeploymentRecord().getResult().getAssetDeploymentInfo().getDrop_id()== null){
			this.setDeployment_description("No drop deployment available to be sealed.");
			this.setDropExists(false);			
		} else {			
			this.setDrop_id(this.getGetDropDeploymentRecord().getResult().getAssetDeploymentInfo().getDrop_id());		
			this.setDeployment_description(this.getGetDropDeploymentRecord().getResult().getAssetDeploymentInfo().getDescription());
			this.setSuccess_message("Press the 'Seal' button to seal deployment " + this.getDrop_id());
			this.setDropExists(true);
		}
	
		super.beforeRenderResponse();
	}
	
	public String sealAction() {
	    
		 this.getUpdateDropDeployment().getParameters().getUpdateDropDeployment().setContains_db(convertBooleanValue(this.getGetDropDeploymentRecord().getResult().getAssetDeploymentInfo().isContains_db()));
		 this.getUpdateDropDeployment().getParameters().getUpdateDropDeployment().setContains_is(convertBooleanValue(this.getGetDropDeploymentRecord().getResult().getAssetDeploymentInfo().isContains_is()));
		 this.getUpdateDropDeployment().getParameters().getUpdateDropDeployment().setContains_mws(convertBooleanValue(this.getGetDropDeploymentRecord().getResult().getAssetDeploymentInfo().isContains_mws()));
		 this.getUpdateDropDeployment().getParameters().getUpdateDropDeployment().setContains_wiring(convertBooleanValue(this.getGetDropDeploymentRecord().getResult().getAssetDeploymentInfo().isContains_wiring()));
		 this.getUpdateDropDeployment().getParameters().getUpdateDropDeployment().setValid(convertBooleanValue(this.getGetDropDeploymentRecord().getResult().getAssetDeploymentInfo().isValid()));
		 this.getUpdateDropDeployment().getParameters().getUpdateDropDeployment().setSealed("Y");
		 this.getUpdateDropDeployment().refresh();
		 log("***************************EJW refreshed ");
		 if(this.getUpdateDropDeployment().getResult().isError_boolean()){
			 this.setSuccess_message("Unable to seal deployment " + this.getDrop_id());
		 } else {
			 this.setSuccess_message("Deployment Drop '" + this.getGetDropDeploymentRecord().getResult().getAssetDeploymentInfo().getDrop_id() + "' has successfully been sealed.");
		 }
		 		
		 return OUTCOME_OK;
	}

	private String convertBooleanValue(boolean bool_val) {
		
		if(bool_val){
			return "Y";
		} else {
			return "N";
		}	

	}

	
}