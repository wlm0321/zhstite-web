//ODA Generated JavaScript Stub for EnterpriseRegVS.java.cal
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="calStub.js"></script>
function cal(aac001,eae007,Json,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.aac001 = aac001;
  ODA_TRANSMIT_OBJECT.eae007 = eae007;
  ODA_TRANSMIT_OBJECT.Json = Json;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/oldagemgmt/enterprisereg/CalAction.do?method=cal',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

