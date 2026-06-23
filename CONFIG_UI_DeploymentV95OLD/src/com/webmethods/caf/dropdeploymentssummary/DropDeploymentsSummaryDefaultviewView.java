/**
 * 
 */
package com.webmethods.caf.dropdeploymentssummary;

/**
 * @author BSU-User
 *
 */

public class DropDeploymentsSummaryDefaultviewView  extends   com.webmethods.caf.faces.bean.BasePageBean {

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
	private transient com.webmethods.caf.dropdeploymentssummary.DropDeploymentsSummary dropDeploymentsSummary = null;
	private transient com.webmethods.caf.wsclient.bsu_config.wsd.getdropdeploymentssummary_wsd.GetDropDeploymentsSummary_WSC getDropDeploymentsSummary = null;
	private static final String[][] GETDROPDEPLOYMENTSSUMMARY_PROPERTY_BINDINGS = new String[][] {
		{"#{getDropDeploymentsSummary.authCredentials.authenticationMethod}", "1"},
		{"#{getDropDeploymentsSummary.authCredentials.requiresAuth}", "true"},
		{"#{getDropDeploymentsSummary.autoRefresh}", "false"},
		{"#{getDropDeploymentsSummary.endpointAddress}", "#{environment[\"wsclient-endpointAddress\"]}/ws/BSU_Config.WSD:getDropDeploymentsSummary_WSD"},
		{"#{getDropDeploymentsSummary.authCredentials.userName}", "#{environment[\"wsclient-username\"]}"},
		{"#{getDropDeploymentsSummary.authCredentials.password}", "#{environment[\"wsclient-password\"]}"},
	};
	private transient com.webmethods.caf.faces.data.object.ListTableContentProvider dropDeploymentsProvider = null;
	private static final String[][] DROPDEPLOYMENTSPROVIDER_PROPERTY_BINDINGS = new String[][] {
		{"#{DropDeploymentsProvider.rowType}", "com.webmethods.caf.wsclient.bsu_config.wsd.getdropdeploymentssummary_wsd.DropDeployments"},
		{"#{DropDeploymentsProvider.rowVariable}", "dropDeployment"},
		{"#{DropDeploymentsProvider.array}", "#{DropDeploymentsSummaryDefaultviewView.getDropDeploymentsSummary.result.dropDeployments}"},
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

	public com.webmethods.caf.dropdeploymentssummary.DropDeploymentsSummary getDropDeploymentsSummary()  {
		if (dropDeploymentsSummary == null) {
		    dropDeploymentsSummary = (com.webmethods.caf.dropdeploymentssummary.DropDeploymentsSummary)resolveExpression("#{DropDeploymentsSummary}");
		}
		return dropDeploymentsSummary;
	}

	public com.webmethods.caf.wsclient.bsu_config.wsd.getdropdeploymentssummary_wsd.GetDropDeploymentsSummary_WSC getGetDropDeploymentsSummary()  {
		if (getDropDeploymentsSummary == null) {
		    getDropDeploymentsSummary = (com.webmethods.caf.wsclient.bsu_config.wsd.getdropdeploymentssummary_wsd.GetDropDeploymentsSummary_WSC)resolveExpression("#{GetDropDeploymentsSummary}");
		}
	
	    resolveDataBinding(GETDROPDEPLOYMENTSSUMMARY_PROPERTY_BINDINGS, getDropDeploymentsSummary, "getDropDeploymentsSummary", false, false);
		return getDropDeploymentsSummary;
	}
	
	public com.webmethods.caf.faces.data.object.ListTableContentProvider getDropDeploymentsProvider()  {
		if (dropDeploymentsProvider == null) {
		    dropDeploymentsProvider = (com.webmethods.caf.faces.data.object.ListTableContentProvider)resolveExpression("#{DropDeploymentsProvider}");
		}
	
	    resolveDataBinding(DROPDEPLOYMENTSPROVIDER_PROPERTY_BINDINGS, dropDeploymentsProvider, "dropDeploymentsProvider", false, false);
		return dropDeploymentsProvider;
	}

	
	@Override
	protected void beforeRenderResponse() {
		super.beforeRenderResponse();
		this.getGetDropDeploymentsSummary().refresh();
	}


	
}