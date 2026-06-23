package com.webmethods.caf.wsclient.bsu_config.wsd.sealrelease_wsd;


import com.webmethods.caf.faces.data.ws.glue.GlueWSClientContentProvider;

/**
 * Glue Web Service Client bean generated for 
 * com.webmethods.caf.wsclient.bsu_config.wsd.sealrelease_wsd.IsealRelease_WSD_PortType.sealRelease.
 */
public class SealRelease_WSC extends GlueWSClientContentProvider {

	private static final long serialVersionUID = 2462791033307559936L;

	/**
	 * Default constructor
	 */
	public SealRelease_WSC() {
		super(com.webmethods.caf.wsclient.bsu_config.wsd.sealrelease_wsd.IsealRelease_WSD_PortType.class, // port type proxy class
			"sealRelease", // method to invoke
			new String[] { "sealRelease", }, // method parameter names
			new Class[] { com.webmethods.caf.wsclient.bsu_config.wsd.sealrelease_wsd.sealRelease.class, } // method parameter types
		);
		// wsdl and maps by are saved in the same package
		setWsdlUrl("classpath:sealRelease_WSD.wsdl");
		setMapUrls(new String[] { "classpath:sealRelease_WSD.map", });

		// init wsclient
		initParams();
		
		// parameters bean
		parameters = new Parameters();
		
		// complex output, just a place holder
		result = new com.webmethods.caf.wsclient.bsu_config.wsd.sealrelease_wsd.sealReleaseResponse();
		
	}
	
	
	/**
	 * Method parameters bean
	 */
	public class Parameters  implements java.io.Serializable {

		private static final long serialVersionUID = 7657486461314725888L;

		public Parameters() {
		}
	
		private com.webmethods.caf.wsclient.bsu_config.wsd.sealrelease_wsd.sealRelease sealRelease  = new  com.webmethods.caf.wsclient.bsu_config.wsd.sealrelease_wsd.sealRelease() ;

		public com.webmethods.caf.wsclient.bsu_config.wsd.sealrelease_wsd.sealRelease getSealRelease() {
			return sealRelease;
		}

		public void setSealRelease(com.webmethods.caf.wsclient.bsu_config.wsd.sealrelease_wsd.sealRelease sealRelease) {
			this.sealRelease = sealRelease;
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
	public com.webmethods.caf.wsclient.bsu_config.wsd.sealrelease_wsd.sealReleaseResponse getResult() {
		return (com.webmethods.caf.wsclient.bsu_config.wsd.sealrelease_wsd.sealReleaseResponse)result;
	}
	

		
}