//ODA Generated JavaScript Stub for FertilityVS.java.checkAreadyConfirm
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="checkAreadyConfirmStub.js"></script>
function checkAreadyConfirm(aac001,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.aac001 = aac001;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/maternitymgmt/fertility/CheckAreadyConfirmAction.do?method=checkAreadyConfirm',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

