package com.webmethods.caf.wsclient.bsu_config.wsd.updatedropcontents_wsd;


import com.webmethods.caf.faces.data.ws.glue.GlueWSClientContentProvider;

/**
 * Glue Web Service Client bean generated for 
 * com.webmethods.caf.wsclient.bsu_config.wsd.updatedropcontents_wsd.IupdateDropContents_WSD_PortType.updateDropContents.
 */
public class UpdateDropContents_WSC extends GlueWSClientContentProvider {

	private static final long serialVersionUID = 9185117743172847616L;

	/**
	 * Default constructor
	 */
	public UpdateDropContents_WSC() {
		super(com.webmethods.caf.wsclient.bsu_config.wsd.updatedropcontents_wsd.IupdateDropContents_WSD_PortType.class, // port type proxy class
			"updateDropContents", // method to invoke
			new String[] { "updateDropContents", }, // method parameter names
			new Class[] { com.webmethods.caf.wsclient.bsu_config.wsd.updatedropcontents_wsd.updateDropContents.class, } // method parameter types
		);
		// wsdl and maps by are saved in the same package
		setWsdlUrl("classpath:updateDropContents_WSD.wsdl");
		setMapUrls(new String[] { "classpath:updateDropContents_WSD.map", });

		// init wsclient
		initParams();
		
		// parameters bean
		parameters = new Parameters();
		
		// complex output, just a place holder
		result = new com.webmethods.caf.wsclient.bsu_config.wsd.updatedropcontents_wsd.updateDropContentsResponse();
		
	}
	
	
	/**
	 * Method parameters bean
	 */
	public class Parameters  implements java.io.Serializable {

		private static final long serialVersionUID = 6471672378315509760L;

		public Parameters() {
		}
	
		private com.webmethods.caf.wsclient.bsu_config.wsd.updatedropcontents_wsd.updateDropContents updateDropContents  = new  com.webmethods.caf.wsclient.bsu_config.wsd.updatedropcontents_wsd.updateDropContents() ;

		public com.webmethods.caf.wsclient.bsu_config.wsd.updatedropcontents_wsd.updateDropContents getUpdateDropContents() {
			return updateDropContents;
		}

		public void setUpdateDropContents(com.webmethods.caf.wsclient.bsu_config.wsd.updatedropcontents_wsd.updateDropContents updateDropContents) {
			this.updateDropContents = updateDropContents;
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
	public com.webmethods.caf.wsclient.bsu_config.wsd.updatedropcontents_wsd.updateDropContentsResponse getResult() {
		return (com.webmethods.caf.wsclient.bsu_config.wsd.updatedropcontents_wsd.updateDropContentsResponse)result;
	}
	

		
}