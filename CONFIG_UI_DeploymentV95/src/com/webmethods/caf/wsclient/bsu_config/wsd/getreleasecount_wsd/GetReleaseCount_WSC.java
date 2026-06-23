package com.webmethods.caf.wsclient.bsu_config.wsd.getreleasecount_wsd;


import com.webmethods.caf.faces.data.ws.glue.GlueWSClientContentProvider;

/**
 * Glue Web Service Client bean generated for 
 * com.webmethods.caf.wsclient.bsu_config.wsd.getreleasecount_wsd.IgetReleaseCount_WSD_PortType.getReleaseCount.
 */
public class GetReleaseCount_WSC extends GlueWSClientContentProvider {

	private static final long serialVersionUID = 2982521352881677312L;

	/**
	 * Default constructor
	 */
	public GetReleaseCount_WSC() {
		super(com.webmethods.caf.wsclient.bsu_config.wsd.getreleasecount_wsd.IgetReleaseCount_WSD_PortType.class, // port type proxy class
			"getReleaseCount", // method to invoke
			new String[] { "getReleaseCount", }, // method parameter names
			new Class[] { com.webmethods.caf.wsclient.bsu_config.wsd.getreleasecount_wsd.getReleaseCount.class, } // method parameter types
		);
		// wsdl and maps by are saved in the same package
		setWsdlUrl("classpath:getReleaseCount_WSD.wsdl");
		setMapUrls(new String[] { "classpath:getReleaseCount_WSD.map", });

		// init wsclient
		initParams();
		
		// parameters bean
		parameters = new Parameters();
		
		// complex output, just a place holder
		result = new com.webmethods.caf.wsclient.bsu_config.wsd.getreleasecount_wsd.getReleaseCountResponse();
		
	}
	
	
	/**
	 * Method parameters bean
	 */
	public class Parameters  implements java.io.Serializable {

		private static final long serialVersionUID = 4000954967955890176L;

		public Parameters() {
		}
	
		private com.webmethods.caf.wsclient.bsu_config.wsd.getreleasecount_wsd.getReleaseCount getReleaseCount  = new  com.webmethods.caf.wsclient.bsu_config.wsd.getreleasecount_wsd.getReleaseCount() ;

		public com.webmethods.caf.wsclient.bsu_config.wsd.getreleasecount_wsd.getReleaseCount getGetReleaseCount() {
			return getReleaseCount;
		}

		public void setGetReleaseCount(com.webmethods.caf.wsclient.bsu_config.wsd.getreleasecount_wsd.getReleaseCount getReleaseCount) {
			this.getReleaseCount = getReleaseCount;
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
	public com.webmethods.caf.wsclient.bsu_config.wsd.getreleasecount_wsd.getReleaseCountResponse getResult() {
		return (com.webmethods.caf.wsclient.bsu_config.wsd.getreleasecount_wsd.getReleaseCountResponse)result;
	}
	

		
}