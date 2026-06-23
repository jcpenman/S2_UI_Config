/**
 * 
 */
package com.webmethods.caf.markreleasedeploymentinvalid;

import java.text.SimpleDateFormat;

import com.webmethods.caf.wsclient.bsu_config.wsd.getvalidreleasedeployments_wsd.ValidReleaseDeployments;

/**
 * @author BSU-User
 *
 */

public class MarkReleaseDeploymentInvalidDefaultviewView  extends   com.webmethods.caf.faces.bean.BasePageBean {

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
	private transient com.webmethods.caf.markreleasedeploymentinvalid.MarkReleaseDeploymentInvalid markReleaseDeploymentInvalid = null;
	private transient com.webmethods.caf.wsclient.bsu_config.wsd.invalidatereleasedeployment_wsd.InvalidateReleaseDeployment_WSC invalidateReleaseDeployment = null;
	private transient com.webmethods.caf.markreleasedeploymentinvalid.ValidReleaseDeployment validReleaseDeployment = null;
	private transient com.webmethods.caf.wsclient.bsu_config.wsd.getvalidreleasedeployments_wsd.GetValidReleaseDeployments_WSC getValidReleaseDeployments = null;
	private transient com.webmethods.caf.faces.data.object.BoundPropertiesSelectItemGroupProvider validReleaseDeploymentsProvider = null;

	private java.lang.String releaseId;
	private java.lang.Boolean showRelease;
	private static final String[][] INVALIDATERELEASEDEPLOYMENT_PROPERTY_BINDINGS = new String[][] {
		{"#{invalidateReleaseDeployment.authCredentials.authenticationMethod}", "1"},
		{"#{invalidateReleaseDeployment.authCredentials.requiresAuth}", "true"},
		{"#{invalidateReleaseDeployment.autoRefresh}", "false"},
		{"#{invalidateReleaseDeployment.endpointAddress}", "#{environment[\"wsclient-endpointAddress\"]}/ws/BSU_Config.WSD:invalidateReleaseDeployment_WSD"},
		{"#{invalidateReleaseDeployment.authCredentials.userName}", "#{environment[\"wsclient-username\"]}"},
		{"#{invalidateReleaseDeployment.authCredentials.password}", "#{environment[\"wsclient-password\"]}"},
	};
	private static final String[][] GETVALIDRELEASEDEPLOYMENTS_PROPERTY_BINDINGS = new String[][] {
		{"#{getValidReleaseDeployments.authCredentials.authenticationMethod}", "1"},
		{"#{getValidReleaseDeployments.authCredentials.requiresAuth}", "true"},
		{"#{getValidReleaseDeployments.autoRefresh}", "false"},
		{"#{getValidReleaseDeployments.endpointAddress}", "#{environment[\"wsclient-endpointAddress\"]}/ws/BSU_Config.WSD:getValidReleaseDeployments_WSD"},
		{"#{getValidReleaseDeployments.authCredentials.userName}", "#{environment[\"wsclient-username\"]}"},
		{"#{getValidReleaseDeployments.authCredentials.password}", "#{environment[\"wsclient-password\"]}"},
	};
	private static final String[][] VALIDRELEASEDEPLOYMENT_PROPERTY_BINDINGS = new String[][] {
	};
	private static final String[][] VALIDRELEASEDEPLOYMENTSPROVIDER_PROPERTY_BINDINGS = new String[][] {
		{"#{validReleaseDeploymentsProvider.rowVariable}", "validReleaseDeployments"},
		{"#{validReleaseDeploymentsProvider.array}", "#{MarkReleaseDeploymentInvalidDefaultviewView.getValidReleaseDeployments.result.validReleaseDeployments}"},
		{"#{validReleaseDeploymentsProvider.labelBinding}", "#{validReleaseDeployments.RELEASE_ID}"},
		{"#{validReleaseDeploymentsProvider.valueBinding}", "#{validReleaseDeployments.RELEASE_ID}"},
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

	public com.webmethods.caf.markreleasedeploymentinvalid.MarkReleaseDeploymentInvalid getMarkReleaseDeploymentInvalid()  {
		if (markReleaseDeploymentInvalid == null) {
		    markReleaseDeploymentInvalid = (com.webmethods.caf.markreleasedeploymentinvalid.MarkReleaseDeploymentInvalid)resolveExpression("#{MarkReleaseDeploymentInvalid}");
		}
		return markReleaseDeploymentInvalid;
	}

	public com.webmethods.caf.wsclient.bsu_config.wsd.invalidatereleasedeployment_wsd.InvalidateReleaseDeployment_WSC getInvalidateReleaseDeployment()  {
		if (invalidateReleaseDeployment == null) {
		    invalidateReleaseDeployment = (com.webmethods.caf.wsclient.bsu_config.wsd.invalidatereleasedeployment_wsd.InvalidateReleaseDeployment_WSC)resolveExpression("#{InvalidateReleaseDeployment}");
		}
	
	    resolveDataBinding(INVALIDATERELEASEDEPLOYMENT_PROPERTY_BINDINGS, invalidateReleaseDeployment, "invalidateReleaseDeployment", false, false);
		return invalidateReleaseDeployment;
	}

	public com.webmethods.caf.wsclient.bsu_config.wsd.getvalidreleasedeployments_wsd.GetValidReleaseDeployments_WSC getGetValidReleaseDeployments()  {
		if (getValidReleaseDeployments == null) {
		    getValidReleaseDeployments = (com.webmethods.caf.wsclient.bsu_config.wsd.getvalidreleasedeployments_wsd.GetValidReleaseDeployments_WSC)resolveExpression("#{GetValidReleaseDeployments}");
		}
	
	    resolveDataBinding(GETVALIDRELEASEDEPLOYMENTS_PROPERTY_BINDINGS, getValidReleaseDeployments, "getValidReleaseDeployments", false, false);
		return getValidReleaseDeployments;
	}
	
	public com.webmethods.caf.markreleasedeploymentinvalid.ValidReleaseDeployment getValidReleaseDeployment()  {
		if (validReleaseDeployment == null) {
		    validReleaseDeployment = (com.webmethods.caf.markreleasedeploymentinvalid.ValidReleaseDeployment)resolveExpression("#{ValidReleaseDeployment}");
		}
	
	    resolveDataBinding(VALIDRELEASEDEPLOYMENT_PROPERTY_BINDINGS, validReleaseDeployment, "validReleaseDeployment", false, false);
		return validReleaseDeployment;
	}
	public com.webmethods.caf.faces.data.object.BoundPropertiesSelectItemGroupProvider getValidReleaseDeploymentsProvider()  {
		if (validReleaseDeploymentsProvider == null) {
		    validReleaseDeploymentsProvider = (com.webmethods.caf.faces.data.object.BoundPropertiesSelectItemGroupProvider)resolveExpression("#{ValidReleaseDeploymentsProvider}");
		}
	
	    resolveDataBinding(VALIDRELEASEDEPLOYMENTSPROVIDER_PROPERTY_BINDINGS, validReleaseDeploymentsProvider, "validReleaseDeploymentsProvider", false, false);
		return validReleaseDeploymentsProvider;
	}

	
	public java.lang.String getReleaseId()  {
		
		return releaseId;
	}

	public void setReleaseId(java.lang.String releaseId)  {
		this.releaseId = releaseId;
	}

	public java.lang.Boolean getShowRelease()  {
		
		return showRelease;
	}

	public void setShowRelease(java.lang.Boolean showRelease)  {
		this.showRelease = showRelease;
	}
	
	@Override
	protected void beforeRenderResponse() {
		super.beforeRenderResponse();
		this.getGetValidReleaseDeployments().refresh();
		this.updateShowDetails();		
	}
	
	public String populateDetails() {

		this.getValidReleaseDeployment().release();		
		ValidReleaseDeployments[] releases = this.getGetValidReleaseDeployments().getResult().getValidReleaseDeployments();
						
		if (!this.getReleaseId().equalsIgnoreCase("")){
			for 	(int i = 0; i < releases.length; i++){
				if (this.getReleaseId().equals(releases[i].getRELEASE_ID())){
					updateValidReleaseDeployment(releases, i);
				}
			}
		}
		return OUTCOME_OK;
	}
	
	public String invalidateRelease() {
		
		if(this.getReleaseId() != null && !this.getReleaseId().equalsIgnoreCase("")) {			
			this.getInvalidateReleaseDeployment().refresh();
    	}
		this.setReleaseId("");	
		
		return OUTCOME_OK;
	}
	
	private void updateValidReleaseDeployment( ValidReleaseDeployments[] releases, int i) {
		SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy");
		this.getValidReleaseDeployment().setReleaseId(releases[i].getRELEASE_ID());
		this.getValidReleaseDeployment().setCreatedBy(sdf.format(releases[i].getCREATION_DATE()));
		this.getValidReleaseDeployment().setCreatedDate(releases[i].getCREATED_BY().toString());
		this.getValidReleaseDeployment().setSealed(releases[i].getSEALED());
	}

	private void updateShowDetails() {
		if(this.getReleaseId() == null || this.getReleaseId().equalsIgnoreCase("")) {
			this.setShowRelease(false);
		} else {
			this.setShowRelease(true);
		}
	}


	
}