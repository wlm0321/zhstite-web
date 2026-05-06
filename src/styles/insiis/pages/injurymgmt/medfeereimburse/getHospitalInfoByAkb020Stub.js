//ODA Generated JavaScript Stub for MedFeeReimburseVS.java.getHospitalInfoByAkb020
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="getHospitalInfoByAkb020Stub.js"></script>
function getHospitalInfoByAkb020(akb020,succfun,failfun){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.akb020 = akb020;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/injurymgmt/medfeereimburse/GetHospitalInfoByAkb020Action.do?method=getHospitalInfoByAkb020',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun);
}

