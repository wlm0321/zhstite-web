//ODA Generated JavaScript Stub for ReiExpVS.java.getHospital
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="getHospitalStub.js"></script>
function getHospitalInfoByCode(dto,succfun,failfun){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.dto = dto;
  odin.Ajax.request(contextPath+"/com/insigma/siis/local/module/common/search/GetHospitalInfoByCodeAction.do?method=getHospitalInfoByCode",,
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun);
}

