package com.webmethods.caf.wsclient.bsu_config.wsd.createdeploymentrecord_wsd;


import com.webmethods.caf.faces.data.ws.glue.GlueWSClientContentProvider;

/**
 * Glue Web Service Client bean generated for 
 * com.webmethods.caf.wsclient.bsu_config.wsd.createdeploymentrecord_wsd.IcreateDeploymentRecord_WSD_PortType.createDeploymentRecord.
 */
public class CreateDeploymentRecord_WSC extends GlueWSClientContentProvider {

	private static final long serialVersionUID = 1415095908552541184L;

	/**
	 * Default constructor
	 */
	public CreateDeploymentRecord_WSC() {
		super(com.webmethods.caf.wsclient.bsu_config.wsd.createdeploymentrecord_wsd.IcreateDeploymentRecord_WSD_PortType.class, // port type proxy class
			"createDeploymentRecord", // method to invoke
			new String[] { "createDeploymentRecord", }, // method parameter names
			new Class[] { com.webmethods.caf.wsclient.bsu_config.wsd.createdeploymentrecord_wsd.createDeploymentRecord.class, } // method parameter types
		);
		// wsdl and maps by are saved in the same package
		setWsdlUrl("classpath:createDeploymentRecord_WSD.wsdl");
		setMapUrls(new String[] { "classpath:createDeploymentRecord_WSD.map", });

		// init wsclient
		initParams();
		
		// parameters bean
		parameters = new Parameters();
		
		// complex output, just a place holder
		result = new com.webmethods.caf.wsclient.bsu_config.wsd.createdeploymentrecord_wsd.createDeploymentRecordResponse();
		
	}
	
	
	/**
	 * Method parameters bean
	 */
	public class Parameters  implements java.io.Serializable {

		private static final long serialVersionUID = 7493751817247835136L;

		public Parameters() {
		}
	
		private com.webmethods.caf.wsclient.bsu_config.wsd.createdeploymentrecord_wsd.createDeploymentRecord createDeploymentRecord  = new  com.webmethods.caf.wsclient.bsu_config.wsd.createdeploymentrecord_wsd.createDeploymentRecord() ;

		public com.webmethods.caf.wsclient.bsu_config.wsd.createdeploymentrecord_wsd.createDeploymentRecord getCreateDeploymentRecord() {
			return createDeploymentRecord;
		}

		public void setCreateDeploymentRecord(com.webmethods.caf.wsclient.bsu_config.wsd.createdeploymentrecord_wsd.createDeploymentRecord createDeploymentRecord) {
			this.createDeploymentRecord = createDeploymentRecord;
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
	public com.webmethods.caf.wsclient.bsu_config.wsd.createdeploymentrecord_wsd.createDeploymentRecordResponse getResult() {
		return (com.webmethods.caf.wsclient.bsu_config.wsd.createdeploymentrecord_wsd.createDeploymentRecordResponse)result;
	}
	

		
}