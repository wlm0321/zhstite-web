//ODA Generated JavaScript Stub for SpecialPropertyAlterVS.java.getSex
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="getSexStub.js"></script>
function getSex(idCard,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.idCard = idCard;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/insuredmgmt/specialpropertyalter/GetSexAction.do?method=getSex',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

