//ODA Generated JavaScript Stub for BenefitOncePayCalDeadVS.java.checkPersonIsOldageTransferOrNot
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="checkPersonIsOldageTransferOrNotStub.js"></script>
function checkPersonIsOldageTransferOrNot(aac001,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.aac001 = aac001;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/oldagemgmt/benefitoncepaycaldead/CheckPersonIsOldageTransferOrNotAction.do?method=checkPersonIsOldageTransferOrNot',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

