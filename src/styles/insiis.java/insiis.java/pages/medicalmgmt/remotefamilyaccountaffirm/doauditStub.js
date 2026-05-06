//ODA Generated JavaScript Stub for RemoteFamilyAccountAffirmVS.java.doaudit
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="doauditStub.js"></script>
function doaudit(dto,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.dto = dto;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/medicalmgmt/remotefamilyaccountaffirm/DoauditAction.do?method=doaudit',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

