package com.webmethods.caf.wsclient.bsu_config.wsd.createreleasedeploymentrecord_wsd;


import com.webmethods.caf.faces.data.ws.glue.GlueWSClientContentProvider;

/**
 * Glue Web Service Client bean generated for 
 * com.webmethods.caf.wsclient.bsu_config.wsd.createreleasedeploymentrecord_wsd.IcreateReleaseDeploymentRecord_WSD_PortType.createReleaseDeploymentRecord.
 */
public class CreateReleaseDeploymentRecord_WSC extends GlueWSClientContentProvider {

	private static final long serialVersionUID = 5536252766115964928L;

	/**
	 * Default constructor
	 */
	public CreateReleaseDeploymentRecord_WSC() {
		super(com.webmethods.caf.wsclient.bsu_config.wsd.createreleasedeploymentrecord_wsd.IcreateReleaseDeploymentRecord_WSD_PortType.class, // port type proxy class
			"createReleaseDeploymentRecord", // method to invoke
			new String[] { "createReleaseDeploymentRecord", }, // method parameter names
			new Class[] { com.webmethods.caf.wsclient.bsu_config.wsd.createreleasedeploymentrecord_wsd.createReleaseDeploymentRecord.class, } // method parameter types
		);
		// wsdl and maps by are saved in the same package
		setWsdlUrl("classpath:createReleaseDeploymentRecord_WSD.wsdl");
		setMapUrls(new String[] { "classpath:createReleaseDeploymentRecord_WSD.map", });

		// init wsclient
		initParams();
		
		// parameters bean
		parameters = new Parameters();
		
		// complex output, just a place holder
		result = new com.webmethods.caf.wsclient.bsu_config.wsd.createreleasedeploymentrecord_wsd.createReleaseDeploymentRecordResponse();
		
	}
	
	
	/**
	 * Method parameters bean
	 */
	public class Parameters  implements java.io.Serializable {

		private static final long serialVersionUID = 3336356652296889344L;

		public Parameters() {
		}
	
		private com.webmethods.caf.wsclient.bsu_config.wsd.createreleasedeploymentrecord_wsd.createReleaseDeploymentRecord createReleaseDeploymentRecord  = new  com.webmethods.caf.wsclient.bsu_config.wsd.createreleasedeploymentrecord_wsd.createReleaseDeploymentRecord() ;

		public com.webmethods.caf.wsclient.bsu_config.wsd.createreleasedeploymentrecord_wsd.createReleaseDeploymentRecord getCreateReleaseDeploymentRecord() {
			return createReleaseDeploymentRecord;
		}

		public void setCreateReleaseDeploymentRecord(com.webmethods.caf.wsclient.bsu_config.wsd.createreleasedeploymentrecord_wsd.createReleaseDeploymentRecord createReleaseDeploymentRecord) {
			this.createReleaseDeploymentRecord = createReleaseDeploymentRecord;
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
	public com.webmethods.caf.wsclient.bsu_config.wsd.createreleasedeploymentrecord_wsd.createReleaseDeploymentRecordResponse getResult() {
		return (com.webmethods.caf.wsclient.bsu_config.wsd.createreleasedeploymentrecord_wsd.createReleaseDeploymentRecordResponse)result;
	}
	

		
}