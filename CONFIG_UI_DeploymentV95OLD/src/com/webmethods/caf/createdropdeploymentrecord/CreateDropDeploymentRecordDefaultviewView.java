/**
 * 
 */
package com.webmethods.caf.createdropdeploymentrecord;

import javax.faces.context.FacesContext;

/**
 * @author BSU-User
 *
 */

public class CreateDropDeploymentRecordDefaultviewView  extends   com.webmethods.caf.faces.bean.BasePageBean {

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
	private transient com.webmethods.caf.createdropdeploymentrecord.CreateDropDeploymentRecord createDropDeploymentRecord = null;
	private transient com.webmethods.caf.wsclient.bsu_config.wsd.createdeploymentrecord_wsd.CreateDeploymentRecord_WSC createDeploymentRecord = null;
	private transient com.webmethods.caf.wsclient.bsu_config.wsd.getdropdeploymentsealedcount_wsd.GetDropDeploymentSealedCount_WSC getDropDeploymentSealedCount = null;
	private java.lang.String userName;
	private java.lang.String sealedDropCount;
	private static final String[][] CREATEDEPLOYMENTRECORD_PROPERTY_BINDINGS = new String[][] {
		{"#{createDeploymentRecord.authCredentials.authenticationMethod}", "1"},
		{"#{createDeploymentRecord.authCredentials.requiresAuth}", "true"},
		{"#{createDeploymentRecord.autoRefresh}", "false"},
		{"#{createDeploymentRecord.endpointAddress}", "#{environment[\"wsclient-endpointAddress\"]}/ws/BSU_Config.WSD:createDeploymentRecord_WSD"},
		{"#{createDeploymentRecord.authCredentials.userName}", "#{environment[\"wsclient-username\"]}"},
		{"#{createDeploymentRecord.authCredentials.password}", "#{environment[\"wsclient-password\"]}"},
	};
	private static final String[][] GETDROPDEPLOYMENTSEALEDCOUNT_PROPERTY_BINDINGS = new String[][] {
		{"#{getDropDeploymentSealedCount.authCredentials.requiresAuth}", "true"},
		{"#{getDropDeploymentSealedCount.autoRefresh}", "false"},
		{"#{getDropDeploymentSealedCount.endpointAddress}", "#{environment[\"wsclient-endpointAddress\"]}/ws/BSU_Config.WSD:getDropDeploymentSealedCount_WSD"},
		{"#{getDropDeploymentSealedCount.authCredentials.userName}", "#{environment[\"wsclient-username\"]}"},
		{"#{getDropDeploymentSealedCount.authCredentials.password}", "#{environment[\"wsclient-password\"]}"},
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

	public com.webmethods.caf.createdropdeploymentrecord.CreateDropDeploymentRecord getCreateDropDeploymentRecord()  {
		if (createDropDeploymentRecord == null) {
		    createDropDeploymentRecord = (com.webmethods.caf.createdropdeploymentrecord.CreateDropDeploymentRecord)resolveExpression("#{CreateDropDeploymentRecord}");
		}
		return createDropDeploymentRecord;
	}

	public com.webmethods.caf.wsclient.bsu_config.wsd.createdeploymentrecord_wsd.CreateDeploymentRecord_WSC getCreateDeploymentRecord()  {
		if (createDeploymentRecord == null) {
		    createDeploymentRecord = (com.webmethods.caf.wsclient.bsu_config.wsd.createdeploymentrecord_wsd.CreateDeploymentRecord_WSC)resolveExpression("#{CreateDeploymentRecord}");
		}
	
	    resolveDataBinding(CREATEDEPLOYMENTRECORD_PROPERTY_BINDINGS, createDeploymentRecord, "createDeploymentRecord", false, false);
		return createDeploymentRecord;
	}
	
	public com.webmethods.caf.wsclient.bsu_config.wsd.getdropdeploymentsealedcount_wsd.GetDropDeploymentSealedCount_WSC getGetDropDeploymentSealedCount()  {
		if (getDropDeploymentSealedCount == null) {
		    getDropDeploymentSealedCount = (com.webmethods.caf.wsclient.bsu_config.wsd.getdropdeploymentsealedcount_wsd.GetDropDeploymentSealedCount_WSC)resolveExpression("#{GetDropDeploymentSealedCount}");
		}
	
	    resolveDataBinding(GETDROPDEPLOYMENTSEALEDCOUNT_PROPERTY_BINDINGS, getDropDeploymentSealedCount, "getDropDeploymentSealedCount", false, false);
		return getDropDeploymentSealedCount;
	}


	public java.lang.String getUserName()  {
		
		return userName;
	}

	public void setUserName(java.lang.String userName)  {
		this.userName = userName;
	}

	public java.lang.String getSealedDropCount()  {
		
		return sealedDropCount;
	}

	public void setSealedDropCount(java.lang.String sealedDropCount)  {
		this.sealedDropCount = sealedDropCount;
	}
	
	/**
	 * Action method
	 * This method invokes the service that creates a template Drop Deployment record
	 * @return
	 */
	public String createDropAction() {	    
		this.getCreateDeploymentRecord().getParameters().getCreateDeploymentRecord().setUser_in(this.getUserName());
		this.getCreateDeploymentRecord().refresh();
	
		this.setSealedDropCount(this.getCreateDeploymentRecord().getResult().getSealed_count());
		
		return OUTCOME_OK;
	}

	/* (non-Javadoc)
	 * @see com.webmethods.caf.faces.bean.BaseViewBean#beforeRenderResponse()
	 */
	@Override
	protected void beforeRenderResponse() {
		super.beforeRenderResponse();		
		try {
			this.getGetDropDeploymentSealedCount().refresh();
			String message = this.getCreateDeploymentRecord().getResult().getDrop_message();
			if(message == null) {
				this.getCreateDeploymentRecord().getResult().setDrop_message("Press button to create new drop");
			}
			this.setUserName(FacesContext.getCurrentInstance().getExternalContext().getUserPrincipal().getName());
			this.setSealedDropCount(this.getGetDropDeploymentSealedCount().getResult().getSealed_count());						
		} catch (Exception e) {
			log("Create drop deployment beforeRenderResponse error " + e.getMessage());
		}
	}


	
}