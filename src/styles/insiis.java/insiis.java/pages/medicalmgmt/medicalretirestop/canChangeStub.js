//ODA Generated JavaScript Stub for MedicalRetireStopVS.java.canChange
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="canChangeStub.js"></script>
function canChange(dto,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.dto = dto;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/medicalmgmt/medicalretirestop/CanChangeAction.do?method=canChange',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

