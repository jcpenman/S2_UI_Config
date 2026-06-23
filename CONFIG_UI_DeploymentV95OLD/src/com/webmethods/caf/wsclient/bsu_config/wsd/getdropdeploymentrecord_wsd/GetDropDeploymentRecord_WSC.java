package com.webmethods.caf.wsclient.bsu_config.wsd.getdropdeploymentrecord_wsd;


import com.webmethods.caf.faces.data.ws.glue.GlueWSClientContentProvider;

/**
 * Glue Web Service Client bean generated for 
 * com.webmethods.caf.wsclient.bsu_config.wsd.getdropdeploymentrecord_wsd.IgetDropDeploymentRecord_WSD_PortType.getDropDeploymentRecord.
 */
public class GetDropDeploymentRecord_WSC extends GlueWSClientContentProvider {

	private static final long serialVersionUID = 4086268581554690048L;

	/**
	 * Default constructor
	 */
	public GetDropDeploymentRecord_WSC() {
		super(com.webmethods.caf.wsclient.bsu_config.wsd.getdropdeploymentrecord_wsd.IgetDropDeploymentRecord_WSD_PortType.class, // port type proxy class
			"getDropDeploymentRecord", // method to invoke
			new String[] { "getDropDeploymentRecord", }, // method parameter names
			new Class[] { com.webmethods.caf.wsclient.bsu_config.wsd.getdropdeploymentrecord_wsd.getDropDeploymentRecord.class, } // method parameter types
		);
		// wsdl and maps by are saved in the same package
		setWsdlUrl("classpath:getDropDeploymentRecord_WSD.wsdl");
		setMapUrls(new String[] { "classpath:getDropDeploymentRecord_WSD.map", });

		// init wsclient
		initParams();
		
		// parameters bean
		parameters = new Parameters();
		
		// complex output, just a place holder
		result = new com.webmethods.caf.wsclient.bsu_config.wsd.getdropdeploymentrecord_wsd.getDropDeploymentRecordResponse();
		
	}
	
	
	/**
	 * Method parameters bean
	 */
	public class Parameters  implements java.io.Serializable {

		private static final long serialVersionUID = 2696121133052919808L;

		public Parameters() {
		}
	
		private com.webmethods.caf.wsclient.bsu_config.wsd.getdropdeploymentrecord_wsd.getDropDeploymentRecord getDropDeploymentRecord  = new  com.webmethods.caf.wsclient.bsu_config.wsd.getdropdeploymentrecord_wsd.getDropDeploymentRecord() ;

		public com.webmethods.caf.wsclient.bsu_config.wsd.getdropdeploymentrecord_wsd.getDropDeploymentRecord getGetDropDeploymentRecord() {
			return getDropDeploymentRecord;
		}

		public void setGetDropDeploymentRecord(com.webmethods.caf.wsclient.bsu_config.wsd.getdropdeploymentrecord_wsd.getDropDeploymentRecord getDropDeploymentRecord) {
			this.getDropDeploymentRecord = getDropDeploymentRecord;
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
	public com.webmethods.caf.wsclient.bsu_config.wsd.getdropdeploymentrecord_wsd.getDropDeploymentRecordResponse getResult() {
		return (com.webmethods.caf.wsclient.bsu_config.wsd.getdropdeploymentrecord_wsd.getDropDeploymentRecordResponse)result;
	}
	

		
}