//ODA Generated JavaScript Stub for ReiExpVS.java.getHospitalInfoByCode
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="getHospitalInfoByCodeStub.js"></script>
function getHospitalInfoByCode(dto,succfun,failfun){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.dto = dto;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/medicalmgmt/reimburseexpense/GetHospitalInfoByCodeAction.do?method=getHospitalInfoByCode',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun);
}

