//ODA Generated JavaScript Stub for MedFeeReimburseVS.java.getHospitalInfo
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="getHospitalInfoStub.js"></script>
function getHospitalInfo(dto,succfun,failfun){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.dto = dto;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/injurymgmt/medfeereimburse/GetHospitalInfoAction.do?method=getHospitalInfo',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun);
}

