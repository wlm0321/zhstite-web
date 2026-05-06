//ODA Generated JavaScript Stub for NetdeclarePersonVerifyVS.java.saveFail
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="saveFailStub.js"></script>
function saveFail(dto,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.dto = dto;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/netdeclare/netdeclarepersonverify/SaveFailAction.do?method=saveFail',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

