/**
 * 
 */
package com.webmethods.caf.releasedeploymentssummary;

import java.text.SimpleDateFormat;
import java.util.ArrayList;

import com.webmethods.caf.wsclient.bsu_config.wsd.getreleasedeploymentssummary.DropDetails;
import com.webmethods.caf.wsclient.bsu_config.wsd.getreleasedeploymentssummary.ReleaseDeployments;

/**
 * @author BSU-User
 *
 */

public class ReleaseDeploymentsSummaryDefaultviewView  extends   com.webmethods.caf.faces.bean.BasePageBean {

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
	private transient com.webmethods.caf.releasedeploymentssummary.ReleaseDeploymentsSummary releaseDeploymentsSummary = null;
	private transient com.webmethods.caf.wsclient.bsu_config.wsd.getreleasedeploymentssummary.GetReleaseDeploymentsSummary_WSC getReleaseDeploymentsSummary = null;
	private transient ArrayList<ReleaseSummaryTreeLine> releaseSummaryTree = null;
	private static final String[][] GETRELEASEDEPLOYMENTSSUMMARY_PROPERTY_BINDINGS = new String[][] {
		{"#{getReleaseDeploymentsSummary.authCredentials.authenticationMethod}", "1"},
		{"#{getReleaseDeploymentsSummary.authCredentials.requiresAuth}", "true"},
		{"#{getReleaseDeploymentsSummary.autoRefresh}", "false"},
		{"#{getReleaseDeploymentsSummary.endpointAddress}", "#{environment[\"wsclient-endpointAddress\"]}/ws/BSU_Config.WSD:getReleaseDeploymentsSummary"},
		{"#{getReleaseDeploymentsSummary.authCredentials.userName}", "#{environment[\"wsclient-username\"]}"},
		{"#{getReleaseDeploymentsSummary.authCredentials.password}", "#{environment[\"wsclient-password\"]}"},
	};
	
	private static final String[][] RELEASESUMMARYTREE_PROPERTY_BINDINGS = new String[][] {
	};
	private transient com.webmethods.caf.faces.data.tree.object.ListTreeContentProvider releaseSummaryTreeProvider = null;
	private static final String[][] RELEASESUMMARYTREEPROVIDER_PROPERTY_BINDINGS = new String[][] {
		{"#{releaseSummaryTreeProvider.rowType}", "com.webmethods.caf.releasedeploymentssummary.ReleaseSummaryTreeLine"},
		{"#{releaseSummaryTreeProvider.rowVariable}", "releaseSummaryTree"},
		{"#{releaseSummaryTreeProvider.rowIdBinding}", "#{releaseSummaryTree.rowId}"},
		{"#{releaseSummaryTreeProvider.list}", "#{ReleaseDeploymentsSummaryDefaultviewView.releaseSummaryTree}"},
		{"#{releaseSummaryTreeProvider.parentIdBinding}", "#{releaseSummaryTree.parentRowId}"},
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

	public com.webmethods.caf.releasedeploymentssummary.ReleaseDeploymentsSummary getReleaseDeploymentsSummary()  {
		if (releaseDeploymentsSummary == null) {
		    releaseDeploymentsSummary = (com.webmethods.caf.releasedeploymentssummary.ReleaseDeploymentsSummary)resolveExpression("#{ReleaseDeploymentsSummary}");
		}
		return releaseDeploymentsSummary;
	}

	public com.webmethods.caf.wsclient.bsu_config.wsd.getreleasedeploymentssummary.GetReleaseDeploymentsSummary_WSC getGetReleaseDeploymentsSummary()  {
		if (getReleaseDeploymentsSummary == null) {
		    getReleaseDeploymentsSummary = (com.webmethods.caf.wsclient.bsu_config.wsd.getreleasedeploymentssummary.GetReleaseDeploymentsSummary_WSC)resolveExpression("#{GetReleaseDeploymentsSummary}");
		}
	
	    resolveDataBinding(GETRELEASEDEPLOYMENTSSUMMARY_PROPERTY_BINDINGS, getReleaseDeploymentsSummary, "getReleaseDeploymentsSummary", false, false);
		return getReleaseDeploymentsSummary;
	}

	public java.util.ArrayList<com.webmethods.caf.releasedeploymentssummary.ReleaseSummaryTreeLine> getReleaseSummaryTree()  {
		if (releaseSummaryTree == null) {
		    releaseSummaryTree = new java.util.ArrayList<com.webmethods.caf.releasedeploymentssummary.ReleaseSummaryTreeLine>();
		}
	
	    resolveDataBinding(RELEASESUMMARYTREE_PROPERTY_BINDINGS, releaseSummaryTree, "releaseSummaryTree", false, false);
		return releaseSummaryTree;
	}


	@Override
	protected void beforeRenderResponse() {
		super.beforeRenderResponse();
		this.processReleaseTreeInfo();
	}

	private void processReleaseTreeInfo() {
		this.getReleaseSummaryTree().clear();
		this.getGetReleaseDeploymentsSummary().refresh();
		com.webmethods.caf.wsclient.bsu_config.wsd.getreleasedeploymentssummary.ReleaseDeployments[] releases = this.getGetReleaseDeploymentsSummary().getResult().getReleaseDeployments();
		ArrayList<ReleaseSummaryTreeLine> releaseSummaryTree = this.getReleaseSummaryTree();
		ReleaseSummaryTreeLine releaseTreeLine = new ReleaseSummaryTreeLine();
		int rowId = 0;
		int parentRowId = 0;
		if (releases != null && releases.length > 0) {
			for (com.webmethods.caf.wsclient.bsu_config.wsd.getreleasedeploymentssummary.ReleaseDeployments release : releases) {
				releaseTreeLine = processRelease(rowId, release);
				releaseSummaryTree.add(releaseTreeLine);
				releaseTreeLine = null;
				parentRowId = rowId;
				rowId++;
				rowId = processDrops(rowId, parentRowId, releaseSummaryTree, release);
			}
		}
		this.getReleaseSummaryTreeProvider().refresh();
	}

	private ReleaseSummaryTreeLine processRelease(int rowId, ReleaseDeployments release) {
		ReleaseSummaryTreeLine releaseSummaryTreeLine = new ReleaseSummaryTreeLine();
		releaseSummaryTreeLine.setRowId(Integer.toString(rowId));
		releaseSummaryTreeLine.setNodeName("Release " + release.getRELEASE_ID());
		this.updateReleaseLine(release, releaseSummaryTreeLine);
		return releaseSummaryTreeLine;
	}

	private void updateReleaseLine(
		com.webmethods.caf.wsclient.bsu_config.wsd.getreleasedeploymentssummary.ReleaseDeployments release, ReleaseSummaryTreeLine releaseSummaryTreeLine) {
		releaseSummaryTreeLine.setReleaseId(release.getRELEASE_ID());
		SimpleDateFormat sdf = new SimpleDateFormat("dd-MM-yyyy");
		String creationDate = sdf.format(release.getCREATION_DATE());
		releaseSummaryTreeLine.setCreationDate(creationDate);
		releaseSummaryTreeLine.setCreatedBy(release.getCREATED_BY().toUpperCase());
		releaseSummaryTreeLine.setSealed(release.getSEALED());
		releaseSummaryTreeLine.setValid(release.getVALID());
		
	}

	private int processDrops(int rowId, int parentRowId,
		ArrayList<ReleaseSummaryTreeLine> releaseSummaryTree, ReleaseDeployments release) {
		ReleaseSummaryTreeLine releaseTreeLine;
		com.webmethods.caf.wsclient.bsu_config.wsd.getreleasedeploymentssummary.DropDetails[] drops = release.getDropDetails();
		if (drops != null && drops.length > 0) {
			for (com.webmethods.caf.wsclient.bsu_config.wsd.getreleasedeploymentssummary.DropDetails drop : drops) {
				releaseTreeLine = new ReleaseSummaryTreeLine();
				this.updateInstalmentLine(rowId, parentRowId, releaseTreeLine, drop);
				releaseSummaryTree.add(releaseTreeLine);
				releaseTreeLine = null;
				rowId++;
			}
		} else {
			releaseTreeLine = new ReleaseSummaryTreeLine();
			if (release.getSEALED().equalsIgnoreCase("Y")) {
				this.updateInstalmentLine(rowId, parentRowId, releaseTreeLine,createUnspecifiedDropRecord());
			} else {
				this.updateInstalmentLine(rowId, parentRowId, releaseTreeLine,createUnloggedDropRecord());
			}
			releaseSummaryTree.add(releaseTreeLine);
			releaseTreeLine = null;
			rowId++;
		}
		return rowId;
	}

	private void updateInstalmentLine(int rowId, int parentRowId,
		ReleaseSummaryTreeLine releaseTreeLine, DropDetails drop) {
		releaseTreeLine.setRowId(Integer.toString(rowId));
		releaseTreeLine.setParentRowId(Integer.toString(parentRowId));
		releaseTreeLine.setNodeName( "Drop " + drop.getDropId());
		releaseTreeLine.setDropId(drop.getDropId());
		releaseTreeLine.setDescription(drop.getDescription());
		releaseTreeLine.setHasDB(drop.getHasDB());
		releaseTreeLine.setHasIS(drop.getHasIS());
		releaseTreeLine.setHasMWS(drop.getHasMWS());
		releaseTreeLine.setHasWiring(drop.getHasWiring());
		releaseTreeLine.setDropCreatedDate(drop.getCreatedDate());
		releaseTreeLine.setDropCreatedBy(drop.getCreatedBy().toUpperCase());
	}

	/**
	 * @return DropDetails
	 */
	private DropDetails createUnspecifiedDropRecord() {
		DropDetails drop = new DropDetails();
		drop.setCreatedBy("");
		drop.setCreatedDate("");
		drop.setDropId("Unspecified");
		drop.setDescription("No drops have been logged");
		drop.setHasDB("");
		drop.setHasIS("");
		drop.setHasMWS("");
		drop.setHasWiring("");
		return drop;
	}
	
	/**
	 * @return DropDetails
	 */
	private DropDetails createUnloggedDropRecord() {
		DropDetails drop = new DropDetails();
		drop.setCreatedBy("");
		drop.setCreatedDate("");
		drop.setDropId("Unspecified");
		drop.setDescription("No drops are added yet");
		drop.setHasDB("?");
		drop.setHasIS("?");
		drop.setHasMWS("?");
		drop.setHasWiring("?");
		return drop;
	}

	public com.webmethods.caf.faces.data.tree.object.ListTreeContentProvider getReleaseSummaryTreeProvider()  {
		if (releaseSummaryTreeProvider == null) {
		    releaseSummaryTreeProvider = (com.webmethods.caf.faces.data.tree.object.ListTreeContentProvider)resolveExpression("#{ReleaseSummaryTreeProvider}");
		}
	
	    resolveDataBinding(RELEASESUMMARYTREEPROVIDER_PROPERTY_BINDINGS, releaseSummaryTreeProvider, "releaseSummaryTreeProvider", false, false);
		return releaseSummaryTreeProvider;
	}


	
}