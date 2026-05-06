//ODA Generated JavaScript Stub for Register.java.checkshuju
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="checkshujuStub.js"></script>
function checkshuju(info,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.info = info;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/agentgrant/register/CheckshujuAction.do?method=checkshuju',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

