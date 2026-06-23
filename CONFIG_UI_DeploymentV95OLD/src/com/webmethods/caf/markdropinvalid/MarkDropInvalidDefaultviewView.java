/**
 * 
 */
package com.webmethods.caf.markdropinvalid;

import java.text.SimpleDateFormat;

/**
 * @author BSU-User
 *
 */

public class MarkDropInvalidDefaultviewView  extends   com.webmethods.caf.faces.bean.BasePageBean {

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
	private transient com.webmethods.caf.markdropinvalid.MarkDropInvalid markDropInvalid = null;
	private transient com.webmethods.caf.wsclient.bsu_config.wsd.getvaliddropdeployments_wsd.GetValidDropDeployments_WSC getValidDropDeployments = null;
	private com.webmethods.caf.faces.data.object.BoundPropertiesSelectItemGroupProvider validDropDeploymentsProvider = null;

	private transient com.webmethods.caf.wsclient.bsu_config.wsd.invalidatedropdeployment_wsd.InvalidateDropDeployment_WSC invalidateDropDeployment = null;
	private static final String[][] VALIDDROPDEPLOYMENTSPROVIDER_PROPERTY_BINDINGS = new String[][] {
		{"#{ValidDropDeploymentsProvider.rowVariable}", "validDropDeployment"},
		{"#{ValidDropDeploymentsProvider.valueBinding}", "#{validDropDeployment.DROP_ID}"},
		{"#{ValidDropDeploymentsProvider.labelBinding}", "#{validDropDeployment.DROP_ID}"},
		{"#{ValidDropDeploymentsProvider.array}", "#{MarkDropInvalidDefaultviewView.getValidDropDeployments.result.validDropDeployments}"},
	};

	private java.lang.String dropId;
	private java.lang.Boolean showDetails;
	private static final String[][] GETVALIDDROPDEPLOYMENTS_PROPERTY_BINDINGS = new String[][] {
		{"#{getValidDropDeployments.authCredentials.authenticationMethod}", "1"},
		{"#{getValidDropDeployments.authCredentials.requiresAuth}", "true"},
		{"#{getValidDropDeployments.autoRefresh}", "false"},
		{"#{getValidDropDeployments.endpointAddress}", "#{environment[\"wsclient-endpointAddress\"]}/ws/BSU_Config.WSD:getValidDropDeployments_WSD"},
		{"#{getValidDropDeployments.authCredentials.userName}", "#{environment[\"wsclient-username\"]}"},
		{"#{getValidDropDeployments.authCredentials.password}", "#{environment[\"wsclient-password\"]}"},
	};
	private static final String[][] INVALIDATEDROPDEPLOYMENT_PROPERTY_BINDINGS = new String[][] {
		{"#{invalidateDropDeployment.authCredentials.authenticationMethod}", "1"},
		{"#{invalidateDropDeployment.authCredentials.requiresAuth}", "true"},
		{"#{invalidateDropDeployment.autoRefresh}", "false"},
		{"#{invalidateDropDeployment.endpointAddress}", "#{environment[\"wsclient-endpointAddress\"]}/ws/BSU_Config.WSD:invalidateDropDeployment_WSD"},
		{"#{invalidateDropDeployment.authCredentials.userName}", "#{environment[\"wsclient-username\"]}"},
		{"#{invalidateDropDeployment.authCredentials.password}", "#{environment[\"wsclient-password\"]}"},
	};
	private transient com.webmethods.caf.markdropinvalid.ValidDropDeployment validDropDeployment = null;
	private static final String[][] VALIDDROPDEPLOYMENT_PROPERTY_BINDINGS = new String[][] {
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

	public com.webmethods.caf.markdropinvalid.MarkDropInvalid getMarkDropInvalid()  {
		if (markDropInvalid == null) {
		    markDropInvalid = (com.webmethods.caf.markdropinvalid.MarkDropInvalid)resolveExpression("#{MarkDropInvalid}");
		}
		return markDropInvalid;
	}

	public com.webmethods.caf.wsclient.bsu_config.wsd.getvaliddropdeployments_wsd.GetValidDropDeployments_WSC getGetValidDropDeployments()  {
		if (getValidDropDeployments == null) {
		    getValidDropDeployments = (com.webmethods.caf.wsclient.bsu_config.wsd.getvaliddropdeployments_wsd.GetValidDropDeployments_WSC)resolveExpression("#{GetValidDropDeployments}");
		}
	
	    resolveDataBinding(GETVALIDDROPDEPLOYMENTS_PROPERTY_BINDINGS, getValidDropDeployments, "getValidDropDeployments", false, false);
		return getValidDropDeployments;
	}

	public com.webmethods.caf.wsclient.bsu_config.wsd.invalidatedropdeployment_wsd.InvalidateDropDeployment_WSC getInvalidateDropDeployment()  {
		if (invalidateDropDeployment == null) {
		    invalidateDropDeployment = (com.webmethods.caf.wsclient.bsu_config.wsd.invalidatedropdeployment_wsd.InvalidateDropDeployment_WSC)resolveExpression("#{InvalidateDropDeployment}");
		}
	
	    resolveDataBinding(INVALIDATEDROPDEPLOYMENT_PROPERTY_BINDINGS, invalidateDropDeployment, "invalidateDropDeployment", false, false);
		return invalidateDropDeployment;
	}
	
	public java.lang.String getDropId()  {
		
		return dropId;
	}

	public void setDropId(java.lang.String dropId)  {
		this.dropId = dropId;
	}

	public java.lang.Boolean getShowDetails()  {
		
		return showDetails;
	}

	public void setShowDetails(java.lang.Boolean showDetails)  {
		this.showDetails = showDetails;
	}
	
	public com.webmethods.caf.faces.data.object.BoundPropertiesSelectItemGroupProvider getValidDropDeploymentsProvider()  {
		if (validDropDeploymentsProvider == null) {
		    validDropDeploymentsProvider = (com.webmethods.caf.faces.data.object.BoundPropertiesSelectItemGroupProvider)resolveExpression("#{ValidDropDeploymentsProvider}");
		}
	
	    resolveDataBinding(VALIDDROPDEPLOYMENTSPROVIDER_PROPERTY_BINDINGS, validDropDeploymentsProvider, "validDropDeploymentsProvider", false, false);
		return validDropDeploymentsProvider;
	}
	
	public com.webmethods.caf.markdropinvalid.ValidDropDeployment getValidDropDeployment()  {
		if (validDropDeployment == null) {
		    validDropDeployment = (com.webmethods.caf.markdropinvalid.ValidDropDeployment)resolveExpression("#{ValidDropDeployment}");
		}
	
	    resolveDataBinding(VALIDDROPDEPLOYMENT_PROPERTY_BINDINGS, validDropDeployment, "validDropDeployment", false, false);
		return validDropDeployment;
	}


	public String populateDetails() {
		this.getValidDropDeployment().release();
		
		com.webmethods.caf.wsclient.bsu_config.wsd.getvaliddropdeployments_wsd.ValidDropDeployments[] validDropDeployments = this.getGetValidDropDeployments().getResult().getValidDropDeployments();
		if(!this.getDropId().equalsIgnoreCase("")) {
			for(com.webmethods.caf.wsclient.bsu_config.wsd.getvaliddropdeployments_wsd.ValidDropDeployments validDropDeployment : validDropDeployments) {
		    	if (this.getDropId().equalsIgnoreCase(validDropDeployment.getDROP_ID())) {
		    		this.updateValidDropDeployment(validDropDeployment);
				}
		    }
    	}
		
		return OUTCOME_OK;
	}

	public String invalidateDrop() {
		if(this.getDropId() != null && !this.getDropId().equalsIgnoreCase("")) {
			this.getInvalidateDropDeployment().getParameters().getInvalidateDropDeployment().setDropId(this.getDropId());
			this.getInvalidateDropDeployment().refresh();
    	}
		this.setDropId("");
	    
		return OUTCOME_OK;
	}

	@Override
	protected void beforeRenderResponse() {
		super.beforeRenderResponse();
		log(this.getDropId());
		this.getGetValidDropDeployments().refresh();
		this.updateShowDetails();
	}

	private void updateShowDetails() {
		if(this.getDropId() == null || this.getDropId().equalsIgnoreCase("")) {
			this.setShowDetails(false);
		} else {
			this.setShowDetails(true);
		}
	}

	private void updateValidDropDeployment(com.webmethods.caf.wsclient.bsu_config.wsd.getvaliddropdeployments_wsd.ValidDropDeployments validDropDeployment) {
		SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy");
		this.getValidDropDeployment().setDropId(validDropDeployment.getDROP_ID());
		this.getValidDropDeployment().setDescription(validDropDeployment.getDESCRIPTION());
		this.getValidDropDeployment().setCreatedDate(sdf.format(validDropDeployment.getCREATED_DATE()));
		this.getValidDropDeployment().setCreatedBy(validDropDeployment.getCREATED_BY());
		this.getValidDropDeployment().setSealed(validDropDeployment.getSEALED());
	}


	
}