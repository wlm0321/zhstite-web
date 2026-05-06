//ODA Generated JavaScript Stub for BenefitOncePayCalDeadVS.java.checkAlreadyConfirm
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="checkAlreadyConfirmStub.js"></script>
function checkAlreadyConfirm(aac001,aaz159,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.aac001 = aac001;
  ODA_TRANSMIT_OBJECT.aaz159 = aaz159;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/oldagemgmt/benefitoncepaycaldead/CheckAlreadyConfirmAction.do?method=checkAlreadyConfirm',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

