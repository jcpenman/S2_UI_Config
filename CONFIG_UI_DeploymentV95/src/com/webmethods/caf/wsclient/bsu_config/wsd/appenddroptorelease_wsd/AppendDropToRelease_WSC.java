package com.webmethods.caf.wsclient.bsu_config.wsd.appenddroptorelease_wsd;


import com.webmethods.caf.faces.data.ws.glue.GlueWSClientContentProvider;

/**
 * Glue Web Service Client bean generated for 
 * com.webmethods.caf.wsclient.bsu_config.wsd.appenddroptorelease_wsd.IappendDropToRelease_WSD_PortType.appendDropToRelease.
 */
public class AppendDropToRelease_WSC extends GlueWSClientContentProvider {

	private static final long serialVersionUID = 2366576824975314944L;

	/**
	 * Default constructor
	 */
	public AppendDropToRelease_WSC() {
		super(com.webmethods.caf.wsclient.bsu_config.wsd.appenddroptorelease_wsd.IappendDropToRelease_WSD_PortType.class, // port type proxy class
			"appendDropToRelease", // method to invoke
			new String[] { "appendDropToRelease", }, // method parameter names
			new Class[] { com.webmethods.caf.wsclient.bsu_config.wsd.appenddroptorelease_wsd.appendDropToRelease.class, } // method parameter types
		);
		// wsdl and maps by are saved in the same package
		setWsdlUrl("classpath:appendDropToRelease_WSD.wsdl");
		setMapUrls(new String[] { "classpath:appendDropToRelease_WSD.map", });

		// init wsclient
		initParams();
		
		// parameters bean
		parameters = new Parameters();
		
		// complex output, just a place holder
		result = new com.webmethods.caf.wsclient.bsu_config.wsd.appenddroptorelease_wsd.appendDropToReleaseResponse();
		
	}
	
	
	/**
	 * Method parameters bean
	 */
	public class Parameters  implements java.io.Serializable {

		private static final long serialVersionUID = 4492882999014020096L;

		public Parameters() {
		}
	
		private com.webmethods.caf.wsclient.bsu_config.wsd.appenddroptorelease_wsd.appendDropToRelease appendDropToRelease  = new  com.webmethods.caf.wsclient.bsu_config.wsd.appenddroptorelease_wsd.appendDropToRelease() ;

		public com.webmethods.caf.wsclient.bsu_config.wsd.appenddroptorelease_wsd.appendDropToRelease getAppendDropToRelease() {
			return appendDropToRelease;
		}

		public void setAppendDropToRelease(com.webmethods.caf.wsclient.bsu_config.wsd.appenddroptorelease_wsd.appendDropToRelease appendDropToRelease) {
			this.appendDropToRelease = appendDropToRelease;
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
	public com.webmethods.caf.wsclient.bsu_config.wsd.appenddroptorelease_wsd.appendDropToReleaseResponse getResult() {
		return (com.webmethods.caf.wsclient.bsu_config.wsd.appenddroptorelease_wsd.appendDropToReleaseResponse)result;
	}
	

		
}