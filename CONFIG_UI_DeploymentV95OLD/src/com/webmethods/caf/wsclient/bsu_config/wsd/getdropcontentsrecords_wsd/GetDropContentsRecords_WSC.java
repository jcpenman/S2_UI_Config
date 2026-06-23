package com.webmethods.caf.wsclient.bsu_config.wsd.getdropcontentsrecords_wsd;


import com.webmethods.caf.faces.data.ws.glue.GlueWSClientContentProvider;

/**
 * Glue Web Service Client bean generated for 
 * com.webmethods.caf.wsclient.bsu_config.wsd.getdropcontentsrecords_wsd.IgetDropContentsRecords_WSD_PortType.getDropContentsRecords.
 */
public class GetDropContentsRecords_WSC extends GlueWSClientContentProvider {

	private static final long serialVersionUID = 795461602182758400L;

	/**
	 * Default constructor
	 */
	public GetDropContentsRecords_WSC() {
		super(com.webmethods.caf.wsclient.bsu_config.wsd.getdropcontentsrecords_wsd.IgetDropContentsRecords_WSD_PortType.class, // port type proxy class
			"getDropContentsRecords", // method to invoke
			new String[] { "getDropContentsRecords", }, // method parameter names
			new Class[] { com.webmethods.caf.wsclient.bsu_config.wsd.getdropcontentsrecords_wsd.getDropContentsRecords.class, } // method parameter types
		);
		// wsdl and maps by are saved in the same package
		setWsdlUrl("classpath:getDropContentsRecords_WSD.wsdl");
		setMapUrls(new String[] { "classpath:getDropContentsRecords_WSD.map", });

		// init wsclient
		initParams();
		
		// parameters bean
		parameters = new Parameters();
		
		// complex output, just a place holder
		result = new com.webmethods.caf.wsclient.bsu_config.wsd.getdropcontentsrecords_wsd.getDropContentsRecordsResponse();
		
	}
	
	
	/**
	 * Method parameters bean
	 */
	public class Parameters  implements java.io.Serializable {

		private static final long serialVersionUID = 6322677095796176896L;

		public Parameters() {
		}
	
		private com.webmethods.caf.wsclient.bsu_config.wsd.getdropcontentsrecords_wsd.getDropContentsRecords getDropContentsRecords  = new  com.webmethods.caf.wsclient.bsu_config.wsd.getdropcontentsrecords_wsd.getDropContentsRecords() ;

		public com.webmethods.caf.wsclient.bsu_config.wsd.getdropcontentsrecords_wsd.getDropContentsRecords getGetDropContentsRecords() {
			return getDropContentsRecords;
		}

		public void setGetDropContentsRecords(com.webmethods.caf.wsclient.bsu_config.wsd.getdropcontentsrecords_wsd.getDropContentsRecords getDropContentsRecords) {
			this.getDropContentsRecords = getDropContentsRecords;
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
	public com.webmethods.caf.wsclient.bsu_config.wsd.getdropcontentsrecords_wsd.getDropContentsRecordsResponse getResult() {
		return (com.webmethods.caf.wsclient.bsu_config.wsd.getdropcontentsrecords_wsd.getDropContentsRecordsResponse)result;
	}
	

		
}