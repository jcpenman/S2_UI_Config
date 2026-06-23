/**
 * 
 */
package com.webmethods.caf.createreleasedeploymentrecord;

/**
 * @author BSU-User
 *
 */

import javax.portlet.PortletPreferences;

public class CreateReleaseDeploymentRecord  extends   com.webmethods.caf.faces.bean.BaseFacesPreferencesBean {

	public static final String[] PREFERENCES_NAMES = new String[] {};
	private transient com.webmethods.caf.Config_ui_deploymentv95 config_ui_deploymentv95 = null;
	
	/**
	 * Create new preferences bean with list of preference names
	 */
	public CreateReleaseDeploymentRecord() {
		super(PREFERENCES_NAMES);
	}
	
	/**
	 * Call this method in order to persist
	 * Portlet preferences
	 */
	public void storePreferences() throws Exception {
		updatePreferences();
		PortletPreferences preferences = getPreferences();
		preferences.store();
	}

	public com.webmethods.caf.Config_ui_deploymentv95 getConfig_ui_deploymentv95()  {
		if (config_ui_deploymentv95 == null) {
		    config_ui_deploymentv95 = (com.webmethods.caf.Config_ui_deploymentv95)resolveExpression("#{Config_ui_deploymentv95}");
		}
		return config_ui_deploymentv95;
	}
}