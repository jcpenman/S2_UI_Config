package com.webmethods.caf.wsclient.unit_testing_services.reports.flow.fs_getreleasenotice_wsd;


import com.webmethods.caf.faces.data.ws.glue.GlueWSClientContentProvider;

/**
 * Glue Web Service Client bean generated for 
 * com.webmethods.caf.wsclient.unit_testing_services.reports.flow.fs_getreleasenotice_wsd.IFS_getReleaseNotice_WSD_PortType.FS_getReleaseNotice.
 */
public class GetReleaseNotice_WSC extends GlueWSClientContentProvider {

	private static final long serialVersionUID = 1945849964560446464L;

	/**
	 * Default constructor
	 */
	public GetReleaseNotice_WSC() {
		super(com.webmethods.caf.wsclient.unit_testing_services.reports.flow.fs_getreleasenotice_wsd.IFS_getReleaseNotice_WSD_PortType.class, // port type proxy class
			"FS_getReleaseNotice", // method to invoke
			new String[] { "fs_getreleasenotice",  "result", }, // method parameter names
			new Class[] { com.webmethods.caf.wsclient.unit_testing_services.reports.flow.fs_getreleasenotice_wsd.FS_getReleaseNotice.class,  electric.util.async.Async.class, } // method parameter types
		);
		// wsdl and maps by are saved in the same package
		setWsdlUrl("classpath:FS_getReleaseNotice_WSD.wsdl");
		setMapUrls(new String[] { "classpath:FS_getReleaseNotice_WSD.map", });

		// init wsclient
		initParams();
		
		// parameters bean
		parameters = new Parameters();
		
	}
	
	
	/**
	 * Method parameters bean
	 */
	public class Parameters  implements java.io.Serializable {

		private static final long serialVersionUID = 1544218862016084992L;

		public Parameters() {
		}
	
		private com.webmethods.caf.wsclient.unit_testing_services.reports.flow.fs_getreleasenotice_wsd.FS_getReleaseNotice fs_getreleasenotice  = new  com.webmethods.caf.wsclient.unit_testing_services.reports.flow.fs_getreleasenotice_wsd.FS_getReleaseNotice() ;

		public com.webmethods.caf.wsclient.unit_testing_services.reports.flow.fs_getreleasenotice_wsd.FS_getReleaseNotice getFs_getreleasenotice() {
			return fs_getreleasenotice;
		}

		public void setFs_getreleasenotice(com.webmethods.caf.wsclient.unit_testing_services.reports.flow.fs_getreleasenotice_wsd.FS_getReleaseNotice fs_getreleasenotice) {
			this.fs_getreleasenotice = fs_getreleasenotice;
		} 	
		
	}
	
	
	
	/**
	 * Return method invocation parameters bean
	 */
	public Parameters getParameters() {
		return (Parameters)parameters;
	}	
	


	

		
}