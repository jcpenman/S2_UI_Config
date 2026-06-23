/**
 * 
 */
package com.webmethods.caf.wsclient.bsu_config.wsd.updatedropdeployment_wsd;

/**
 * @author BSU-User
 *
 */

import com.webmethods.caf.faces.data.ws.glue.GlueWSClientContentProvider;

/**
 * Glue Web Service Client bean generated for 
 * com.webmethods.caf.wsclient.bsu_config.wsd.updatedropdeployment_wsd.IupdateDropDeployment_WSD_PortType.updateDropDeployment.
 */
public class UpdateDropDeployment_WSC extends GlueWSClientContentProvider {

	private static final long serialVersionUID = 7379757247368112128L;

	/**
	 * Default constructor
	 */
	public UpdateDropDeployment_WSC() {
		super(com.webmethods.caf.wsclient.bsu_config.wsd.updatedropdeployment_wsd.IupdateDropDeployment_WSD_PortType.class, // port type proxy class
			"updateDropDeployment", // method to invoke
			new String[] { "updateDropDeployment", }, // method parameter names
			new Class[] { com.webmethods.caf.wsclient.bsu_config.wsd.updatedropdeployment_wsd.updateDropDeployment.class, } // method parameter types
		);
		// wsdl and maps by are saved in the same package
		setWsdlUrl("classpath:updateDropDeployment_WSD.wsdl");
		setMapUrls(new String[] { "classpath:updateDropDeployment_WSD.map", });

		// init wsclient
		initParams();
		
		// parameters bean
		parameters = new Parameters();
		
		// complex output, just a place holder
		result = new com.webmethods.caf.wsclient.bsu_config.wsd.updatedropdeployment_wsd.updateDropDeploymentResponse();
		
	}
	
	
	/**
	 * Method parameters bean
	 */
	public class Parameters  implements java.io.Serializable {

		private static final long serialVersionUID = 188579524115679232L;

		public Parameters() {
		}
	
		private com.webmethods.caf.wsclient.bsu_config.wsd.updatedropdeployment_wsd.updateDropDeployment updateDropDeployment  = new  com.webmethods.caf.wsclient.bsu_config.wsd.updatedropdeployment_wsd.updateDropDeployment() ;

		public com.webmethods.caf.wsclient.bsu_config.wsd.updatedropdeployment_wsd.updateDropDeployment getUpdateDropDeployment() {
			return updateDropDeployment;
		}

		public void setUpdateDropDeployment(com.webmethods.caf.wsclient.bsu_config.wsd.updatedropdeployment_wsd.updateDropDeployment updateDropDeployment) {
			this.updateDropDeployment = updateDropDeployment;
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
	public com.webmethods.caf.wsclient.bsu_config.wsd.updatedropdeployment_wsd.updateDropDeploymentResponse getResult() {
		return (com.webmethods.caf.wsclient.bsu_config.wsd.updatedropdeployment_wsd.updateDropDeploymentResponse)result;
	}
	

		
}