package com.webmethods.caf.wsclient.bsu_config.wsd.getconfigdata_wsd;


import com.webmethods.caf.faces.data.ws.glue.GlueWSClientContentProvider;

/**
 * Glue Web Service Client bean generated for 
 * com.webmethods.caf.wsclient.bsu_config.wsd.getconfigdata_wsd.IgetConfigData_WSD_PortType.getConfigData.
 */
public class GetConfigData_WSC extends GlueWSClientContentProvider {

	private static final long serialVersionUID = 73909987653508096L;

	/**
	 * Default constructor
	 */
	public GetConfigData_WSC() {
		super(com.webmethods.caf.wsclient.bsu_config.wsd.getconfigdata_wsd.IgetConfigData_WSD_PortType.class, // port type proxy class
			"getConfigData", // method to invoke
			new String[] { "getConfigData", }, // method parameter names
			new Class[] { com.webmethods.caf.wsclient.bsu_config.wsd.getconfigdata_wsd.getConfigData.class, } // method parameter types
		);
		// wsdl and maps by are saved in the same package
		setWsdlUrl("classpath:getConfigData_WSD.wsdl");
		setMapUrls(new String[] { "classpath:getConfigData_WSD.map", });

		// init wsclient
		initParams();
		
		// parameters bean
		parameters = new Parameters();
		
		// complex output, just a place holder
		result = new com.webmethods.caf.wsclient.bsu_config.wsd.getconfigdata_wsd.getConfigDataResponse();
		
	}
	
	
	/**
	 * Method parameters bean
	 */
	public class Parameters  implements java.io.Serializable {

		private static final long serialVersionUID = 1233308774561620992L;

		public Parameters() {
		}
	
		private com.webmethods.caf.wsclient.bsu_config.wsd.getconfigdata_wsd.getConfigData getConfigData  = new  com.webmethods.caf.wsclient.bsu_config.wsd.getconfigdata_wsd.getConfigData() ;

		public com.webmethods.caf.wsclient.bsu_config.wsd.getconfigdata_wsd.getConfigData getGetConfigData() {
			return getConfigData;
		}

		public void setGetConfigData(com.webmethods.caf.wsclient.bsu_config.wsd.getconfigdata_wsd.getConfigData getConfigData) {
			this.getConfigData = getConfigData;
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
	public com.webmethods.caf.wsclient.bsu_config.wsd.getconfigdata_wsd.getConfigDataResponse getResult() {
		return (com.webmethods.caf.wsclient.bsu_config.wsd.getconfigdata_wsd.getConfigDataResponse)result;
	}
	

		
}