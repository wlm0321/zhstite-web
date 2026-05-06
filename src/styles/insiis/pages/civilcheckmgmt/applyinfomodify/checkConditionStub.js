//ODA Generated JavaScript Stub for ApplyInfoModifyVS.java.checkCondition
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="checkConditionStub.js"></script>
function checkCondition(dto,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.dto = dto;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/civilcheckmgmt/applyinfomodify/CheckConditionAction.do?method=checkCondition',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

