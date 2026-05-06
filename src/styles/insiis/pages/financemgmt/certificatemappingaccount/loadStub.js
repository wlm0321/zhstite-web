//ODA Generated JavaScript Stub for CertificateMappingAccountVS.java.load
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="loadStub.js"></script>
function load(ead171,succfun,failfun){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.ead171 = ead171;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/financemgmt/certificatemappingaccount/LoadAction.do?method=load',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun);
}

