//ODA Generated JavaScript Stub for SpecialPropertyAlterVS.java.checkIdCardRepeated
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="checkIdCardRepeatedStub.js"></script>
function checkIdCardRepeated(idCard,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.idCard = idCard;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/insuredmgmt/specialpropertyalter/CheckIdCardRepeatedAction.do?method=checkIdCardRepeated',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

