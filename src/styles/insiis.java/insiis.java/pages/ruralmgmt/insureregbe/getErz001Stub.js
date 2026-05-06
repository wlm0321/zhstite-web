//ODA Generated JavaScript Stub for JBAgricImport1VS.java.getErz001
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="getErz001Stub.js"></script>
function getErz001(aac001,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.aac001 = aac001;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/oldagemgmt/jbagricimport1/GetErz001Action.do?method=getErz001',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

