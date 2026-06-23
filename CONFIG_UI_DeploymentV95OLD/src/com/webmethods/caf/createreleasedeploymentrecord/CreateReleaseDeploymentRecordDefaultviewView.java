/**
 * 
 */
package com.webmethods.caf.createreleasedeploymentrecord;

/**
 * @author BSU-User
 *
 */

public class CreateReleaseDeploymentRecordDefaultviewView  extends   com.webmethods.caf.faces.bean.BasePageBean {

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
	private transient com.webmethods.caf.createreleasedeploymentrecord.CreateReleaseDeploymentRecord createReleaseDeploymentRecord = null;
	private transient com.webmethods.caf.wsclient.bsu_config.wsd.getreleaseids_wsd.GetReleaseIds_WSC getReleaseIds = null;
	private transient com.webmethods.caf.wsclient.bsu_config.wsd.getreleasecount_wsd.GetReleaseCount_WSC getReleaseCount = null;

	private transient com.webmethods.caf.wsclient.bsu_config.wsd.createreleasedeploymentrecord_wsd.CreateReleaseDeploymentRecord_WSC createReleaseDeploymentRecord_WSC = null;
	private static final String[][] GETRELEASECOUNT_PROPERTY_BINDINGS = new String[][] {
		{"#{getReleaseCount.authCredentials.authenticationMethod}", "1"},
		{"#{getReleaseCount.authCredentials.requiresAuth}", "true"},
		{"#{getReleaseCount.autoRefresh}", "false"},
		{"#{getReleaseCount.endpointAddress}", "#{environment[\"wsclient-endpointAddress\"]}/ws/BSU_Config.WSD:getReleaseCount_WSD"},
		{"#{getReleaseCount.authCredentials.userName}", "#{environment[\"wsclient-username\"]}"},
		{"#{getReleaseCount.authCredentials.password}", "#{environment[\"wsclient-password\"]}"},
	};
	private static final String[][] GETRELEASEIDS_PROPERTY_BINDINGS = new String[][] {
		{"#{getReleaseIds.authCredentials.authenticationMethod}", "1"},
		{"#{getReleaseIds.authCredentials.requiresAuth}", "true"},
		{"#{getReleaseIds.autoRefresh}", "false"},
		{"#{getReleaseIds.endpointAddress}", "#{environment[\"wsclient-endpointAddress\"]}/ws/BSU_Config.WSD:getReleaseIds_WSD"},
		{"#{getReleaseIds.authCredentials.userName}", "#{environment[\"wsclient-username\"]}"},
		{"#{getReleaseIds.authCredentials.password}", "#{environment[\"wsclient-password\"]}"},
	};
	private java.lang.String releaseId;
	private java.lang.Boolean showReleaseExistsError;
	private java.lang.String releaseExistsErrorMessage;
	private static final String[][] CREATERELEASEDEPLOYMENTRECORD_WSC_PROPERTY_BINDINGS = new String[][] {
		{"#{createReleaseDeploymentRecord_WSC.authCredentials.authenticationMethod}", "1"},
		{"#{createReleaseDeploymentRecord_WSC.authCredentials.requiresAuth}", "true"},
		{"#{createReleaseDeploymentRecord_WSC.autoRefresh}", "false"},
		{"#{createReleaseDeploymentRecord_WSC.endpointAddress}", "#{environment[\"wsclient-endpointAddress\"]}/ws/BSU_Config.WSD:createReleaseDeploymentRecord_WSD"},
		{"#{createReleaseDeploymentRecord_WSC.authCredentials.userName}", "#{environment[\"wsclient-username\"]}"},
		{"#{createReleaseDeploymentRecord_WSC.authCredentials.password}", "#{environment[\"wsclient-password\"]}"},
		{"#{createReleaseDeploymentRecord_WSC.parameters.createReleaseDeploymentRecord.created_by}", "#{facesContext.externalContext.userPrincipal.name}"},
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

	public com.webmethods.caf.createreleasedeploymentrecord.CreateReleaseDeploymentRecord getCreateReleaseDeploymentRecord()  {
		if (createReleaseDeploymentRecord == null) {
		    createReleaseDeploymentRecord = (com.webmethods.caf.createreleasedeploymentrecord.CreateReleaseDeploymentRecord)resolveExpression("#{CreateReleaseDeploymentRecord}");
		}
		return createReleaseDeploymentRecord;
	}

	public com.webmethods.caf.wsclient.bsu_config.wsd.getreleaseids_wsd.GetReleaseIds_WSC getGetReleaseIds()  {
		if (getReleaseIds == null) {
		    getReleaseIds = (com.webmethods.caf.wsclient.bsu_config.wsd.getreleaseids_wsd.GetReleaseIds_WSC)resolveExpression("#{GetReleaseIds}");
		}
	
	    resolveDataBinding(GETRELEASEIDS_PROPERTY_BINDINGS, getReleaseIds, "getReleaseIds", false, false);
		return getReleaseIds;
	}

	public com.webmethods.caf.wsclient.bsu_config.wsd.createreleasedeploymentrecord_wsd.CreateReleaseDeploymentRecord_WSC getCreateReleaseDeploymentRecord_WSC()  {
		if (createReleaseDeploymentRecord_WSC == null) {
		    createReleaseDeploymentRecord_WSC = (com.webmethods.caf.wsclient.bsu_config.wsd.createreleasedeploymentrecord_wsd.CreateReleaseDeploymentRecord_WSC)resolveExpression("#{CreateReleaseDeploymentRecord_WSC}");
		}
	
	    resolveDataBinding(CREATERELEASEDEPLOYMENTRECORD_WSC_PROPERTY_BINDINGS, createReleaseDeploymentRecord_WSC, "createReleaseDeploymentRecord_WSC", false, false);
		return createReleaseDeploymentRecord_WSC;
	}
	
	public com.webmethods.caf.wsclient.bsu_config.wsd.getreleasecount_wsd.GetReleaseCount_WSC getGetReleaseCount()  {
		if (getReleaseCount == null) {
		    getReleaseCount = (com.webmethods.caf.wsclient.bsu_config.wsd.getreleasecount_wsd.GetReleaseCount_WSC)resolveExpression("#{GetReleaseCount}");
		}
	
	    resolveDataBinding(GETRELEASECOUNT_PROPERTY_BINDINGS, getReleaseCount, "getReleaseCount", false, false);
		return getReleaseCount;
	}

	public java.lang.String getReleaseId()  {
		
		return releaseId;
	}

	public void setReleaseId(java.lang.String releaseId)  {
		this.releaseId = releaseId;
	}

	public java.lang.Boolean getShowReleaseExistsError()  {
		
		return showReleaseExistsError;
	}

	public void setShowReleaseExistsError(java.lang.Boolean showReleaseExistsError)  {
		this.showReleaseExistsError = showReleaseExistsError;
	}

	public java.lang.String getReleaseExistsErrorMessage()  {
		
		return releaseExistsErrorMessage;
	}

	public void setReleaseExistsErrorMessage(java.lang.String releaseExistsErrorMessage)  {
		this.releaseExistsErrorMessage = releaseExistsErrorMessage;
	}
	
	public String createNewRelease() {
		this.getGetReleaseIds().refresh();
		String [] releaseIds = this.getGetReleaseIds().getResult().getReleaseIds();
		boolean releaseExists = false;
		for(String release : releaseIds) {
			if(this.getReleaseId().equalsIgnoreCase(release)) {
				releaseExists = true;
			}
		}
	    if (!releaseExists) {
			this.getCreateReleaseDeploymentRecord_WSC().getParameters().getCreateReleaseDeploymentRecord().setRelease_id(releaseId);
			this.getCreateReleaseDeploymentRecord_WSC().refresh();
			this.setShowReleaseExistsError(false);
		} else {
			this.setReleaseExistsErrorMessage(this.getReleaseId() + " already exists. Please update the requested release Id and try again");
			this.setShowReleaseExistsError(true);
		}
		return OUTCOME_OK;
	}

	@Override
	protected void beforeRenderResponse() {
		super.beforeRenderResponse();
		this.getGetReleaseCount().refresh();
	}


	
}