/**
 * 
 */
package com.webmethods.caf.addassetrecords;

import java.util.ArrayList;

/**
 * @author BSU-User
 *
 */

public class AddAssetRecordsDefaultviewView  extends   com.webmethods.caf.faces.bean.BasePageBean {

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
	private transient com.webmethods.caf.addassetrecords.AddAssetRecords addAssetRecords = null;
	private transient com.webmethods.caf.wsclient.bsu_config.wsd.getdropdeploymentsealedcount_wsd.GetDropDeploymentSealedCount_WSC getDropDeploymentSealedCount = null;
	private transient com.webmethods.caf.wsclient.bsu_config.wsd.getdropdeploymentrecord_wsd.GetDropDeploymentRecord_WSC getDropDeploymentRecord = null;
	private transient com.webmethods.caf.wsclient.bsu_config.wsd.getallpackageinfo_wsd.GetAllIPackageInfo_WSC getAllIPackageInfo = null;
	private transient com.webmethods.caf.wsclient.bsu_config.wsd.getassettypes_wsd.GetAssetTypes_WSC getAssetTypes = null;
	private transient com.webmethods.caf.wsclient.bsu_config.wsd.getdbassettypes_wsd.GetDbAssetTypes_WSC getDbAssetTypes = null;
	private transient com.webmethods.caf.wsclient.bsu_config.wsd.getdbfiles_wsd.Get_DBAssets_WSC get_DBAssets = null;
	private transient com.webmethods.caf.wsclient.bsu_config.wsd.getisassets_wsd.Get_ISAssets_WSC get_ISAssets = null;
	private transient com.webmethods.caf.wsclient.bsu_config.wsd.getisassettypes_wsd.GetIsAssetTypes_WSC getIsAssetTypes = null;
	private transient com.webmethods.caf.wsclient.bsu_config.wsd.getbpmassettypes_wsd.GetBpmAssetTypes_WSC getBpmAssetTypes = null;
	private transient com.webmethods.caf.wsclient.bsu_config.wsd.getbpmassets_wsd.Get_BPMAssets_WSC get_BPMAssets = null;
	private transient com.webmethods.caf.wsclient.bsu_config.wsd.getmwsassets_wsd.Get_MWSAssets_WSC get_MWSAssets = null;
	private transient com.webmethods.caf.wsclient.bsu_config.wsd.getmwsassettypes_wsd.GetMwsAssetTypes_WSC getMwsAssetTypes = null;
	private transient com.webmethods.caf.wsclient.bsu_config.wsd.createdropcontentsrecord_wsd.CreateDropContentsRecord_WSC createDropContentsRecord = null;
	private transient com.webmethods.caf.wsclient.bsu_config.wsd.updatedropdeployment_wsd.UpdateDropDeployment_WSC updateDropDeployment = null;
	private transient com.webmethods.caf.wsclient.bsu_config.wsd.updatedropcontents_wsd.UpdateDropContents_WSC updateDropContents = null;
	private static final String[][] GETDROPDEPLOYMENTSEALEDCOUNT_PROPERTY_BINDINGS = new String[][] {
		{"#{getDropDeploymentSealedCount.authCredentials.authenticationMethod}", "1"},
		{"#{getDropDeploymentSealedCount.authCredentials.requiresAuth}", "true"},
		{"#{getDropDeploymentSealedCount.autoRefresh}", "false"},
		{"#{getDropDeploymentSealedCount.endpointAddress}", "#{environment[\"wsclient-endpointAddress\"]}/ws/BSU_Config.WSD:getDropDeploymentSealedCount_WSD"},
		{"#{getDropDeploymentSealedCount.authCredentials.userName}", "#{environment[\"wsclient-username\"]}"},
		{"#{getDropDeploymentSealedCount.authCredentials.password}", "#{environment[\"wsclient-password\"]}"},
	};
	private static final String[][] GETALLIPACKAGEINFO_PROPERTY_BINDINGS = new String[][] {
		{"#{getAllIPackageInfo.authCredentials.authenticationMethod}", "1"},
		{"#{getAllIPackageInfo.authCredentials.requiresAuth}", "true"},
		{"#{getAllIPackageInfo.autoRefresh}", "false"},
		{"#{getAllIPackageInfo.endpointAddress}", "#{environment[\"wsclient-endpointAddress\"]}/ws/BSU_Config.WSD:getAllPackageInfo_WSD"},
		{"#{getAllIPackageInfo.authCredentials.userName}", "#{environment[\"wsclient-username\"]}"},
		{"#{getAllIPackageInfo.authCredentials.password}", "#{environment[\"wsclient-password\"]}"},
	};
	private static final String[][] GETDROPDEPLOYMENTRECORD_PROPERTY_BINDINGS = new String[][] {
		{"#{getDropDeploymentRecord.authCredentials.authenticationMethod}", "1"},
		{"#{getDropDeploymentRecord.authCredentials.requiresAuth}", "true"},
		{"#{getDropDeploymentRecord.autoRefresh}", "false"},
		{"#{getDropDeploymentRecord.endpointAddress}", "#{environment[\"wsclient-endpointAddress\"]}/ws/BSU_Config.WSD:getDropDeploymentRecord_WSD"},
		{"#{getDropDeploymentRecord.authCredentials.userName}", "#{environment[\"wsclient-username\"]}"},
		{"#{getDropDeploymentRecord.authCredentials.password}", "#{environment[\"wsclient-password\"]}"},
	};
	private static final String[][] GETASSETTYPES_PROPERTY_BINDINGS = new String[][] {
		{"#{getAssetTypes.authCredentials.authenticationMethod}", "1"},
		{"#{getAssetTypes.authCredentials.requiresAuth}", "true"},
		{"#{getAssetTypes.autoRefresh}", "false"},
		{"#{getAssetTypes.endpointAddress}", "#{environment[\"wsclient-endpointAddress\"]}/ws/BSU_Config.WSD:getAssetTypes_WSD"},
		{"#{getAssetTypes.authCredentials.userName}", "#{environment[\"wsclient-username\"]}"},
		{"#{getAssetTypes.authCredentials.password}", "#{environment[\"wsclient-password\"]}"},
	};
	private static final String[][] GETDBASSETTYPES_PROPERTY_BINDINGS = new String[][] {
		{"#{getDbAssetTypes.authCredentials.authenticationMethod}", "1"},
		{"#{getDbAssetTypes.authCredentials.requiresAuth}", "true"},
		{"#{getDbAssetTypes.autoRefresh}", "false"},
		{"#{getDbAssetTypes.endpointAddress}", "#{environment[\"wsclient-endpointAddress\"]}/ws/BSU_Config.WSD:getDbAssetTypes_WSD"},
		{"#{getDbAssetTypes.authCredentials.userName}", "#{environment[\"wsclient-username\"]}"},
		{"#{getDbAssetTypes.authCredentials.password}", "#{environment[\"wsclient-password\"]}"},
	};
	private static final String[][] GET_DBASSETS_PROPERTY_BINDINGS = new String[][] {
		{"#{get_DBAssets.authCredentials.authenticationMethod}", "1"},
		{"#{get_DBAssets.authCredentials.requiresAuth}", "true"},
		{"#{get_DBAssets.autoRefresh}", "false"},
		{"#{get_DBAssets.endpointAddress}", "#{environment[\"wsclient-endpointAddress\"]}/ws/BSU_Config.WSD:getDBFiles_WSD"},
		{"#{get_DBAssets.authCredentials.userName}", "#{environment[\"wsclient-username\"]}"},
		{"#{get_DBAssets.authCredentials.password}", "#{environment[\"wsclient-password\"]}"},
	};
	private static final String[][] GETISASSETTYPES_PROPERTY_BINDINGS = new String[][] {
		{"#{getIsAssetTypes.authCredentials.authenticationMethod}", "1"},
		{"#{getIsAssetTypes.authCredentials.requiresAuth}", "true"},
		{"#{getIsAssetTypes.autoRefresh}", "false"},
		{"#{getIsAssetTypes.endpointAddress}", "#{environment[\"wsclient-endpointAddress\"]}/ws/BSU_Config.WSD:getIsAssetTypes_WSD"},
		{"#{getIsAssetTypes.authCredentials.userName}", "#{environment[\"wsclient-username\"]}"},
		{"#{getIsAssetTypes.authCredentials.password}", "#{environment[\"wsclient-password\"]}"},
	};
	private static final String[][] GET_BPMASSETS_PROPERTY_BINDINGS = new String[][] {
		{"#{get_BPMAssets.authCredentials.authenticationMethod}", "1"},
		{"#{get_BPMAssets.authCredentials.requiresAuth}", "true"},
		{"#{get_BPMAssets.autoRefresh}", "false"},
		{"#{get_BPMAssets.endpointAddress}", "#{environment[\"wsclient-endpointAddress\"]}/ws/BSU_Config.WSD:getBPMAssets_WSD"},
		{"#{get_BPMAssets.authCredentials.userName}", "#{environment[\"wsclient-username\"]}"},
		{"#{get_BPMAssets.authCredentials.password}", "#{environment[\"wsclient-password\"]}"},
	};
	private static final String[][] GETMWSASSETTYPES_PROPERTY_BINDINGS = new String[][] {
		{"#{getMwsAssetTypes.authCredentials.authenticationMethod}", "1"},
		{"#{getMwsAssetTypes.authCredentials.requiresAuth}", "true"},
		{"#{getMwsAssetTypes.autoRefresh}", "false"},
		{"#{getMwsAssetTypes.endpointAddress}", "#{environment[\"wsclient-endpointAddress\"]}/ws/BSU_Config.WSD:getMwsAssetTypes_WSD"},
		{"#{getMwsAssetTypes.authCredentials.userName}", "#{environment[\"wsclient-username\"]}"},
		{"#{getMwsAssetTypes.authCredentials.password}", "#{environment[\"wsclient-password\"]}"},
	};
	private static final String[][] UPDATEDROPCONTENTS_PROPERTY_BINDINGS = new String[][] {
		{"#{updateDropContents.authCredentials.authenticationMethod}", "1"},
		{"#{updateDropContents.authCredentials.requiresAuth}", "true"},
		{"#{updateDropContents.autoRefresh}", "false"},
		{"#{updateDropContents.endpointAddress}", "#{environment[\"wsclient-endpointAddress\"]}/ws/BSU_Config.WSD:updateDropContents_WSD"},
		{"#{updateDropContents.authCredentials.userName}", "#{environment[\"wsclient-username\"]}"},
		{"#{updateDropContents.authCredentials.password}", "#{environment[\"wsclient-password\"]}"},
	};
	private static final String[][] GET_ISASSETS_PROPERTY_BINDINGS = new String[][] {
		{"#{get_ISAssets.authCredentials.authenticationMethod}", "1"},
		{"#{get_ISAssets.authCredentials.requiresAuth}", "true"},
		{"#{get_ISAssets.autoRefresh}", "false"},
		{"#{get_ISAssets.endpointAddress}", "#{environment[\"wsclient-endpointAddress\"]}/ws/BSU_Config.WSD:getISAssets_WSD"},
		{"#{get_ISAssets.authCredentials.userName}", "#{environment[\"wsclient-username\"]}"},
		{"#{get_ISAssets.authCredentials.password}", "#{environment[\"wsclient-password\"]}"},
		{"#{get_ISAssets.parameters.get_ISAssets.assetType}", "#{AddAssetRecordsDefaultviewView.isAssetTypeId}"},
	};
	private static final String[][] GET_MWSASSETS_PROPERTY_BINDINGS = new String[][] {
		{"#{get_MWSAssets.authCredentials.authenticationMethod}", "1"},
		{"#{get_MWSAssets.authCredentials.requiresAuth}", "true"},
		{"#{get_MWSAssets.autoRefresh}", "false"},
		{"#{get_MWSAssets.endpointAddress}", "#{environment[\"wsclient-endpointAddress\"]}/ws/BSU_Config.WSD:getMWSAssets_WSD"},
		{"#{get_MWSAssets.authCredentials.userName}", "#{environment[\"wsclient-username\"]}"},
		{"#{get_MWSAssets.authCredentials.password}", "#{environment[\"wsclient-password\"]}"},
		{"#{get_MWSAssets.parameters.get_MWSAssets.mwsAssetType}", "#{AddAssetRecordsDefaultviewView.mwsAssetTypeId}"},
	};
	private static final String[][] CREATEDROPCONTENTSRECORD_PROPERTY_BINDINGS = new String[][] {
		{"#{createDropContentsRecord.authCredentials.authenticationMethod}", "1"},
		{"#{createDropContentsRecord.authCredentials.requiresAuth}", "true"},
		{"#{createDropContentsRecord.autoRefresh}", "false"},
		{"#{createDropContentsRecord.endpointAddress}", "#{environment[\"wsclient-endpointAddress\"]}/ws/BSU_Config.WSD:createDropContentsRecord_WSD"},
		{"#{createDropContentsRecord.authCredentials.userName}", "#{environment[\"wsclient-username\"]}"},
		{"#{createDropContentsRecord.authCredentials.password}", "#{environment[\"wsclient-password\"]}"},
		{"#{createDropContentsRecord.parameters.createDropContentsRecord.user_in}", "#{facesContext.externalContext.userPrincipal.name}"},
	};
	private static final String[][] UPDATEDROPDEPLOYMENT_PROPERTY_BINDINGS = new String[][] {
		{"#{updateDropDeployment.authCredentials.authenticationMethod}", "1"},
		{"#{updateDropDeployment.authCredentials.requiresAuth}", "true"},
		{"#{updateDropDeployment.autoRefresh}", "false"},
		{"#{updateDropDeployment.endpointAddress}", "#{environment[\"wsclient-endpointAddress\"]}/ws/BSU_Config.WSD:updateDropDeployment_WSD"},
		{"#{updateDropDeployment.authCredentials.userName}", "#{environment[\"wsclient-username\"]}"},
		{"#{updateDropDeployment.authCredentials.password}", "#{environment[\"wsclient-password\"]}"},
		{"#{updateDropDeployment.parameters.updateDropDeployment.user_in}", "#{facesContext.externalContext.userPrincipal.name}"},
	};
	
	private java.lang.String drop_id;
	private java.lang.String wiringFileName;
	private java.lang.String bpmAssetTypeId;
	private java.lang.String bpmFileName;
	private java.lang.String mwsAssetTypeId;
	private java.lang.String mwsFileName;
	private java.lang.String isAssetTypeId;
	private java.lang.String isFileName;
	private java.lang.String dbAssetTypeId;
	private java.lang.String dbFileName;
	private java.util.ArrayList<java.lang.String> addedFiles = null;
	private static final String[][] ADDEDFILES_PROPERTY_BINDINGS = new String[][] {
	};
	private Boolean pickedIsAssetType;
	private Boolean pickedMwsAssetType;
	private transient com.webmethods.caf.faces.data.object.BoundPropertiesSelectItemGroupProvider bpmAssetTypesProvider = null;
	private static final String[][] BPMASSETTYPESPROVIDER_PROPERTY_BINDINGS = new String[][] {
		{"#{bpmAssetTypesProvider.rowVariable}", "assetType"},
		{"#{bpmAssetTypesProvider.valueBinding}", "#{assetType.asset_type_id}"},
		{"#{bpmAssetTypesProvider.labelBinding}", "#{assetType.asset_type_description}"},
		{"#{bpmAssetTypesProvider.array}", "#{AddAssetRecordsDefaultviewView.getBpmAssetTypes.result.assetTypes}"},
	};
	private transient com.webmethods.caf.faces.data.object.BoundPropertiesSelectItemGroupProvider bpmAssetsProvider = null;
	private static final String[][] BPMASSETSPROVIDER_PROPERTY_BINDINGS = new String[][] {
		{"#{BpmAssetsProvider.rowVariable}", "BPMModel"},
		{"#{BpmAssetsProvider.valueBinding}", "#{BPMModel}"},
		{"#{BpmAssetsProvider.labelBinding}", "#{BPMModel}"},
		{"#{BpmAssetsProvider.array}", "#{AddAssetRecordsDefaultviewView.get_BPMAssets.result.BPMModels}"},
	};
	private transient com.webmethods.caf.faces.data.object.BoundPropertiesSelectItemGroupProvider mwsAssetTypesProvider = null;
	private transient com.webmethods.caf.faces.data.object.BoundPropertiesSelectItemGroupProvider isAssetTypesProvider = null;
	private transient com.webmethods.caf.faces.data.object.BoundPropertiesSelectItemGroupProvider dbAssetTypesProvider = null;
	private transient com.webmethods.caf.faces.data.object.BoundPropertiesSelectItemGroupProvider dbAssetsProvider = null;
	private static final String[][] DBASSETSPROVIDER_PROPERTY_BINDINGS = new String[][] {
		{"#{dbAssetsProvider.rowVariable}", "file"},
		{"#{dbAssetsProvider.valueBinding}", "#{file}"},
		{"#{dbAssetsProvider.labelBinding}", "#{file}"},
		{"#{dbAssetsProvider.array}", "#{AddAssetRecordsDefaultviewView.get_DBAssets.result.files}"},
	};
	private transient com.webmethods.caf.faces.data.object.ListTableContentProvider drop_contentsProvider = null;
	private transient com.webmethods.caf.faces.data.object.ListTableContentProvider addedFilesProvider = null;
	private static final String[][] ADDEDFILESPROVIDER_PROPERTY_BINDINGS = new String[][] {
		{"#{addedFilesProvider.rowType}", "java.lang.String"},
		{"#{addedFilesProvider.rowVariable}", "addedFile"},
		{"#{addedFilesProvider.list}", "#{AddAssetRecordsDefaultviewView.addedFiles}"},
	};
	private transient com.webmethods.caf.faces.data.object.BoundPropertiesSelectItemGroupProvider selectedMwsAssetsProvider = null;
	private transient com.webmethods.caf.faces.data.object.BoundPropertiesSelectItemGroupProvider selectedIsAssetsProvider = null;
	private static final String[][] SELECTEDISASSETSPROVIDER_PROPERTY_BINDINGS = new String[][] {
		{"#{selectedIsAssetsProvider.rowVariable}", "file"},
		{"#{selectedIsAssetsProvider.valueBinding}", "#{file}"},
		{"#{selectedIsAssetsProvider.labelBinding}", "#{file}"},
		{"#{selectedIsAssetsProvider.array}", "#{AddAssetRecordsDefaultviewView.get_ISAssets.result.files}"},
	};
	private static final String[][] MWSASSETTYPESPROVIDER_PROPERTY_BINDINGS = new String[][] {
		{"#{mwsAssetTypesProvider.rowVariable}", "assetType"},
		{"#{mwsAssetTypesProvider.valueBinding}", "#{assetType.asset_type_id}"},
		{"#{mwsAssetTypesProvider.labelBinding}", "#{assetType.asset_type_description}"},
		{"#{mwsAssetTypesProvider.array}", "#{AddAssetRecordsDefaultviewView.getMwsAssetTypes.result.assetTypes}"},
	};
	private static final String[][] ISASSETTYPESPROVIDER_PROPERTY_BINDINGS = new String[][] {
		{"#{isAssetTypesProvider.rowVariable}", "assetType"},
		{"#{isAssetTypesProvider.valueBinding}", "#{assetType.asset_type_id}"},
		{"#{isAssetTypesProvider.labelBinding}", "#{assetType.asset_type_description}"},
		{"#{isAssetTypesProvider.array}", "#{AddAssetRecordsDefaultviewView.getIsAssetTypes.result.assetTypes}"},
	};
	private static final String[][] DBASSETTYPESPROVIDER_PROPERTY_BINDINGS = new String[][] {
		{"#{dbAssetTypesProvider.rowVariable}", "assetType"},
		{"#{dbAssetTypesProvider.valueBinding}", "#{assetType.asset_type_id}"},
		{"#{dbAssetTypesProvider.labelBinding}", "#{assetType.asset_type_description}"},
		{"#{dbAssetTypesProvider.array}", "#{AddAssetRecordsDefaultviewView.getDbAssetTypes.result.assetTypes}"},
	};
	private static final String[][] DROP_CONTENTSPROVIDER_PROPERTY_BINDINGS = new String[][] {
		{"#{drop_contentsProvider.rowType}", "java.lang.String"},
		{"#{drop_contentsProvider.rowVariable}", "filename"},
		{"#{drop_contentsProvider.array}", "#{AddAssetRecordsDefaultviewView.getDropDeploymentRecord.result.assetDeploymentInfo.drop_contents}"},
	};
	private static final String[][] SELECTEDMWSASSETSPROVIDER_PROPERTY_BINDINGS = new String[][] {
		{"#{selectedMwsAssetsProvider.rowVariable}", "files"},
		{"#{selectedMwsAssetsProvider.valueBinding}", "#{files}"},
		{"#{selectedMwsAssetsProvider.labelBinding}", "#{files}"},
		{"#{selectedMwsAssetsProvider.array}", "#{AddAssetRecordsDefaultviewView.get_MWSAssets.result.files}"},
	};
	private transient com.webmethods.caf.IsPackages isPackages = null;
	private static final String[][] ISPACKAGES_PROPERTY_BINDINGS = new String[][] {
	};
	private static final String[][] GETBPMASSETTYPES_PROPERTY_BINDINGS = new String[][] {
		{"#{getBpmAssetTypes.authCredentials.authenticationMethod}", "1"},
		{"#{getBpmAssetTypes.authCredentials.requiresAuth}", "true"},
		{"#{getBpmAssetTypes.autoRefresh}", "false"},
		{"#{getBpmAssetTypes.endpointAddress}", "#{environment[\"wsclient-endpointAddress\"]}/ws/BSU_Config.WSD:getBpmAssetTypes_WSD"},
		{"#{getBpmAssetTypes.authCredentials.userName}", "#{environment[\"wsclient-username\"]}"},
		{"#{getBpmAssetTypes.authCredentials.password}", "#{environment[\"wsclient-password\"]}"},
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

	public com.webmethods.caf.addassetrecords.AddAssetRecords getAddAssetRecords()  {
		if (addAssetRecords == null) {
		    addAssetRecords = (com.webmethods.caf.addassetrecords.AddAssetRecords)resolveExpression("#{AddAssetRecords}");
		}
		return addAssetRecords;
	}

	public com.webmethods.caf.wsclient.bsu_config.wsd.getdropdeploymentsealedcount_wsd.GetDropDeploymentSealedCount_WSC getGetDropDeploymentSealedCount()  {
		if (getDropDeploymentSealedCount == null) {
		    getDropDeploymentSealedCount = (com.webmethods.caf.wsclient.bsu_config.wsd.getdropdeploymentsealedcount_wsd.GetDropDeploymentSealedCount_WSC)resolveExpression("#{GetDropDeploymentSealedCount}");
		}
	
	    resolveDataBinding(GETDROPDEPLOYMENTSEALEDCOUNT_PROPERTY_BINDINGS, getDropDeploymentSealedCount, "getDropDeploymentSealedCount", false, false);
		return getDropDeploymentSealedCount;
	}

	public com.webmethods.caf.wsclient.bsu_config.wsd.getdropdeploymentrecord_wsd.GetDropDeploymentRecord_WSC getGetDropDeploymentRecord()  {
		if (getDropDeploymentRecord == null) {
		    getDropDeploymentRecord = (com.webmethods.caf.wsclient.bsu_config.wsd.getdropdeploymentrecord_wsd.GetDropDeploymentRecord_WSC)resolveExpression("#{GetDropDeploymentRecord}");
		}
	
	    resolveDataBinding(GETDROPDEPLOYMENTRECORD_PROPERTY_BINDINGS, getDropDeploymentRecord, "getDropDeploymentRecord", false, false);
		return getDropDeploymentRecord;
	}

	public com.webmethods.caf.wsclient.bsu_config.wsd.getallpackageinfo_wsd.GetAllIPackageInfo_WSC getGetAllIPackageInfo()  {
		if (getAllIPackageInfo == null) {
		    getAllIPackageInfo = (com.webmethods.caf.wsclient.bsu_config.wsd.getallpackageinfo_wsd.GetAllIPackageInfo_WSC)resolveExpression("#{GetAllIPackageInfo}");
		}
	
	    resolveDataBinding(GETALLIPACKAGEINFO_PROPERTY_BINDINGS, getAllIPackageInfo, "getAllIPackageInfo", false, false);
		return getAllIPackageInfo;
	}

	public com.webmethods.caf.wsclient.bsu_config.wsd.getassettypes_wsd.GetAssetTypes_WSC getGetAssetTypes()  {
		if (getAssetTypes == null) {
		    getAssetTypes = (com.webmethods.caf.wsclient.bsu_config.wsd.getassettypes_wsd.GetAssetTypes_WSC)resolveExpression("#{GetAssetTypes}");
		}
	
	    resolveDataBinding(GETASSETTYPES_PROPERTY_BINDINGS, getAssetTypes, "getAssetTypes", false, false);
		return getAssetTypes;
	}

	public com.webmethods.caf.wsclient.bsu_config.wsd.getdbassettypes_wsd.GetDbAssetTypes_WSC getGetDbAssetTypes()  {
		if (getDbAssetTypes == null) {
		    getDbAssetTypes = (com.webmethods.caf.wsclient.bsu_config.wsd.getdbassettypes_wsd.GetDbAssetTypes_WSC)resolveExpression("#{GetDbAssetTypes}");
		}
	
	    resolveDataBinding(GETDBASSETTYPES_PROPERTY_BINDINGS, getDbAssetTypes, "getDbAssetTypes", false, false);
		return getDbAssetTypes;
	}

	public com.webmethods.caf.wsclient.bsu_config.wsd.getdbfiles_wsd.Get_DBAssets_WSC getGet_DBAssets()  {
		if (get_DBAssets == null) {
		    get_DBAssets = (com.webmethods.caf.wsclient.bsu_config.wsd.getdbfiles_wsd.Get_DBAssets_WSC)resolveExpression("#{Get_DBAssets}");
		}
	
	    resolveDataBinding(GET_DBASSETS_PROPERTY_BINDINGS, get_DBAssets, "get_DBAssets", false, false);
		return get_DBAssets;
	}

	public com.webmethods.caf.wsclient.bsu_config.wsd.getisassets_wsd.Get_ISAssets_WSC getGet_ISAssets()  {
		if (get_ISAssets == null) {
		    get_ISAssets = (com.webmethods.caf.wsclient.bsu_config.wsd.getisassets_wsd.Get_ISAssets_WSC)resolveExpression("#{Get_ISAssets}");
		}
	
	    resolveDataBinding(GET_ISASSETS_PROPERTY_BINDINGS, get_ISAssets, "get_ISAssets", false, false);
		return get_ISAssets;
	}

	public com.webmethods.caf.wsclient.bsu_config.wsd.getisassettypes_wsd.GetIsAssetTypes_WSC getGetIsAssetTypes()  {
		if (getIsAssetTypes == null) {
		    getIsAssetTypes = (com.webmethods.caf.wsclient.bsu_config.wsd.getisassettypes_wsd.GetIsAssetTypes_WSC)resolveExpression("#{GetIsAssetTypes}");
		}
	
	    resolveDataBinding(GETISASSETTYPES_PROPERTY_BINDINGS, getIsAssetTypes, "getIsAssetTypes", false, false);
		return getIsAssetTypes;
	}

	public com.webmethods.caf.wsclient.bsu_config.wsd.getbpmassettypes_wsd.GetBpmAssetTypes_WSC getGetBpmAssetTypes()  {
		if (getBpmAssetTypes == null) {
		    getBpmAssetTypes = (com.webmethods.caf.wsclient.bsu_config.wsd.getbpmassettypes_wsd.GetBpmAssetTypes_WSC)resolveExpression("#{GetBpmAssetTypes}");
		}
	
	    resolveDataBinding(GETBPMASSETTYPES_PROPERTY_BINDINGS, getBpmAssetTypes, "getBpmAssetTypes", false, false);
		return getBpmAssetTypes;
	}

	public com.webmethods.caf.wsclient.bsu_config.wsd.getbpmassets_wsd.Get_BPMAssets_WSC getGet_BPMAssets()  {
		if (get_BPMAssets == null) {
		    get_BPMAssets = (com.webmethods.caf.wsclient.bsu_config.wsd.getbpmassets_wsd.Get_BPMAssets_WSC)resolveExpression("#{Get_BPMAssets}");
		}
	
	    resolveDataBinding(GET_BPMASSETS_PROPERTY_BINDINGS, get_BPMAssets, "get_BPMAssets", false, false);
		return get_BPMAssets;
	}

	public com.webmethods.caf.wsclient.bsu_config.wsd.getmwsassets_wsd.Get_MWSAssets_WSC getGet_MWSAssets()  {
		if (get_MWSAssets == null) {
		    get_MWSAssets = (com.webmethods.caf.wsclient.bsu_config.wsd.getmwsassets_wsd.Get_MWSAssets_WSC)resolveExpression("#{Get_MWSAssets}");
		}
	
	    resolveDataBinding(GET_MWSASSETS_PROPERTY_BINDINGS, get_MWSAssets, "get_MWSAssets", false, false);
		return get_MWSAssets;
	}

	public com.webmethods.caf.wsclient.bsu_config.wsd.getmwsassettypes_wsd.GetMwsAssetTypes_WSC getGetMwsAssetTypes()  {
		if (getMwsAssetTypes == null) {
		    getMwsAssetTypes = (com.webmethods.caf.wsclient.bsu_config.wsd.getmwsassettypes_wsd.GetMwsAssetTypes_WSC)resolveExpression("#{GetMwsAssetTypes}");
		}
	
	    resolveDataBinding(GETMWSASSETTYPES_PROPERTY_BINDINGS, getMwsAssetTypes, "getMwsAssetTypes", false, false);
		return getMwsAssetTypes;
	}

	public com.webmethods.caf.wsclient.bsu_config.wsd.createdropcontentsrecord_wsd.CreateDropContentsRecord_WSC getCreateDropContentsRecord()  {
		if (createDropContentsRecord == null) {
		    createDropContentsRecord = (com.webmethods.caf.wsclient.bsu_config.wsd.createdropcontentsrecord_wsd.CreateDropContentsRecord_WSC)resolveExpression("#{CreateDropContentsRecord}");
		}
	
	    resolveDataBinding(CREATEDROPCONTENTSRECORD_PROPERTY_BINDINGS, createDropContentsRecord, "createDropContentsRecord", false, false);
		return createDropContentsRecord;
	}

	public com.webmethods.caf.wsclient.bsu_config.wsd.updatedropdeployment_wsd.UpdateDropDeployment_WSC getUpdateDropDeployment()  {
		if (updateDropDeployment == null) {
		    updateDropDeployment = (com.webmethods.caf.wsclient.bsu_config.wsd.updatedropdeployment_wsd.UpdateDropDeployment_WSC)resolveExpression("#{UpdateDropDeployment}");
		}
	
	    resolveDataBinding(UPDATEDROPDEPLOYMENT_PROPERTY_BINDINGS, updateDropDeployment, "updateDropDeployment", false, false);
		return updateDropDeployment;
	}

	public com.webmethods.caf.wsclient.bsu_config.wsd.updatedropcontents_wsd.UpdateDropContents_WSC getUpdateDropContents()  {
		if (updateDropContents == null) {
		    updateDropContents = (com.webmethods.caf.wsclient.bsu_config.wsd.updatedropcontents_wsd.UpdateDropContents_WSC)resolveExpression("#{UpdateDropContents}");
		}
	
	    resolveDataBinding(UPDATEDROPCONTENTS_PROPERTY_BINDINGS, updateDropContents, "updateDropContents", false, false);
		return updateDropContents;
	}

	public java.lang.String getDrop_id()  {
		
		return drop_id;
	}

	public void setDrop_id(java.lang.String drop_id)  {
		this.drop_id = drop_id;
	}

	public java.lang.String getWiringFileName()  {
		
		return wiringFileName;
	}

	public void setWiringFileName(java.lang.String wiringFileName)  {
		this.wiringFileName = wiringFileName;
	}

	public java.lang.String getBpmAssetTypeId()  {
		
		return bpmAssetTypeId;
	}

	public void setBpmAssetTypeId(java.lang.String bpmAssetTypeId)  {
		this.bpmAssetTypeId = bpmAssetTypeId;
	}

	public java.lang.String getBpmFileName()  {
		
		return bpmFileName;
	}

	public void setBpmFileName(java.lang.String bpmFileName)  {
		this.bpmFileName = bpmFileName;
	}

	public java.lang.String getMwsAssetTypeId()  {
		
		return mwsAssetTypeId;
	}

	public void setMwsAssetTypeId(java.lang.String mwsAssetTypeId)  {
		this.mwsAssetTypeId = mwsAssetTypeId;
	}

	public java.lang.String getMwsFileName()  {
		
		return mwsFileName;
	}

	public void setMwsFileName(java.lang.String mwsFileName)  {
		this.mwsFileName = mwsFileName;
	}

	public java.lang.String getIsAssetTypeId()  {
		
		return isAssetTypeId;
	}

	public void setIsAssetTypeId(java.lang.String isAssetTypeId)  {
		this.isAssetTypeId = isAssetTypeId;
	}

	public java.lang.String getIsFileName()  {
		
		return isFileName;
	}

	public void setIsFileName(java.lang.String isFileName)  {
		this.isFileName = isFileName;
	}

	public java.lang.String getDbAssetTypeId()  {
		
		return dbAssetTypeId;
	}

	public void setDbAssetTypeId(java.lang.String dbAssetTypeId)  {
		this.dbAssetTypeId = dbAssetTypeId;
	}

	public java.lang.String getDbFileName()  {
		
		return dbFileName;
	}

	public void setDbFileName(java.lang.String dbFileName)  {
		this.dbFileName = dbFileName;
	}

	public java.util.ArrayList<java.lang.String> getAddedFiles()  {
		if (addedFiles == null) {
			addedFiles = new java.util.ArrayList<java.lang.String>();
		}
	
	    resolveDataBinding(ADDEDFILES_PROPERTY_BINDINGS, addedFiles, "addedFiles", false, false);
		return addedFiles;
	}

	public void setAddedFiles(java.util.ArrayList<java.lang.String> addedFiles)  {
		this.addedFiles = addedFiles;
	}

	public Boolean getPickedIsAssetType()  {
		
		return pickedIsAssetType;
	}

	public void setPickedIsAssetType(Boolean pickedIsAssetType)  {
		this.pickedIsAssetType = pickedIsAssetType;
	}

	public Boolean getPickedMwsAssetType()  {
		
		return pickedMwsAssetType;
	}

	public void setPickedMwsAssetType(Boolean pickedMwsAssetType)  {
		this.pickedMwsAssetType = pickedMwsAssetType;
	}

	public com.webmethods.caf.faces.data.object.BoundPropertiesSelectItemGroupProvider getBpmAssetTypesProvider()  {
		if (bpmAssetTypesProvider == null) {
		    bpmAssetTypesProvider = (com.webmethods.caf.faces.data.object.BoundPropertiesSelectItemGroupProvider)resolveExpression("#{BpmAssetTypesProvider}");
		}
	
	    resolveDataBinding(BPMASSETTYPESPROVIDER_PROPERTY_BINDINGS, bpmAssetTypesProvider, "bpmAssetTypesProvider", false, false);
		return bpmAssetTypesProvider;
	}

	public com.webmethods.caf.faces.data.object.BoundPropertiesSelectItemGroupProvider getBpmAssetsProvider()  {
		if (bpmAssetsProvider == null) {
		    bpmAssetsProvider = (com.webmethods.caf.faces.data.object.BoundPropertiesSelectItemGroupProvider)resolveExpression("#{BpmAssetsProvider}");
		}
	
	    resolveDataBinding(BPMASSETSPROVIDER_PROPERTY_BINDINGS, bpmAssetsProvider, "bpmAssetsProvider", false, false);
		return bpmAssetsProvider;
	}

	public com.webmethods.caf.faces.data.object.BoundPropertiesSelectItemGroupProvider getMwsAssetTypesProvider()  {
		if (mwsAssetTypesProvider == null) {
		    mwsAssetTypesProvider = (com.webmethods.caf.faces.data.object.BoundPropertiesSelectItemGroupProvider)resolveExpression("#{mwsAssetTypesProvider}");
		}
	
	    resolveDataBinding(MWSASSETTYPESPROVIDER_PROPERTY_BINDINGS, mwsAssetTypesProvider, "mwsAssetTypesProvider", false, false);
		return mwsAssetTypesProvider;
	}

	public com.webmethods.caf.faces.data.object.BoundPropertiesSelectItemGroupProvider getIsAssetTypesProvider()  {
		if (isAssetTypesProvider == null) {
		    isAssetTypesProvider = (com.webmethods.caf.faces.data.object.BoundPropertiesSelectItemGroupProvider)resolveExpression("#{isAssetTypesProvider}");
		}
	
	    resolveDataBinding(ISASSETTYPESPROVIDER_PROPERTY_BINDINGS, isAssetTypesProvider, "isAssetTypesProvider", false, false);
		return isAssetTypesProvider;
	}

	public com.webmethods.caf.faces.data.object.BoundPropertiesSelectItemGroupProvider getDbAssetTypesProvider()  {
		if (dbAssetTypesProvider == null) {
		    dbAssetTypesProvider = (com.webmethods.caf.faces.data.object.BoundPropertiesSelectItemGroupProvider)resolveExpression("#{dbAssetTypesProvider}");
		}
	
	    resolveDataBinding(DBASSETTYPESPROVIDER_PROPERTY_BINDINGS, dbAssetTypesProvider, "dbAssetTypesProvider", false, false);
		return dbAssetTypesProvider;
	}

	public com.webmethods.caf.faces.data.object.BoundPropertiesSelectItemGroupProvider getDbAssetsProvider()  {
		if (dbAssetsProvider == null) {
		    dbAssetsProvider = (com.webmethods.caf.faces.data.object.BoundPropertiesSelectItemGroupProvider)resolveExpression("#{dbAssetsProvider}");
		}
	
	    resolveDataBinding(DBASSETSPROVIDER_PROPERTY_BINDINGS, dbAssetsProvider, "dbAssetsProvider", false, false);
		return dbAssetsProvider;
	}

	public com.webmethods.caf.faces.data.object.ListTableContentProvider getDrop_contentsProvider()  {
		if (drop_contentsProvider == null) {
		    drop_contentsProvider = (com.webmethods.caf.faces.data.object.ListTableContentProvider)resolveExpression("#{drop_contentsProvider}");
		}
	
	    resolveDataBinding(DROP_CONTENTSPROVIDER_PROPERTY_BINDINGS, drop_contentsProvider, "drop_contentsProvider", false, false);
		return drop_contentsProvider;
	}

	public com.webmethods.caf.faces.data.object.ListTableContentProvider getAddedFilesProvider()  {
		if (addedFilesProvider == null) {
		    addedFilesProvider = (com.webmethods.caf.faces.data.object.ListTableContentProvider)resolveExpression("#{addedFilesProvider}");
		}
	
	    resolveDataBinding(ADDEDFILESPROVIDER_PROPERTY_BINDINGS, addedFilesProvider, "addedFilesProvider", false, false);
		return addedFilesProvider;
	}

	public com.webmethods.caf.faces.data.object.BoundPropertiesSelectItemGroupProvider getSelectedMwsAssetsProvider()  {
		if (selectedMwsAssetsProvider == null) {
		    selectedMwsAssetsProvider = (com.webmethods.caf.faces.data.object.BoundPropertiesSelectItemGroupProvider)resolveExpression("#{selectedMwsAssetsProvider}");
		}
	
	    resolveDataBinding(SELECTEDMWSASSETSPROVIDER_PROPERTY_BINDINGS, selectedMwsAssetsProvider, "selectedMwsAssetsProvider", false, false);
		return selectedMwsAssetsProvider;
	}

	public com.webmethods.caf.faces.data.object.BoundPropertiesSelectItemGroupProvider getSelectedIsAssetsProvider()  {
		if (selectedIsAssetsProvider == null) {
		    selectedIsAssetsProvider = (com.webmethods.caf.faces.data.object.BoundPropertiesSelectItemGroupProvider)resolveExpression("#{selectedIsAssetsProvider}");
		}
	
	    resolveDataBinding(SELECTEDISASSETSPROVIDER_PROPERTY_BINDINGS, selectedIsAssetsProvider, "selectedIsAssetsProvider", false, false);
		return selectedIsAssetsProvider;
	}
	
	public com.webmethods.caf.IsPackages getIsPackages()  {
		if (isPackages == null) {
		    isPackages = (com.webmethods.caf.IsPackages)resolveExpression("#{IsPackages}");
		}
	
	    resolveDataBinding(ISPACKAGES_PROPERTY_BINDINGS, isPackages, "isPackages", false, false);
		return isPackages;
	}

	
	private String convertBooleanToFlag(Boolean boolVal){
		
		String flag = "N";
	
		if(boolVal){
			flag = "Y";
		} 
		
		return flag; 
	}

	
	public String updateDescriptionAction() {
	    
		String description = this.getGetDropDeploymentRecord().getResult().getAssetDeploymentInfo().getDescription();
		String contains_db = this.convertBooleanToFlag(this.getGetDropDeploymentRecord().getResult().getAssetDeploymentInfo().isContains_db());
		String contains_is = this.convertBooleanToFlag(this.getGetDropDeploymentRecord().getResult().getAssetDeploymentInfo().isContains_is());
		String contains_mws = this.convertBooleanToFlag(this.getGetDropDeploymentRecord().getResult().getAssetDeploymentInfo().isContains_mws());
		String contains_wiring = this.convertBooleanToFlag(this.getGetDropDeploymentRecord().getResult().getAssetDeploymentInfo().isContains_wiring());
		String sealed = this.convertBooleanToFlag(this.getGetDropDeploymentRecord().getResult().getAssetDeploymentInfo().isSealed());
		String valid = this.convertBooleanToFlag(this.getGetDropDeploymentRecord().getResult().getAssetDeploymentInfo().isValid());
				
		updateDropDeployment(description, contains_db, contains_is,
				contains_mws, contains_wiring, sealed, valid);
		
		return OUTCOME_OK;
	}

	public String addWiringAction() {
	    
		final String DESCRIPTION_TYPE = "Wiring File";
		final String LOCATION = "MWS";
		
		if(this.getWiringFile().equals("")){ // Create record
	
			this.getGetAssetTypes().getParameters().getGetAssetTypes().setDescription(DESCRIPTION_TYPE);
			this.getGetAssetTypes().getParameters().getGetAssetTypes().setLocation(LOCATION);						
			this.getGetAssetTypes().refresh();			
			
			String assetId = this.getGetAssetTypes().getResult().getAssetTypes()[0].getAsset_type_id();
			String fileName = this.getWiringFileName();		
			
			createDropContents(assetId, fileName);
			
			if(!this.getGetDropDeploymentRecord().getResult().getAssetDeploymentInfo().isContains_wiring()){
	
				String description = this.getGetDropDeploymentRecord().getResult().getAssetDeploymentInfo().getDescription();
				String contains_db = this.convertBooleanToFlag(this.getGetDropDeploymentRecord().getResult().getAssetDeploymentInfo().isContains_db());
				String contains_is = this.convertBooleanToFlag(this.getGetDropDeploymentRecord().getResult().getAssetDeploymentInfo().isContains_is());
				String contains_mws = this.convertBooleanToFlag(this.getGetDropDeploymentRecord().getResult().getAssetDeploymentInfo().isContains_mws());
				String contains_wiring = "Y";
				String sealed = this.convertBooleanToFlag(this.getGetDropDeploymentRecord().getResult().getAssetDeploymentInfo().isSealed());
				String valid = this.convertBooleanToFlag(this.getGetDropDeploymentRecord().getResult().getAssetDeploymentInfo().isValid());		
				
				updateDropDeployment(description, contains_db, contains_is, contains_mws, contains_wiring, sealed, valid);			
			}					
			
		} else { // Do an update instead of an insert
			
			this.getAddedFiles().remove(this.getWiringFile());
			
			String contentId = this.getWiringContentId();
			String fileName = this.getWiringFileName();
			
			this.getUpdateDropContents().getParameters().getUpdateDropContents().setContents_id(contentId);
			this.getUpdateDropContents().getParameters().getUpdateDropContents().setFilename(fileName);
			this.getUpdateDropContents().refresh();
									
			this.getAddedFiles().add("UPDATED WIRING FILE: " + fileName);
				
		}
		
		this.setWiringFileName("");
		
		return OUTCOME_OK;
	}

	public String addBpmAction() {			
		
		String assetId = this.getBpmAssetTypeId();
		String fileName = this.getBpmFileName();
	
		createDropContents(assetId, fileName);			
		this.setBpmFileName(null);
		this.setBpmFileName(null);	
		return OUTCOME_OK;
	}

	public String selectMwsAssetAction() {
	
	    this.getGet_MWSAssets().refresh();		
	    this.setPickedMwsAssetType(true);
	             
		return OUTCOME_OK;
	}

	public String addMwsAction() {
	
		String assetId = this.getMwsAssetTypeId();
		String fileName = this.getMwsFileName();
	
		createDropContents(assetId, fileName);	
		this.setMwsFileName(null);
		this.setMwsAssetTypeId(null);	
		this.setPickedMwsAssetType(false);
		return OUTCOME_OK;
	}

	public String selectIsAssetAction() {
	    
		this.getGet_ISAssets().refresh();
	    this.setPickedIsAssetType(true);
	    
		return OUTCOME_OK;
	}

	public String addIsAction() {
	
		String assetId = this.getIsAssetTypeId();
		String fileName = this.getIsFileName();
	
		createDropContents(assetId, fileName);
		this.setIsFileName(null);
		this.setIsAssetTypeId(null);
		this.setPickedIsAssetType(false);
		return OUTCOME_OK;
	}

	public String addDbAction() {
	
		String assetId = this.getDbAssetTypeId();
		String fileName = this.getDbFileName();
	
		createDropContents(assetId, fileName);		
		this.setDbFileName(null);
		this.setDbAssetTypeId(null);
		return OUTCOME_OK;
	}

	public String clearAddedFilesAction() {
		ArrayList<String> fileList = this.getAddedFiles();	    	    	 	    
	    fileList.clear();
	    this.setAddedFiles(fileList);
	
		return OUTCOME_OK;
	}

	@Override
	protected void beforeRenderResponse() {		 
		
		this.getGetDropDeploymentRecord().refresh();						
		this.getGetBpmAssetTypes().refresh();
		this.getGetDbAssetTypes().refresh();
		this.getGetIsAssetTypes().refresh();
		this.getGetMwsAssetTypes().refresh();
		this.getGet_BPMAssets().refresh();
		this.getGet_DBAssets().refresh();	
		this.getGetDropDeploymentSealedCount().refresh();
			
		this.setDrop_id(this.getGetDropDeploymentRecord().getResult().getAssetDeploymentInfo().getDrop_id());
		
		super.beforeRenderResponse();
	}

	private String getWiringFile(){
		
		final String ASSET_TYPE_ID = "10"; // Asset type id from ASSET_TYPE table for MWS and Wiring File.		
		String retVal = "";
		
		if( this.getGetDropDeploymentRecord().getResult().getAssetDeploymentInfo().getDrop_id() != null) {
			if(this.getGetDropDeploymentRecord().getResult().getAssetDeploymentInfo().isContains_wiring()) {
				for (int i = 0; i < this.getGetDropDeploymentRecord().getResult().getAssetDeploymentInfo().getDrop_contents().length; i++) {	
					if (this.getGetDropDeploymentRecord().getResult().getAssetDeploymentInfo().getDrop_contents()[i].getAsset_type_id().equalsIgnoreCase(ASSET_TYPE_ID)){	
						retVal = this.getGetDropDeploymentRecord().getResult().getAssetDeploymentInfo().getDrop_contents()[i].getFilename();
						break;
					}		
				} 											
			}	
		}	
		
		return retVal;
	}

	private String getWiringContentId(){
	
		final String ASSET_TYPE_ID = "10"; // Asset type id from ASSET_TYPE table for MWS and Wiring File.		
		String retVal = "";
		
		if( this.getGetDropDeploymentRecord().getResult().getAssetDeploymentInfo().getDrop_id() != null) {
			if(this.getGetDropDeploymentRecord().getResult().getAssetDeploymentInfo().isContains_wiring()) {
				for (int i = 0; i < this.getGetDropDeploymentRecord().getResult().getAssetDeploymentInfo().getDrop_contents().length; i++) {	
					if (this.getGetDropDeploymentRecord().getResult().getAssetDeploymentInfo().getDrop_contents()[i].getAsset_type_id().equalsIgnoreCase(ASSET_TYPE_ID)){	
						retVal = this.getGetDropDeploymentRecord().getResult().getAssetDeploymentInfo().getDrop_contents()[i].getContents_id();
						break;
					}		
				}												
			}
		}
		
		return retVal;		
	}

	private void updateDropDeployment(String description, String contains_db,
			String contains_is, String contains_mws, String contains_wiring,
			String sealed, String valid) {
		this.getUpdateDropDeployment().getParameters().getUpdateDropDeployment().setDiscription_in(description);
		this.getUpdateDropDeployment().getParameters().getUpdateDropDeployment().setContains_db(contains_db);
		this.getUpdateDropDeployment().getParameters().getUpdateDropDeployment().setContains_is(contains_is);
		this.getUpdateDropDeployment().getParameters().getUpdateDropDeployment().setContains_mws(contains_mws);
		this.getUpdateDropDeployment().getParameters().getUpdateDropDeployment().setContains_wiring(contains_wiring);
		this.getUpdateDropDeployment().getParameters().getUpdateDropDeployment().setSealed(sealed);
		this.getUpdateDropDeployment().getParameters().getUpdateDropDeployment().setValid(valid);		
		this.getUpdateDropDeployment().getParameters().getUpdateDropDeployment().setDrop_id_in(this.getGetDropDeploymentRecord().getResult().getAssetDeploymentInfo().getDrop_id());		
		
		this.getUpdateDropDeployment().refresh();
	}

	private void createDropContents(String assetId, String fileName) {		
		
		this.getCreateDropContentsRecord().getParameters().getCreateDropContentsRecord().setAsset_type_id_in(assetId);
		this.getCreateDropContentsRecord().getParameters().getCreateDropContentsRecord().setDrop_id_in(this.getDrop_id());
		this.getCreateDropContentsRecord().getParameters().getCreateDropContentsRecord().setFilename_in(fileName);
	
		this.getCreateDropContentsRecord().refresh();		
		this.getAddedFiles().add(fileName);
		this.setBpmFileName(null);
	
	}


	
	
}