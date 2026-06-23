package com.webmethods.caf.wsclient.bsu_config.wsd.getunreleaseddrops_wsd;


import com.webmethods.caf.faces.data.ws.glue.GlueWSClientContentProvider;

/**
 * Glue Web Service Client bean generated for 
 * com.webmethods.caf.wsclient.bsu_config.wsd.getunreleaseddrops_wsd.IgetUnReleasedDrops_WSD_PortType.getUnReleasedDrops.
 */
public class GetUnReleasedDrops_WSC extends GlueWSClientContentProvider {

	private static final long serialVersionUID = 4472405009006163968L;

	/**
	 * Default constructor
	 */
	public GetUnReleasedDrops_WSC() {
		super(com.webmethods.caf.wsclient.bsu_config.wsd.getunreleaseddrops_wsd.IgetUnReleasedDrops_WSD_PortType.class, // port type proxy class
			"getUnReleasedDrops", // method to invoke
			new String[] { "getUnReleasedDrops", }, // method parameter names
			new Class[] { com.webmethods.caf.wsclient.bsu_config.wsd.getunreleaseddrops_wsd.getUnReleasedDrops.class, } // method parameter types
		);
		// wsdl and maps by are saved in the same package
		setWsdlUrl("classpath:getUnReleasedDrops_WSD.wsdl");
		setMapUrls(new String[] { "classpath:getUnReleasedDrops_WSD.map", });

		// init wsclient
		initParams();
		
		// parameters bean
		parameters = new Parameters();
		
		// complex output, just a place holder
		result = new com.webmethods.caf.wsclient.bsu_config.wsd.getunreleaseddrops_wsd.getUnReleasedDropsResponse();
		
	}
	
	
	/**
	 * Method parameters bean
	 */
	public class Parameters  implements java.io.Serializable {

		private static final long serialVersionUID = 6086719396132376576L;

		public Parameters() {
		}
	
		private com.webmethods.caf.wsclient.bsu_config.wsd.getunreleaseddrops_wsd.getUnReleasedDrops getUnReleasedDrops  = new  com.webmethods.caf.wsclient.bsu_config.wsd.getunreleaseddrops_wsd.getUnReleasedDrops() ;

		public com.webmethods.caf.wsclient.bsu_config.wsd.getunreleaseddrops_wsd.getUnReleasedDrops getGetUnReleasedDrops() {
			return getUnReleasedDrops;
		}

		public void setGetUnReleasedDrops(com.webmethods.caf.wsclient.bsu_config.wsd.getunreleaseddrops_wsd.getUnReleasedDrops getUnReleasedDrops) {
			this.getUnReleasedDrops = getUnReleasedDrops;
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
	public com.webmethods.caf.wsclient.bsu_config.wsd.getunreleaseddrops_wsd.getUnReleasedDropsResponse getResult() {
		return (com.webmethods.caf.wsclient.bsu_config.wsd.getunreleaseddrops_wsd.getUnReleasedDropsResponse)result;
	}
	

		
}