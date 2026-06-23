/**
 * 
 */
package com.webmethods.caf.orderassets;

import java.util.Iterator;
import com.webmethods.portal.framework.impl.PortalServlet;

/**
 * @author BSU-User
 *
 */

public class OrderAssetsDefaultviewView  extends   com.webmethods.caf.faces.bean.BasePageBean {

	/**
	 * Determines if a de-serialized file is compatible with this class.
	 *
	 * Maintainers must change this value if and only if the new version
	 * of this class is not compatible with old versions. See Sun docs
	 * for <a href=http://java.sun.com/j2se/1.5.0/docs/guide/serialization/spec/version.html> 
	 * details. </a>
	 */
	private static final long serialVersionUID = 1L;

	private transient com.webmethods.caf.orderassets.OrderAssets orderAssets = null;
	private com.webmethods.caf.wsclient.bsu_config.wsd.getdropdeploymentsealedcount_wsd.GetDropDeploymentSealedCount_WSC getDropDeploymentSealedCount = null;
	private String displayedView = null;
	private String currentView = null;
	private String[][] itViewsArray = new String[3][2];
	private java.util.ArrayList<String[]> views = null;

	private static final String[][] INITIALIZE_PROPERTY_BINDINGS = new String[][] {
	};
	private static final String[][] VIEWS_PROPERTY_BINDINGS = new String[][] {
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

	public com.webmethods.caf.orderassets.OrderAssets getOrderAssets()  {
		if (orderAssets == null) {
		    orderAssets = (com.webmethods.caf.orderassets.OrderAssets)resolveExpression("#{OrderAssets}");
		}
		return orderAssets;
	}
	
	public com.webmethods.caf.wsclient.bsu_config.wsd.getdropdeploymentsealedcount_wsd.GetDropDeploymentSealedCount_WSC getGetDropDeploymentSealedCount()  {
		if (getDropDeploymentSealedCount == null) {
		    getDropDeploymentSealedCount = (com.webmethods.caf.wsclient.bsu_config.wsd.getdropdeploymentsealedcount_wsd.GetDropDeploymentSealedCount_WSC)resolveExpression("#{GetDropDeploymentSealedCount}");
		}
	
	    resolveDataBinding(GETDROPDEPLOYMENTSEALEDCOUNT_PROPERTY_BINDINGS, getDropDeploymentSealedCount, "getDropDeploymentSealedCount", false, false);
		return getDropDeploymentSealedCount;
	}
	
	public java.util.ArrayList<String[]> getViews()  {
		if (views == null) {
			views = new java.util.ArrayList<String[]>();
			views.add(new String[] {"/OrderAssets/database.view", "Database"});
			views.add(new String[] {"/OrderAssets/IntegrationServer.view", "Integration Server"});
			views.add(new String[] {"/OrderAssets/MWS.view", "MWS"});			
		}
	
	    resolveDataBinding(VIEWS_PROPERTY_BINDINGS, views, "views", false, false);
		return views;
	}

	public void setViews(java.util.ArrayList<String[]> views)  {
		this.views = views;
	}

	public java.lang.String getDisplayedView()  {
		
		return displayedView;
	}

	public void setDisplayedView(java.lang.String displayedView)  {
		this.displayedView = displayedView;
	}

	public java.lang.String getCurrentView()  {
		
		return currentView;
	}

	public void setCurrentView(java.lang.String currentView)  {
		this.currentView = currentView;
	}
	
	@Override
	protected void beforeRenderResponse() {
		
		super.beforeRenderResponse();
		this.getGetDropDeploymentSealedCount().refresh();
		
		if(displayedView == null ){
			populateDisplayView();			
		}				
	}

	private void populateDisplayView() {
		int count = 0;
		
		Iterator<String[]> itViews = this.getViews().iterator();
		while(itViews.hasNext()){			
			String[] viewArray = itViews.next();
			itViewsArray[count][0] = viewArray[0].substring(0);
			itViewsArray[count][1] = viewArray[1].substring(0);			
			count++;
		}
		
		this.setDisplayedView(itViewsArray[0][1]);		
		this.setCurrentView(itViewsArray[0][0]);

	}
	
	public String selectViewAction() {
		String displayedViewVal = PortalServlet.getCurrentRequest().getParameter("selectViewInput");		
		String currentViewVal = PortalServlet.getCurrentRequest().getParameter("selectCurrentView");
		this.setDisplayedView(displayedViewVal);
		this.setCurrentView(currentViewVal);
		return OUTCOME_OK;
	}


	
}