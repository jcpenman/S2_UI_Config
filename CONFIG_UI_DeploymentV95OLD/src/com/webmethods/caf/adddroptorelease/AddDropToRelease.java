/**
 * 
 */
package com.webmethods.caf.adddroptorelease;

/**
 * @author BSU-User
 *
 */

import javax.portlet.PortletPreferences;

public class AddDropToRelease  extends   com.webmethods.caf.faces.bean.BaseFacesPreferencesBean {

	public static final String[] PREFERENCES_NAMES = new String[] {};
	private transient com.webmethods.caf.Config_ui_deploymentv95 config_ui_deploymentv95 = null;
	private transient com.webmethods.caf.wsclient.bsu_config.wsd.getunreleaseddrops_wsd.GetUnReleasedDrops_WSC getUnReleasedDrops = null;
	private static final String[][] GETUNRELEASEDDROPS_PROPERTY_BINDINGS = new String[][] {
		{"#{GetUnReleasedDrops.authCredentials.authenticationMethod}", "1"},
		{"#{GetUnReleasedDrops.authCredentials.requiresAuth}", "true"},
	};
	/**
	 * Create new preferences bean with list of preference names
	 */
	public AddDropToRelease() {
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

	public com.webmethods.caf.wsclient.bsu_config.wsd.getunreleaseddrops_wsd.GetUnReleasedDrops_WSC getGetUnReleasedDrops()  {
		if (getUnReleasedDrops == null) {
		    getUnReleasedDrops = (com.webmethods.caf.wsclient.bsu_config.wsd.getunreleaseddrops_wsd.GetUnReleasedDrops_WSC)resolveExpression("#{GetUnReleasedDrops}");
		}
	
	    resolveDataBinding(GETUNRELEASEDDROPS_PROPERTY_BINDINGS, getUnReleasedDrops, "getUnReleasedDrops", false, false);
		return getUnReleasedDrops;
	}
}