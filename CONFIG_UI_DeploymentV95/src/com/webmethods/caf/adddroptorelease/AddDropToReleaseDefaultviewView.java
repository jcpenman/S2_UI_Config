/**
 * 
 */
package com.webmethods.caf.adddroptorelease;

/**
 * 
 * @author BSU-User
 *
 */

public class AddDropToReleaseDefaultviewView  extends   com.webmethods.caf.faces.bean.BasePageBean {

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
	private transient com.webmethods.caf.adddroptorelease.AddDropToRelease addDropToRelease = null;
	private transient com.webmethods.caf.wsclient.bsu_config.wsd.getunreleaseddrops_wsd.GetUnReleasedDrops_WSC getUnReleasedDrops = null;
	private transient com.webmethods.caf.wsclient.bsu_config.wsd.appenddroptorelease_wsd.AppendDropToRelease_WSC appendDropToRelease = null;
	private transient com.webmethods.caf.wsclient.bsu_config.wsd.getreldropdesc_wsd.GetRelDropDesc_WSC getRelDropDesc = null;
	private transient com.webmethods.caf.wsclient.bsu_config.wsd.getreleasecount_wsd.GetReleaseCount_WSC getReleaseCount = null;
	private transient com.webmethods.caf.wsclient.bsu_config.wsd.sealrelease_wsd.SealRelease_WSC sealRelease = null;
	private transient com.webmethods.caf.wsclient.bsu_config.wsd.getreleasenote_wsd.GetReleaseNote_WSC getReleaseNote = null;
	private transient com.webmethods.caf.wsclient.bsu_config.wsd.updatereleasenotes_wsd.UpdateReleaseNotes_WSC updateReleaseNotes = null;
	private transient com.webmethods.caf.faces.data.object.ListTableContentProvider releaseDropsProvider = null;
	private transient com.webmethods.caf.faces.data.object.BoundPropertiesSelectItemGroupProvider unReleasedDropsProvider = null;
	private transient com.webmethods.caf.wsclient.unit_testing_services.reports.flow.fs_getreleasenotice_wsd.GetReleaseNotice_WSC getReleaseNotice = null;

	private java.lang.String release_id;
	private java.lang.String drop_id;
	private java.lang.String email = "saas@gov.scot";
	
	private static final String[][] GETUNRELEASEDDROPS_PROPERTY_BINDINGS = new String[][] {
		{"#{getUnReleasedDrops.authCredentials.authenticationMethod}", "1"},
		{"#{getUnReleasedDrops.authCredentials.requiresAuth}", "true"},
		{"#{getUnReleasedDrops.autoRefresh}", "false"},
		{"#{getUnReleasedDrops.endpointAddress}", "#{environment[\"wsclient-endpointAddress\"]}/ws/BSU_Config.WSD:getUnReleasedDrops_WSD"},
		{"#{getUnReleasedDrops.authCredentials.userName}", "#{environment[\"wsclient-username\"]}"},
		{"#{getUnReleasedDrops.authCredentials.password}", "#{environment[\"wsclient-password\"]}"},
	};
	private static final String[][] APPENDDROPTORELEASE_PROPERTY_BINDINGS = new String[][] {
		{"#{appendDropToRelease.authCredentials.authenticationMethod}", "1"},
		{"#{appendDropToRelease.authCredentials.requiresAuth}", "true"},
		{"#{appendDropToRelease.autoRefresh}", "false"},
		{"#{appendDropToRelease.endpointAddress}", "#{environment[\"wsclient-endpointAddress\"]}/ws/BSU_Config.WSD:appendDropToRelease_WSD"},
		{"#{appendDropToRelease.authCredentials.userName}", "#{environment[\"wsclient-username\"]}"},
		{"#{appendDropToRelease.authCredentials.password}", "#{environment[\"wsclient-password\"]}"},
	};
	private static final String[][] GETRELDROPDESC_PROPERTY_BINDINGS = new String[][] {
		{"#{getRelDropDesc.authCredentials.authenticationMethod}", "1"},
		{"#{getRelDropDesc.authCredentials.requiresAuth}", "true"},
		{"#{getRelDropDesc.autoRefresh}", "false"},
		{"#{getRelDropDesc.endpointAddress}", "#{environment[\"wsclient-endpointAddress\"]}/ws/BSU_Config.WSD:getRelDropDesc_WSD"},
		{"#{getRelDropDesc.authCredentials.userName}", "#{environment[\"wsclient-username\"]}"},
		{"#{getRelDropDesc.authCredentials.password}", "#{environment[\"wsclient-password\"]}"},
	};
	private static final String[][] GETRELEASECOUNT_PROPERTY_BINDINGS = new String[][] {
		{"#{getReleaseCount.authCredentials.authenticationMethod}", "1"},
		{"#{getReleaseCount.authCredentials.requiresAuth}", "true"},
		{"#{getReleaseCount.autoRefresh}", "false"},
		{"#{getReleaseCount.endpointAddress}", "#{environment[\"wsclient-endpointAddress\"]}/ws/BSU_Config.WSD:getReleaseCount_WSD"},
		{"#{getReleaseCount.authCredentials.userName}", "#{environment[\"wsclient-username\"]}"},
		{"#{getReleaseCount.authCredentials.password}", "#{environment[\"wsclient-password\"]}"},
	};
	private static final String[][] SEALRELEASE_PROPERTY_BINDINGS = new String[][] {
		{"#{sealRelease.authCredentials.authenticationMethod}", "1"},
		{"#{sealRelease.authCredentials.requiresAuth}", "true"},
		{"#{sealRelease.autoRefresh}", "false"},
		{"#{sealRelease.endpointAddress}", "#{environment[\"wsclient-endpointAddress\"]}/ws/BSU_Config.WSD:sealRelease_WSD"},
		{"#{sealRelease.authCredentials.userName}", "#{environment[\"wsclient-username\"]}"},
		{"#{sealRelease.authCredentials.password}", "#{environment[\"wsclient-password\"]}"},
	};
	
	private static final String[][] RELEASEDROPSPROVIDER_PROPERTY_BINDINGS = new String[][] {
		{"#{ReleaseDropsProvider.rowType}", "com.webmethods.caf.wsclient.bsu_config.wsd.getreldropdesc_wsd.releaseDrops"},
		{"#{ReleaseDropsProvider.rowVariable}", "releaseDrop"},
		{"#{ReleaseDropsProvider.array}", "#{AddDropToReleaseDefaultviewView.getRelDropDesc.result.releaseDrops}"},
	};
	
	private static final String[][] GETRELEASENOTE_PROPERTY_BINDINGS = new String[][] {
		{"#{getReleaseNote.authCredentials.authenticationMethod}", "1"},
		{"#{getReleaseNote.authCredentials.requiresAuth}", "true"},
		{"#{getReleaseNote.autoRefresh}", "false"},
		{"#{getReleaseNote.endpointAddress}", "#{environment[\"wsclient-endpointAddress\"]}/ws/BSU_Config.WSD:getReleaseNote_WSD"},
		{"#{getReleaseNote.authCredentials.userName}", "#{environment[\"wsclient-username\"]}"},
		{"#{getReleaseNote.authCredentials.password}", "#{environment[\"wsclient-password\"]}"},
		{"#{getReleaseNote.result.note}", "#{AddDropToReleaseDefaultviewView.getReleaseNote.result.note}"},
	};
	

	private static final String[][] UPDATERELEASENOTES_PROPERTY_BINDINGS = new String[][] {
		{"#{updateReleaseNotes.authCredentials.authenticationMethod}", "1"},
		{"#{updateReleaseNotes.authCredentials.requiresAuth}", "true"},
		{"#{updateReleaseNotes.endpointAddress}", "#{environment[\"wsclient-endpointAddress\"]}/ws/BSU_Config.WSD:updateReleaseNotes_WSD"},
		{"#{updateReleaseNotes.authCredentials.userName}", "#{environment[\"wsclient-username\"]}"},
		{"#{updateReleaseNotes.authCredentials.password}", "#{environment[\"wsclient-password\"]}"},
		{"#{updateReleaseNotes.parameters.updateReleaseNotes.release_id}", "#{AddDropToReleaseDefaultviewView.release_id}"},
		{"#{updateReleaseNotes.parameters.updateReleaseNotes.notes_in}", "#{AddDropToReleaseDefaultviewView.getReleaseNote.result.note}"},
	};
	private static final String[][] UNRELEASEDDROPSPROVIDER_PROPERTY_BINDINGS = new String[][] {
		{"#{unReleasedDropsProvider.rowVariable}", "unReleasedDrop"},
		{"#{unReleasedDropsProvider.valueBinding}", "#{unReleasedDrop.DROP_ID}"},
		{"#{unReleasedDropsProvider.labelBinding}", "#{unReleasedDrop.DROP_ID}"},
		{"#{unReleasedDropsProvider.array}", "#{AddDropToReleaseDefaultviewView.getUnReleasedDrops.result.unReleasedDrops}"},
	};
	private static final String[][] GETRELEASENOTICE_PROPERTY_BINDINGS = new String[][] {
		{"#{getReleaseNotice.authCredentials.authenticationMethod}", "1"},
		{"#{getReleaseNotice.authCredentials.requiresAuth}", "true"},
		{"#{getReleaseNotice.autoRefresh}", "false"},
		{"#{getReleaseNotice.endpointAddress}", "#{environment[\"wsclient-endpointAddress\"]}/ws/Unit_Testing_services.Reports.flow:FS_getReleaseNotice_WSD"},
		{"#{getReleaseNotice.authCredentials.userName}", "#{environment[\"wsclient-username\"]}"},
		{"#{getReleaseNotice.authCredentials.password}", "#{environment[\"wsclient-password\"]}"},
		{"#{getReleaseNotice.parameters.fs_getreleasenotice.emailAddress}", "#{AddDropToReleaseDefaultviewView.email}"},
	};
	private transient caf.war.CONFIG_UI_DeploymentV95.wsclient.bsu_config.wsd.updatesoftwareversion_wsd.UpdateSoftwareVersion_WSC updateSoftwareVersion = null;
	private static final String[][] UPDATESOFTWAREVERSION_PROPERTY_BINDINGS = new String[][] {
		{"#{updateSoftwareVersion.authCredentials.authenticationMethod}", "1"},
		{"#{updateSoftwareVersion.authCredentials.requiresAuth}", "true"},
		{"#{updateSoftwareVersion.endpointAddress}", "#{environment[\"wsclient-endpointAddress\"]}/ws/BSU_Config.WSD:updateSoftwareVersion_WSD"},
		{"#{updateSoftwareVersion.authCredentials.userName}", "#{environment[\"wsclient-username\"]}"},
		{"#{updateSoftwareVersion.authCredentials.password}", "#{environment[\"wsclient-password\"]}"},
	};
	/**
	 * Initialize page
	 */
	public String initialize() {
		try {
		    resolveDataBinding(INITIALIZE_PROPERTY_BINDINGS, null, "initialize", true, false);

		} catch (Exception e) {
			error(e);
			log(e);
		}
		return null;
	}

	public com.webmethods.caf.adddroptorelease.AddDropToRelease getAddDropToRelease()  {
		if (addDropToRelease == null) {
		    addDropToRelease = (com.webmethods.caf.adddroptorelease.AddDropToRelease)resolveExpression("#{AddDropToRelease}");
		}
		return addDropToRelease;
	}

	public com.webmethods.caf.wsclient.bsu_config.wsd.getunreleaseddrops_wsd.GetUnReleasedDrops_WSC getGetUnReleasedDrops()  {
		if (getUnReleasedDrops == null) {
		    getUnReleasedDrops = (com.webmethods.caf.wsclient.bsu_config.wsd.getunreleaseddrops_wsd.GetUnReleasedDrops_WSC)resolveExpression("#{GetUnReleasedDrops}");
		}
	
	    resolveDataBinding(GETUNRELEASEDDROPS_PROPERTY_BINDINGS, getUnReleasedDrops, "getUnReleasedDrops", false, false);
		return getUnReleasedDrops;
	}

	public com.webmethods.caf.wsclient.bsu_config.wsd.appenddroptorelease_wsd.AppendDropToRelease_WSC getAppendDropToRelease()  {
		if (appendDropToRelease == null) {
		    appendDropToRelease = (com.webmethods.caf.wsclient.bsu_config.wsd.appenddroptorelease_wsd.AppendDropToRelease_WSC)resolveExpression("#{AppendDropToRelease}");
		}
	
	    resolveDataBinding(APPENDDROPTORELEASE_PROPERTY_BINDINGS, appendDropToRelease, "appendDropToRelease", false, false);
		return appendDropToRelease;
	}

	public com.webmethods.caf.wsclient.bsu_config.wsd.getreldropdesc_wsd.GetRelDropDesc_WSC getGetRelDropDesc()  {
		if (getRelDropDesc == null) {
		    getRelDropDesc = (com.webmethods.caf.wsclient.bsu_config.wsd.getreldropdesc_wsd.GetRelDropDesc_WSC)resolveExpression("#{GetRelDropDesc}");
		}
	
	    resolveDataBinding(GETRELDROPDESC_PROPERTY_BINDINGS, getRelDropDesc, "getRelDropDesc", false, false);
		return getRelDropDesc;
	}

	public com.webmethods.caf.wsclient.bsu_config.wsd.getreleasecount_wsd.GetReleaseCount_WSC getGetReleaseCount()  {
		if (getReleaseCount == null) {
		    getReleaseCount = (com.webmethods.caf.wsclient.bsu_config.wsd.getreleasecount_wsd.GetReleaseCount_WSC)resolveExpression("#{GetReleaseCount}");
		}
	
	    resolveDataBinding(GETRELEASECOUNT_PROPERTY_BINDINGS, getReleaseCount, "getReleaseCount", false, false);
		return getReleaseCount;
	}

	public com.webmethods.caf.wsclient.bsu_config.wsd.sealrelease_wsd.SealRelease_WSC getSealRelease()  {
		if (sealRelease == null) {
		    sealRelease = (com.webmethods.caf.wsclient.bsu_config.wsd.sealrelease_wsd.SealRelease_WSC)resolveExpression("#{SealRelease}");
		}
	
	    resolveDataBinding(SEALRELEASE_PROPERTY_BINDINGS, sealRelease, "sealRelease", false, false);
		return sealRelease;
	}

	public com.webmethods.caf.faces.data.object.BoundPropertiesSelectItemGroupProvider getUnReleasedDropsProvider()  {
		if (unReleasedDropsProvider == null) {
		    unReleasedDropsProvider = (com.webmethods.caf.faces.data.object.BoundPropertiesSelectItemGroupProvider)resolveExpression("#{UnReleasedDropsProvider}");
		}
	
	    resolveDataBinding(UNRELEASEDDROPSPROVIDER_PROPERTY_BINDINGS, unReleasedDropsProvider, "unReleasedDropsProvider", false, false);
		return unReleasedDropsProvider;
	}

	public com.webmethods.caf.faces.data.object.ListTableContentProvider getReleaseDropsProvider()  {
		if (releaseDropsProvider == null) {
		    releaseDropsProvider = (com.webmethods.caf.faces.data.object.ListTableContentProvider)resolveExpression("#{ReleaseDropsProvider}");
		}
	
	    resolveDataBinding(RELEASEDROPSPROVIDER_PROPERTY_BINDINGS, releaseDropsProvider, "releaseDropsProvider", false, false);
		return releaseDropsProvider;
	}
	
	public com.webmethods.caf.wsclient.bsu_config.wsd.getreleasenote_wsd.GetReleaseNote_WSC getGetReleaseNote()  {
		if (getReleaseNote == null) {
		    getReleaseNote = (com.webmethods.caf.wsclient.bsu_config.wsd.getreleasenote_wsd.GetReleaseNote_WSC)resolveExpression("#{GetReleaseNote}");
		}
	
	    resolveDataBinding(GETRELEASENOTE_PROPERTY_BINDINGS, getReleaseNote, "getReleaseNote", false, false);
		return getReleaseNote;
	}
	public com.webmethods.caf.wsclient.bsu_config.wsd.updatereleasenotes_wsd.UpdateReleaseNotes_WSC getUpdateReleaseNotes()  {
		if (updateReleaseNotes == null) {
		    updateReleaseNotes = (com.webmethods.caf.wsclient.bsu_config.wsd.updatereleasenotes_wsd.UpdateReleaseNotes_WSC)resolveExpression("#{UpdateReleaseNotes}");
		}
	
	    resolveDataBinding(UPDATERELEASENOTES_PROPERTY_BINDINGS, updateReleaseNotes, "updateReleaseNotes", false, false);
		return updateReleaseNotes;
	}
	public com.webmethods.caf.wsclient.unit_testing_services.reports.flow.fs_getreleasenotice_wsd.GetReleaseNotice_WSC getGetReleaseNotice()  {
		if (getReleaseNotice == null) {
		    getReleaseNotice = (com.webmethods.caf.wsclient.unit_testing_services.reports.flow.fs_getreleasenotice_wsd.GetReleaseNotice_WSC)resolveExpression("#{GetReleaseNotice}");
		}
	
	    resolveDataBinding(GETRELEASENOTICE_PROPERTY_BINDINGS, getReleaseNotice, "getReleaseNotice", false, false);
		return getReleaseNotice;
	}
	
	public caf.war.CONFIG_UI_DeploymentV95.wsclient.bsu_config.wsd.updatesoftwareversion_wsd.UpdateSoftwareVersion_WSC getUpdateSoftwareVersion()  {
		if (updateSoftwareVersion == null) {
		    updateSoftwareVersion = (caf.war.CONFIG_UI_DeploymentV95.wsclient.bsu_config.wsd.updatesoftwareversion_wsd.UpdateSoftwareVersion_WSC)resolveExpression("#{UpdateSoftwareVersion}");
		}
	
	    resolveDataBinding(UPDATESOFTWAREVERSION_PROPERTY_BINDINGS, updateSoftwareVersion, "updateSoftwareVersion", false, false);
		return updateSoftwareVersion;
	}


	
	public java.lang.String getRelease_id()  {
		
		return release_id;
	}

	public void setRelease_id(java.lang.String release_id)  {
		this.release_id = release_id;
	}

	public java.lang.String getDrop_id()  {
		
		return drop_id;
	}

	public void setDrop_id(java.lang.String drop_id)  {
		this.drop_id = drop_id;
	}

	public String addDropAction() {
		
		this.getAppendDropToRelease().getParameters().getAppendDropToRelease().setDrop_id(getDrop_id());
		this.getAppendDropToRelease().getParameters().getAppendDropToRelease().setRelease_id(getRelease_id());
		this.getAppendDropToRelease().refresh();	
		// Call service to update software version in CONFIG_DATA
		if (!getAppendDropToRelease().getResult().isIsErrorPresent()) {
			getUpdateSoftwareVersion().getParameters().getUpdateSoftwareVersion().setRelease_id(getRelease_id());
			getUpdateSoftwareVersion().getParameters().getUpdateSoftwareVersion().setDrop_id(getDrop_id());
			getUpdateSoftwareVersion().refresh();
		}
				
		return null;
	}

	public String sealReleaseAction() {
		this.getSealRelease().getParameters().getSealRelease().setRelease_id(getRelease_id());
		this.getSealRelease().refresh();
	    
		return null;
	}

	/**
	 * beforeRenderResponse()
	 */
	@Override
	protected void beforeRenderResponse() {
		this.getGetReleaseCount().refresh();	
		this.setRelease_id(this.getGetReleaseCount().getResult().getLatestRelease());
		this.getGetRelDropDesc().getParameters().getGetRelDropDesc().setRelease_id(this.getRelease_id());
		this.getGetRelDropDesc().refresh();
		this.getGetUnReleasedDrops().refresh();
		this.getGetReleaseNote().getParameters().getGetReleaseNote().setRelease_id(this.getRelease_id());
		this.getGetReleaseNote().refresh();
		super.beforeRenderResponse();
	}

	public String updateReleaseNote() {
		this.getUpdateReleaseNotes().refresh();

		return null;
	}

	

	public String sendReleaseNotice() {
		// Format release id
	    String release = "L" + getRelease_id();
	    release = release.replace(".", "-");
	    this.getGetReleaseNotice().getParameters().getFs_getreleasenotice().setRelease(release);
		if (getGetReleaseNotice().getParameters().getFs_getreleasenotice().getEmailAddress() != null
				&& !"".equalsIgnoreCase(getGetReleaseNotice().getParameters().getFs_getreleasenotice().getEmailAddress())) {
			this.getGetReleaseNotice().refresh();
		}
		return null;
	}

	public java.lang.String getEmail()  {
		
		return email;
	}

	public void setEmail(java.lang.String email)  {
		this.email = email;
	}






	
}