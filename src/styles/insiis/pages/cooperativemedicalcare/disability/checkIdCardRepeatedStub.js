//ODA Generated JavaScript Stub for DisabilityRegisterVS.java.checkIdCardRepeated
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="checkIdCardRepeatedStub.js"></script>
function checkIdCardRepeated(idCard,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.idCard = idCard;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/cooperativemedicalcare/disbility/CheckIdCardRepeatedAction.do?method=checkIdCardRepeated',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

