//ODA Generated JavaScript Stub for EnterpriseRegVS.java.checkPersonInfo
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="checkPersonInfoStub.js"></script>
function checkPersonInfo(eac152,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.eac152 = eac152;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/oldagemgmt/enterprisereg/CheckPersonInfoAction.do?method=checkPersonInfo',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

