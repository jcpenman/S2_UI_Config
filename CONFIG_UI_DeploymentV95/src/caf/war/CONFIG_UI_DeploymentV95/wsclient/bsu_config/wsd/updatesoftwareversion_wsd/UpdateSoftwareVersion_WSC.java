package caf.war.CONFIG_UI_DeploymentV95.wsclient.bsu_config.wsd.updatesoftwareversion_wsd;


import com.webmethods.caf.faces.data.ws.glue.GlueWSClientContentProvider;
import javax.faces.bean.ManagedBean;
import javax.faces.bean.RequestScoped;
import com.webmethods.caf.faces.annotations.DTManagedBean;
import com.webmethods.caf.faces.annotations.BeanType;

/**
 * Glue Web Service Client bean generated for 
 * caf.war.CONFIG_UI_DeploymentV95.wsclient.bsu_config.wsd.updatesoftwareversion_wsd.IupdateSoftwareVersion_WSD_PortType.updateSoftwareVersion.
 */
@ManagedBean(name = "UpdateSoftwareVersion")
@RequestScoped
@DTManagedBean(beanType = BeanType.DEFAULT)
public class UpdateSoftwareVersion_WSC extends GlueWSClientContentProvider {

	private static final long serialVersionUID = 7731865797195343872L;

	/**
	 * Default constructor
	 */
	public UpdateSoftwareVersion_WSC() {
		super(caf.war.CONFIG_UI_DeploymentV95.wsclient.bsu_config.wsd.updatesoftwareversion_wsd.IupdateSoftwareVersion_WSD_PortType.class, // port type proxy class
			"updateSoftwareVersion", // method to invoke
			new String[] { "updateSoftwareVersion", }, // method parameter names
			new Class[] { caf.war.CONFIG_UI_DeploymentV95.wsclient.bsu_config.wsd.updatesoftwareversion_wsd.updateSoftwareVersion.class, } // method parameter types
		);
		// wsdl and maps by are saved in the same package
		setWsdlUrl("classpath:updateSoftwareVersion_WSD.wsdl");
		setMapUrls(new String[] { "classpath:updateSoftwareVersion_WSD.map", });

		// init wsclient
		initParams();
		
		// parameters bean
		parameters = new Parameters();
		
		// complex output, just a place holder
		result = new caf.war.CONFIG_UI_DeploymentV95.wsclient.bsu_config.wsd.updatesoftwareversion_wsd.updateSoftwareVersionResponse();
		
	}
	
	
	/**
	 * Method parameters bean
	 */
	public class Parameters  implements java.io.Serializable {

		private static final long serialVersionUID = 264897030886778880L;

		public Parameters() {
		}
	
		private caf.war.CONFIG_UI_DeploymentV95.wsclient.bsu_config.wsd.updatesoftwareversion_wsd.updateSoftwareVersion updateSoftwareVersion  = new  caf.war.CONFIG_UI_DeploymentV95.wsclient.bsu_config.wsd.updatesoftwareversion_wsd.updateSoftwareVersion() ;

		public caf.war.CONFIG_UI_DeploymentV95.wsclient.bsu_config.wsd.updatesoftwareversion_wsd.updateSoftwareVersion getUpdateSoftwareVersion() {
			return updateSoftwareVersion;
		}

		public void setUpdateSoftwareVersion(caf.war.CONFIG_UI_DeploymentV95.wsclient.bsu_config.wsd.updatesoftwareversion_wsd.updateSoftwareVersion updateSoftwareVersion) {
			this.updateSoftwareVersion = updateSoftwareVersion;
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
	public caf.war.CONFIG_UI_DeploymentV95.wsclient.bsu_config.wsd.updatesoftwareversion_wsd.updateSoftwareVersionResponse getResult() {
		return (caf.war.CONFIG_UI_DeploymentV95.wsclient.bsu_config.wsd.updatesoftwareversion_wsd.updateSoftwareVersionResponse)result;
	}
	

		
}