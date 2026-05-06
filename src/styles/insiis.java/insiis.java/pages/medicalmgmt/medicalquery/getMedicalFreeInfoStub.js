//ODA Generated JavaScript Stub for MedicalQueryVS.java.getMedicalFreeInfo
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="getMedicalFreeInfoStub.js"></script>
function getMedicalFreeInfo(dto,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.dto = dto;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/medicalmgmt/medicalquery/GetMedicalFreeInfoAction.do?method=getMedicalFreeInfo',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

