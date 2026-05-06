//ODA Generated JavaScript Stub for HospitalizeExpenseVerifyVS.java.fOraf35Assemble
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="fOraf35AssembleStub.js"></script>
function fOraf35Assemble(dto,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.dto = dto;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/medicalmgmt/hospitalizeexpenseverify/FOraf35AssembleAction.do?method=fOraf35Assemble',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

