//ODA Generated JavaScript Stub for EnterbenefitConfirmVS.java.checkTreat
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="checkTreatStub.js"></script>
function checkTreat(aac001,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.aac001 = aac001;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/oldagemgmt/enterbenefitconfirm/CheckTreatAction.do?method=checkTreat',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

