//ODA Generated JavaScript Stub for InjuryRegAlterVS.java.checkAlreadyConfirm
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="checkAlreadyConfirmStub.js"></script>
function checkAlreadyConfirm(aaz127,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.aaz127 = aaz127;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/injurymgmt/injuryregalter/CheckAlreadyConfirmAction.do?method=checkAlreadyConfirm',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

