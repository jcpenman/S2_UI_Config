package com.webmethods.caf.wsclient.bsu_config.wsd.updatereleasenotes_wsd;


import com.webmethods.caf.faces.data.ws.glue.GlueWSClientContentProvider;

/**
 * Glue Web Service Client bean generated for 
 * com.webmethods.caf.wsclient.bsu_config.wsd.updatereleasenotes_wsd.IupdateReleaseNotes_WSD_PortType.updateReleaseNotes.
 */
public class UpdateReleaseNotes_WSC extends GlueWSClientContentProvider {

	private static final long serialVersionUID = 3093159816152131584L;

	/**
	 * Default constructor
	 */
	public UpdateReleaseNotes_WSC() {
		super(com.webmethods.caf.wsclient.bsu_config.wsd.updatereleasenotes_wsd.IupdateReleaseNotes_WSD_PortType.class, // port type proxy class
			"updateReleaseNotes", // method to invoke
			new String[] { "updateReleaseNotes", }, // method parameter names
			new Class[] { com.webmethods.caf.wsclient.bsu_config.wsd.updatereleasenotes_wsd.updateReleaseNotes.class, } // method parameter types
		);
		// wsdl and maps by are saved in the same package
		setWsdlUrl("classpath:updateReleaseNotes_WSD.wsdl");
		setMapUrls(new String[] { "classpath:updateReleaseNotes_WSD.map", });

		// init wsclient
		initParams();
		
		// parameters bean
		parameters = new Parameters();
		
		// complex output, just a place holder
		result = new com.webmethods.caf.wsclient.bsu_config.wsd.updatereleasenotes_wsd.updateReleaseNotesResponse();
		
	}
	
	
	/**
	 * Method parameters bean
	 */
	public class Parameters  implements java.io.Serializable {

		private static final long serialVersionUID = 4027280722058914816L;

		public Parameters() {
		}
	
		private com.webmethods.caf.wsclient.bsu_config.wsd.updatereleasenotes_wsd.updateReleaseNotes updateReleaseNotes  = new  com.webmethods.caf.wsclient.bsu_config.wsd.updatereleasenotes_wsd.updateReleaseNotes() ;

		public com.webmethods.caf.wsclient.bsu_config.wsd.updatereleasenotes_wsd.updateReleaseNotes getUpdateReleaseNotes() {
			return updateReleaseNotes;
		}

		public void setUpdateReleaseNotes(com.webmethods.caf.wsclient.bsu_config.wsd.updatereleasenotes_wsd.updateReleaseNotes updateReleaseNotes) {
			this.updateReleaseNotes = updateReleaseNotes;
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
	public com.webmethods.caf.wsclient.bsu_config.wsd.updatereleasenotes_wsd.updateReleaseNotesResponse getResult() {
		return (com.webmethods.caf.wsclient.bsu_config.wsd.updatereleasenotes_wsd.updateReleaseNotesResponse)result;
	}
	

		
}