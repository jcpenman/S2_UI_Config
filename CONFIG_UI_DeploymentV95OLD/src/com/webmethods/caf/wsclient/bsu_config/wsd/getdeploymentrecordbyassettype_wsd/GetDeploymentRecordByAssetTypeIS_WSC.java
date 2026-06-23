package com.webmethods.caf.wsclient.bsu_config.wsd.getdeploymentrecordbyassettype_wsd;


import com.webmethods.caf.faces.data.ws.glue.GlueWSClientContentProvider;

/**
 * Glue Web Service Client bean generated for 
 * com.webmethods.caf.wsclient.bsu_config.wsd.getdeploymentrecordbyassettype_wsd.IgetDeploymentRecordByAssetType_WSD_PortType.getDeploymentRecordByAssetType.
 */
public class GetDeploymentRecordByAssetTypeIS_WSC extends GlueWSClientContentProvider {

	private static final long serialVersionUID = 7615439457188405248L;

	/**
	 * Default constructor
	 */
	public GetDeploymentRecordByAssetTypeIS_WSC() {
		super(com.webmethods.caf.wsclient.bsu_config.wsd.getdeploymentrecordbyassettype_wsd.IgetDeploymentRecordByAssetType_WSD_PortType.class, // port type proxy class
			"getDeploymentRecordByAssetType", // method to invoke
			new String[] { "getDeploymentRecordByAssetType", }, // method parameter names
			new Class[] { com.webmethods.caf.wsclient.bsu_config.wsd.getdeploymentrecordbyassettype_wsd.getDeploymentRecordByAssetType.class, } // method parameter types
		);
		// wsdl and maps by are saved in the same package
		setWsdlUrl("classpath:getDeploymentRecordByAssetTypeIS_WSD.wsdl");
		setMapUrls(new String[] { "classpath:getDeploymentRecordByAssetType_WSD.map", });

		// init wsclient
		initParams();
		
		// parameters bean
		parameters = new Parameters();
		
		// complex output, just a place holder
		result = new com.webmethods.caf.wsclient.bsu_config.wsd.getdeploymentrecordbyassettype_wsd.getDeploymentRecordByAssetTypeResponse();
		
	}
	
	
	/**
	 * Method parameters bean
	 */
	public class Parameters  implements java.io.Serializable {

		private static final long serialVersionUID = 1654524463855026176L;

		public Parameters() {
		}
	
		private com.webmethods.caf.wsclient.bsu_config.wsd.getdeploymentrecordbyassettype_wsd.getDeploymentRecordByAssetType getDeploymentRecordByAssetType  = new  com.webmethods.caf.wsclient.bsu_config.wsd.getdeploymentrecordbyassettype_wsd.getDeploymentRecordByAssetType() ;

		public com.webmethods.caf.wsclient.bsu_config.wsd.getdeploymentrecordbyassettype_wsd.getDeploymentRecordByAssetType getGetDeploymentRecordByAssetType() {
			return getDeploymentRecordByAssetType;
		}

		public void setGetDeploymentRecordByAssetType(com.webmethods.caf.wsclient.bsu_config.wsd.getdeploymentrecordbyassettype_wsd.getDeploymentRecordByAssetType getDeploymentRecordByAssetType) {
			this.getDeploymentRecordByAssetType = getDeploymentRecordByAssetType;
		} 	
		
	}
	
	
	
	/**
	 * Return method invocation parameters bean
	 */
	public Parameters getParameters() {
		return (Parameters)parameters;
	}	
	


	
	/**
	 * Return method invocation result
	 */
	public com.webmethods.caf.wsclient.bsu_config.wsd.getdeploymentrecordbyassettype_wsd.getDeploymentRecordByAssetTypeResponse getResult() {
		return (com.webmethods.caf.wsclient.bsu_config.wsd.getdeploymentrecordbyassettype_wsd.getDeploymentRecordByAssetTypeResponse)result;
	}
	

		
}