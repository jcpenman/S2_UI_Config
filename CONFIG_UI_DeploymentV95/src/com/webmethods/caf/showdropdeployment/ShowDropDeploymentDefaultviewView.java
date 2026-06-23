/**
 * 
 */
package com.webmethods.caf.showdropdeployment;

import java.util.ArrayList;

import com.webmethods.caf.wsclient.bsu_config.wsd.createdeploymentsteps_wsd.DeploymentSteps;
import com.webmethods.caf.wsclient.bsu_config.wsd.getdropdeploymentsteps_wsc.Steps;

/**
 * @author BSU-User
 *
 */

public class ShowDropDeploymentDefaultviewView  extends   com.webmethods.caf.faces.bean.BasePageBean {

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
	private transient com.webmethods.caf.showdropdeployment.ShowDropDeployment showDropDeployment = null;
	private transient com.webmethods.caf.wsclient.bsu_config.wsd.getconfigdata_wsd.GetConfigData_WSC getConfigData = null;
	private transient com.webmethods.caf.wsclient.bsu_config.wsd.getalldropdeployments_wsd.GetAllDropDeployments_WSC getAllDropDeployments = null;
	private transient com.webmethods.caf.wsclient.bsu_config.wsd.getdropdeploymentbydrop_wsd.GetDropDeploymentByDrop_WSC getDropDeploymentByDrop = null;
	private transient com.webmethods.caf.wsclient.bsu_config.wsd.getdropcontentsrecords_wsd.GetDropContentsRecords_WSC getDropContentsRecords = null;
	private transient com.webmethods.caf.wsclient.bsu_config.wsd.createdropinstructionspdf_wsd.CreateDropInstructionsPDF_WSC createDropInstructionsPDF = null;
	private transient com.webmethods.caf.wsclient.bsu_config.wsd.getdropdeploymentsteps_wsc.GetDropDeploymentSteps_WSC getDropDeploymentSteps = null;
	private transient com.webmethods.caf.wsclient.bsu_config.wsd.getdropdeploymentsealedcount_wsd.GetDropDeploymentSealedCount_WSC getDropDeploymentSealedCount = null;
	private transient com.webmethods.caf.wsclient.bsu_config.wsd.createdeploymentsteps_wsd.CreateDeploymentSteps_WSC createDeploymentSteps = null;
	private transient com.webmethods.caf.faces.data.object.ListTableContentProvider dropContentsProvider = null;
	private transient com.webmethods.caf.faces.data.object.BoundPropertiesSelectItemGroupProvider drop_deploymentsProvider = null;
	private transient com.webmethods.caf.faces.data.object.ListTableContentProvider instructionsProvider = null;



	private static final String[][] GETDROPDEPLOYMENTSEALEDCOUNT_PROPERTY_BINDINGS = new String[][] {
		{"#{getDropDeploymentSealedCount.authCredentials.authenticationMethod}", "1"},
		{"#{getDropDeploymentSealedCount.authCredentials.requiresAuth}", "true"},
		{"#{getDropDeploymentSealedCount.autoRefresh}", "false"},
		{"#{getDropDeploymentSealedCount.endpointAddress}", "#{environment[\"wsclient-endpointAddress\"]}/ws/BSU_Config.WSD:getDropDeploymentSealedCount_WSD"},
		{"#{getDropDeploymentSealedCount.authCredentials.userName}", "#{environment[\"wsclient-username\"]}"},
		{"#{getDropDeploymentSealedCount.authCredentials.password}", "#{environment[\"wsclient-password\"]}"},
	};
	private static final String[][] GETCONFIGDATA_PROPERTY_BINDINGS = new String[][] {
		{"#{getConfigData.authCredentials.authenticationMethod}", "1"},
		{"#{getConfigData.authCredentials.requiresAuth}", "true"},
		{"#{getConfigData.autoRefresh}", "true"},
		{"#{getConfigData.endpointAddress}", "#{environment[\"wsclient-endpointAddress\"]}/ws/BSU_Config.WSD:getConfigData_WSD"},
		{"#{getConfigData.authCredentials.userName}", "#{environment[\"wsclient-username\"]}"},
		{"#{getConfigData.authCredentials.password}", "#{environment[\"wsclient-password\"]}"},
	};
	private static final String[][] GETALLDROPDEPLOYMENTS_PROPERTY_BINDINGS = new String[][] {
		{"#{getAllDropDeployments.authCredentials.authenticationMethod}", "1"},
		{"#{getAllDropDeployments.authCredentials.requiresAuth}", "true"},
		{"#{getAllDropDeployments.autoRefresh}", "false"},
		{"#{getAllDropDeployments.endpointAddress}", "#{environment[\"wsclient-endpointAddress\"]}/ws/BSU_Config.WSD:getAllDropDeployments_WSD"},
		{"#{getAllDropDeployments.authCredentials.userName}", "#{environment[\"wsclient-username\"]}"},
		{"#{getAllDropDeployments.authCredentials.password}", "#{environment[\"wsclient-password\"]}"},
	};
	private static final String[][] GETDROPDEPLOYMENTBYDROP_PROPERTY_BINDINGS = new String[][] {
		{"#{getDropDeploymentByDrop.authCredentials.authenticationMethod}", "1"},
		{"#{getDropDeploymentByDrop.authCredentials.requiresAuth}", "true"},
		{"#{getDropDeploymentByDrop.autoRefresh}", "false"},
		{"#{getDropDeploymentByDrop.endpointAddress}", "#{environment[\"wsclient-endpointAddress\"]}/ws/BSU_Config.WSD:getDropDeploymentByDrop_WSD"},
		{"#{getDropDeploymentByDrop.authCredentials.userName}", "#{environment[\"wsclient-username\"]}"},
		{"#{getDropDeploymentByDrop.authCredentials.password}", "#{environment[\"wsclient-password\"]}"},
	};
	private static final String[][] GETDROPCONTENTSRECORDS_PROPERTY_BINDINGS = new String[][] {
		{"#{getDropContentsRecords.authCredentials.authenticationMethod}", "1"},
		{"#{getDropContentsRecords.authCredentials.requiresAuth}", "true"},
		{"#{getDropContentsRecords.autoRefresh}", "false"},
		{"#{getDropContentsRecords.endpointAddress}", "#{environment[\"wsclient-endpointAddress\"]}/ws/BSU_Config.WSD:getDropContentsRecords_WSD"},
		{"#{getDropContentsRecords.authCredentials.userName}", "#{environment[\"wsclient-username\"]}"},
		{"#{getDropContentsRecords.authCredentials.password}", "#{environment[\"wsclient-password\"]}"},
	};
	private static final String[][] CREATEDROPINSTRUCTIONSPDF_PROPERTY_BINDINGS = new String[][] {
		{"#{createDropInstructionsPDF.authCredentials.authenticationMethod}", "1"},
		{"#{createDropInstructionsPDF.authCredentials.requiresAuth}", "true"},
		{"#{createDropInstructionsPDF.autoRefresh}", "false"},
		{"#{createDropInstructionsPDF.endpointAddress}", "#{environment[\"wsclient-endpointAddress\"]}/ws/BSU_Config.WSD:createDropInstructionsPDF_WSD"},
		{"#{createDropInstructionsPDF.authCredentials.userName}", "#{environment[\"wsclient-username\"]}"},
		{"#{createDropInstructionsPDF.authCredentials.password}", "#{environment[\"wsclient-password\"]}"},
	};
	private static final String[][] GETDROPDEPLOYMENTSTEPS_PROPERTY_BINDINGS = new String[][] {
		{"#{getDropDeploymentSteps.authCredentials.authenticationMethod}", "1"},
		{"#{getDropDeploymentSteps.authCredentials.requiresAuth}", "true"},
		{"#{getDropDeploymentSteps.autoRefresh}", "true"},
		{"#{getDropDeploymentSteps.endpointAddress}", "#{environment[\"wsclient-endpointAddress\"]}/ws/BSU_Config.WSD:getDropDeploymentSteps_WSC"},
		{"#{getDropDeploymentSteps.authCredentials.userName}", "#{environment[\"wsclient-username\"]}"},
		{"#{getDropDeploymentSteps.authCredentials.password}", "#{environment[\"wsclient-password\"]}"},
	};
	
	private static final String[][] CREATEDEPLOYMENTSTEPS_PROPERTY_BINDINGS = new String[][] {
		{"#{createDeploymentSteps.authCredentials.authenticationMethod}", "1"},
		{"#{createDeploymentSteps.authCredentials.requiresAuth}", "true"},
		{"#{createDeploymentSteps.autoRefresh}", "false"},
		{"#{createDeploymentSteps.endpointAddress}", "#{environment[\"wsclient-endpointAddress\"]}/ws/BSU_Config.WSD:createDeploymentSteps_WSD"},
		{"#{createDeploymentSteps.authCredentials.userName}", "#{environment[\"wsclient-username\"]}"},
		{"#{createDeploymentSteps.authCredentials.password}", "#{environment[\"wsclient-password\"]}"},
	};
	
	private static final String[][] DROP_DEPLOYMENTSPROVIDER_PROPERTY_BINDINGS = new String[][] {
		{"#{drop_deploymentsProvider.rowVariable}", "drop_deployment"},
		{"#{drop_deploymentsProvider.valueBinding}", "#{drop_deployment.drop_id}"},
		{"#{drop_deploymentsProvider.labelBinding}", "Drop #{drop_deployment.drop_id}"},
		{"#{drop_deploymentsProvider.array}", "#{ShowDropDeploymentDefaultviewView.getAllDropDeployments.result.drop_deployments}"},
	};
	private static final String[][] DROPCONTENTSPROVIDER_PROPERTY_BINDINGS = new String[][] {
		{"#{DropContentsProvider.rowType}", "com.webmethods.caf.wsclient.bsu_config.wsd.getdropcontentsrecords_wsd.dropContents"},
		{"#{DropContentsProvider.rowVariable}", "dropContent"},
		{"#{DropContentsProvider.array}", "#{ShowDropDeploymentDefaultviewView.getDropContentsRecords.result.dropContents}"},
	};
	private static final String[][] INSTRUCTIONSPROVIDER_PROPERTY_BINDINGS = new String[][] {
		{"#{InstructionsProvider.rowType}", "com.webmethods.caf.wsclient.bsu_config.wsd.getdropdeploymentsteps_wsc.Steps"},
		{"#{InstructionsProvider.rowVariable}", "deploymentActionList"},
		{"#{InstructionsProvider.list}", "#{ShowDropDeploymentDefaultviewView.deploymentActionList.deploymentActionList}"},
	};


	private java.lang.String dropDeploymentId;
	private java.lang.String fileLocation;
	private java.lang.String pdfErrorMessage;
	private java.lang.String pdfFileName;
	private java.lang.String filePath;
	private java.lang.Boolean createPdf;
	private java.lang.Boolean pdfError;
	private transient com.webmethods.caf.showdropdeployment.PdfFile pdfFile = null;
	private static final String[][] PDFFILE_PROPERTY_BINDINGS = new String[][] {
	};
	private transient com.webmethods.caf.DeploymentSteps deploymentSteps = null;
	private static final String[][] DEPLOYMENTSTEPS_PROPERTY_BINDINGS = new String[][] {
	};
	private transient com.webmethods.caf.showdropdeployment.PdfActionList pdfActionList = null;
	private static final String[][] PDFACTIONLIST_PROPERTY_BINDINGS = new String[][] {
	};
	private transient com.webmethods.caf.showdropdeployment.DeploymentActionList deploymentActionList = null;
	private static final String[][] DEPLOYMENTACTIONLIST_PROPERTY_BINDINGS = new String[][] {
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

	public com.webmethods.caf.showdropdeployment.ShowDropDeployment getShowDropDeployment()  {
		if (showDropDeployment == null) {
		    showDropDeployment = (com.webmethods.caf.showdropdeployment.ShowDropDeployment)resolveExpression("#{ShowDropDeployment}");
		}
		return showDropDeployment;
	}

	public com.webmethods.caf.wsclient.bsu_config.wsd.getconfigdata_wsd.GetConfigData_WSC getGetConfigData()  {
		if (getConfigData == null) {
		    getConfigData = (com.webmethods.caf.wsclient.bsu_config.wsd.getconfigdata_wsd.GetConfigData_WSC)resolveExpression("#{GetConfigData}");
		}
	
	    resolveDataBinding(GETCONFIGDATA_PROPERTY_BINDINGS, getConfigData, "getConfigData", false, false);
		return getConfigData;
	}

	public com.webmethods.caf.wsclient.bsu_config.wsd.getalldropdeployments_wsd.GetAllDropDeployments_WSC getGetAllDropDeployments()  {
		if (getAllDropDeployments == null) {
		    getAllDropDeployments = (com.webmethods.caf.wsclient.bsu_config.wsd.getalldropdeployments_wsd.GetAllDropDeployments_WSC)resolveExpression("#{GetAllDropDeployments}");
		}
	
	    resolveDataBinding(GETALLDROPDEPLOYMENTS_PROPERTY_BINDINGS, getAllDropDeployments, "getAllDropDeployments", false, false);
		return getAllDropDeployments;
	}

	public com.webmethods.caf.wsclient.bsu_config.wsd.getdropdeploymentbydrop_wsd.GetDropDeploymentByDrop_WSC getGetDropDeploymentByDrop()  {
		if (getDropDeploymentByDrop == null) {
		    getDropDeploymentByDrop = (com.webmethods.caf.wsclient.bsu_config.wsd.getdropdeploymentbydrop_wsd.GetDropDeploymentByDrop_WSC)resolveExpression("#{GetDropDeploymentByDrop}");
		}
	
	    resolveDataBinding(GETDROPDEPLOYMENTBYDROP_PROPERTY_BINDINGS, getDropDeploymentByDrop, "getDropDeploymentByDrop", false, false);
		return getDropDeploymentByDrop;
	}

	public com.webmethods.caf.wsclient.bsu_config.wsd.getdropcontentsrecords_wsd.GetDropContentsRecords_WSC getGetDropContentsRecords()  {
		if (getDropContentsRecords == null) {
		    getDropContentsRecords = (com.webmethods.caf.wsclient.bsu_config.wsd.getdropcontentsrecords_wsd.GetDropContentsRecords_WSC)resolveExpression("#{GetDropContentsRecords}");
		}
	
	    resolveDataBinding(GETDROPCONTENTSRECORDS_PROPERTY_BINDINGS, getDropContentsRecords, "getDropContentsRecords", false, false);
		return getDropContentsRecords;
	}

	public com.webmethods.caf.wsclient.bsu_config.wsd.createdropinstructionspdf_wsd.CreateDropInstructionsPDF_WSC getCreateDropInstructionsPDF()  {
		if (createDropInstructionsPDF == null) {
		    createDropInstructionsPDF = (com.webmethods.caf.wsclient.bsu_config.wsd.createdropinstructionspdf_wsd.CreateDropInstructionsPDF_WSC)resolveExpression("#{CreateDropInstructionsPDF}");
		}
	
	    resolveDataBinding(CREATEDROPINSTRUCTIONSPDF_PROPERTY_BINDINGS, createDropInstructionsPDF, "createDropInstructionsPDF", false, false);
		return createDropInstructionsPDF;
	}

	public com.webmethods.caf.wsclient.bsu_config.wsd.getdropdeploymentsteps_wsc.GetDropDeploymentSteps_WSC getGetDropDeploymentSteps()  {
		if (getDropDeploymentSteps == null) {
		    getDropDeploymentSteps = (com.webmethods.caf.wsclient.bsu_config.wsd.getdropdeploymentsteps_wsc.GetDropDeploymentSteps_WSC)resolveExpression("#{GetDropDeploymentSteps}");
		}
	
	    resolveDataBinding(GETDROPDEPLOYMENTSTEPS_PROPERTY_BINDINGS, getDropDeploymentSteps, "getDropDeploymentSteps", false, false);
		return getDropDeploymentSteps;
	}
	
	public com.webmethods.caf.wsclient.bsu_config.wsd.getdropdeploymentsealedcount_wsd.GetDropDeploymentSealedCount_WSC getGetDropDeploymentSealedCount()  {
		if (getDropDeploymentSealedCount == null) {
		    getDropDeploymentSealedCount = (com.webmethods.caf.wsclient.bsu_config.wsd.getdropdeploymentsealedcount_wsd.GetDropDeploymentSealedCount_WSC)resolveExpression("#{GetDropDeploymentSealedCount}");
		}
	
	    resolveDataBinding(GETDROPDEPLOYMENTSEALEDCOUNT_PROPERTY_BINDINGS, getDropDeploymentSealedCount, "getDropDeploymentSealedCount", false, false);
		return getDropDeploymentSealedCount;
	}
	
	public com.webmethods.caf.wsclient.bsu_config.wsd.createdeploymentsteps_wsd.CreateDeploymentSteps_WSC getCreateDeploymentSteps()  {
		if (createDeploymentSteps == null) {
		    createDeploymentSteps = (com.webmethods.caf.wsclient.bsu_config.wsd.createdeploymentsteps_wsd.CreateDeploymentSteps_WSC)resolveExpression("#{CreateDeploymentSteps}");
		}
	
	    resolveDataBinding(CREATEDEPLOYMENTSTEPS_PROPERTY_BINDINGS, createDeploymentSteps, "createDeploymentSteps", false, false);
		return createDeploymentSteps;
	}

	public com.webmethods.caf.showdropdeployment.PdfFile getPdfFile()  {
		if (pdfFile == null) {
		    pdfFile = (com.webmethods.caf.showdropdeployment.PdfFile)resolveExpression("#{PdfFile}");
		}
	
	    resolveDataBinding(PDFFILE_PROPERTY_BINDINGS, pdfFile, "pdfFile", false, false);
		return pdfFile;
	}	
	
	public com.webmethods.caf.DeploymentSteps getDeploymentSteps()  {
		if (deploymentSteps == null) {
		    deploymentSteps = (com.webmethods.caf.DeploymentSteps)resolveExpression("#{DeploymentSteps}");
		}
	
	    resolveDataBinding(DEPLOYMENTSTEPS_PROPERTY_BINDINGS, deploymentSteps, "deploymentSteps", false, false);
		return deploymentSteps;
	}

	public com.webmethods.caf.showdropdeployment.PdfActionList getPdfActionList()  {
		if (pdfActionList == null) {
		    pdfActionList = (com.webmethods.caf.showdropdeployment.PdfActionList)resolveExpression("#{PdfActionList}");
		}
	
	    resolveDataBinding(PDFACTIONLIST_PROPERTY_BINDINGS, pdfActionList, "pdfActionList", false, false);
		return pdfActionList;
	}
	
	public com.webmethods.caf.showdropdeployment.DeploymentActionList getDeploymentActionList()  {
		if (deploymentActionList == null) {
		    deploymentActionList = (com.webmethods.caf.showdropdeployment.DeploymentActionList)resolveExpression("#{DeploymentActionList}");
		}
	
	    resolveDataBinding(DEPLOYMENTACTIONLIST_PROPERTY_BINDINGS, deploymentActionList, "deploymentActionList", false, false);
		return deploymentActionList;
	}
	public com.webmethods.caf.faces.data.object.BoundPropertiesSelectItemGroupProvider getDrop_deploymentsProvider()  {
		if (drop_deploymentsProvider == null) {
		    drop_deploymentsProvider = (com.webmethods.caf.faces.data.object.BoundPropertiesSelectItemGroupProvider)resolveExpression("#{Drop_deploymentsProvider}");
		}
	
	    resolveDataBinding(DROP_DEPLOYMENTSPROVIDER_PROPERTY_BINDINGS, drop_deploymentsProvider, "drop_deploymentsProvider", false, false);
		return drop_deploymentsProvider;
	}

	public com.webmethods.caf.faces.data.object.ListTableContentProvider getDropContentsProvider()  {
		if (dropContentsProvider == null) {
		    dropContentsProvider = (com.webmethods.caf.faces.data.object.ListTableContentProvider)resolveExpression("#{DropContentsProvider}");
		}
	
	    resolveDataBinding(DROPCONTENTSPROVIDER_PROPERTY_BINDINGS, dropContentsProvider, "dropContentsProvider", false, false);
		return dropContentsProvider;
	}

	public com.webmethods.caf.faces.data.object.ListTableContentProvider getInstructionsProvider()  {
		if (instructionsProvider == null) {
		    instructionsProvider = (com.webmethods.caf.faces.data.object.ListTableContentProvider)resolveExpression("#{InstructionsProvider}");
		}
	
	    resolveDataBinding(INSTRUCTIONSPROVIDER_PROPERTY_BINDINGS, instructionsProvider, "instructionsProvider", false, false);
		return instructionsProvider;
	}



	public java.lang.String getDropDeploymentId()  {
		
		return dropDeploymentId;
	}

	public void setDropDeploymentId(java.lang.String dropDeploymentId)  {
		this.dropDeploymentId = dropDeploymentId;
	}

	public java.lang.String getFileLocation()  {
		
		return fileLocation;
	}

	public void setFileLocation(java.lang.String fileLocation)  {
		this.fileLocation = fileLocation;
	}

	public java.lang.String getPdfErrorMessage()  {
		
		return pdfErrorMessage;
	}

	public void setPdfErrorMessage(java.lang.String pdfErrorMessage)  {
		this.pdfErrorMessage = pdfErrorMessage;
	}

	public java.lang.String getPdfFileName()  {
		
		return pdfFileName;
	}

	public void setPdfFileName(java.lang.String pdfFileName)  {
		this.pdfFileName = pdfFileName;
	}

	public java.lang.String getFilePath()  {
		
		return filePath;
	}

	public void setFilePath(java.lang.String filePath)  {
		this.filePath = filePath;
	}

	public java.lang.Boolean getCreatePdf()  {
		
		return createPdf;
	}

	public void setCreatePdf(java.lang.Boolean createPdf)  {
		this.createPdf = createPdf;
	}

	public java.lang.Boolean getPdfError()  {
		
		return pdfError;
	}

	public void setPdfError(java.lang.Boolean pdfError)  {
		this.pdfError = pdfError;
	}
	
	@Override
	protected void beforeRenderResponse() {			
		super.beforeRenderResponse();
		this.getGetDropDeploymentSealedCount().refresh();
		// Get the location the PDF file will be created in
		this.getGetConfigData().getParameters().getGetConfigData().setItem_name("DEPLOY_PDF_LOCATION");
		this.getGetConfigData().refresh();
		
		// Get the current assets list
		this.setFilePath(this.getGetConfigData().getResult().getConfig_data());
		this.getGetAllDropDeployments().refresh();			
	}
	
	public String dropInfoAction() {	
		
		this.getDeploymentSteps().clearSteps();
		String drop_id = this.getDropDeploymentId();
		
		if (drop_id != null && !drop_id.equals("")){
									
			// Defines the Drop Assets List
			this.getGetDropContentsRecords().getParameters().getGetDropContentsRecords().setDrop_id_in(drop_id);
			this.getGetDropContentsRecords().refresh();				
			
			// Gets steps for this drop
			DeploymentSteps[] depSteps = getStepsForDrop(drop_id);		
			
			// Create instructions for both PDF and text field
			this.createDropInstructions(depSteps);								
						
			this.setPdfFileName("StepsForDrop_" + this.getGetDropDeploymentByDrop().getResult().getDropOutput().getDrop_id());				
			createPdfFile();
			
		} else {
			this.setCreatePdf(false);								
		}
		return OUTCOME_OK;
	}
	
	public String printPdfAction() {		
		
		this.setPdfFileName("StepsForDrop_" + this.getGetDropDeploymentByDrop().getResult().getDropOutput().getDrop_id());
		this.setCreatePdf(true);
			
		return OUTCOME_OK;
	}
	
	private void createPdfFile(){
		
		this.setPdfError(false);
		this.setCreatePdf(false);
		
		try {																	
			ArrayList<Steps> pdfSteps = this.getPdfActionList().getPdfActionList(); 
			
			this.getPdfFile().release();
			this.getPdfFile().createPdfFile(pdfSteps);
			
			// Create new DeploymentProcessSteps object and populate
			DeploymentProcessSteps processSteps = new DeploymentProcessSteps();
			processSteps.populateArrayList(this.getPdfFile().getStepArray()); // Populate managed bean						
			
			// Populate WS with parameters and execute to create PDF		
			this.getCreateDropInstructionsPDF().getParameters().getCreateDropInstructionsPDF().setFile_name(this.getPdfFileName());						
			this.getCreateDropInstructionsPDF().getParameters().getCreateDropInstructionsPDF().setDropInstructions(processSteps.getDeployment_process_step());
			this.getCreateDropInstructionsPDF().refresh();						
			
			// Clear objects
			processSteps = null;	
													
		} catch (Exception e) {				
			this.setPdfError(true);	
			this.setPdfErrorMessage("Error has occurred creating the PDF action list. " + e);
		}		
	}

	/**
	 * 
	 * @param depSteps
	 */
	private void createDropInstructions(DeploymentSteps[] depSteps) {
		
		// Set the updated instructions
		this.getPdfActionList().release();
		this.getDeploymentActionList().release();		
					
		this.getPdfActionList().createPdfActionList(depSteps);
		this.getDeploymentActionList().createDeploymentActionList(depSteps);				
	
	}

	/**
	 * Get drop deployment steps for a specific drop
	 * @param drop_id
	 * @return DeploymentSteps[]
	 */
	private DeploymentSteps[] getStepsForDrop(String drop_id) {
		
		this.getGetDropDeploymentByDrop().getParameters().getGetDropDeploymentByDrop().setDrop_id_in(drop_id);		
		this.getGetDropDeploymentByDrop().refresh();
		
		if (this.getGetDropDeploymentByDrop().getResult().getDropOutput().getDb().equalsIgnoreCase("Y")) {
			this.getCreateDeploymentSteps().getParameters().getCreateDeploymentSteps().setDB(true);	
		} else {
			this.getCreateDeploymentSteps().getParameters().getCreateDeploymentSteps().setDB(false);
		}
		
		if (this.getGetDropDeploymentByDrop().getResult().getDropOutput().getMws().equalsIgnoreCase("Y")) {
			this.getCreateDeploymentSteps().getParameters().getCreateDeploymentSteps().setMWS(true);	
		} else {
			this.getCreateDeploymentSteps().getParameters().getCreateDeploymentSteps().setMWS(false);
		}		
		
		if (this.getGetDropDeploymentByDrop().getResult().getDropOutput().getContains_is().equalsIgnoreCase("Y")) {
			this.getCreateDeploymentSteps().getParameters().getCreateDeploymentSteps().setIS(true);	
		} else {
			this.getCreateDeploymentSteps().getParameters().getCreateDeploymentSteps().setIS(false);
		}					
		
		this.getCreateDeploymentSteps().refresh();		
		
		return this.getCreateDeploymentSteps().getResult().getDeploymentSteps();
	}


	
}