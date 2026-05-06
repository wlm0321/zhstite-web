//ODA Generated JavaScript Stub for EgressHospitalCrossProvinceVS.java.getTelToAcc001
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="getTelToAcc001Stub.js"></script>
function getTelToAcc001(aac001,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.aac001 = aac001;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/medicalmgmt/egresshospitalcrossprovince/GetTelToAcc001Action.do?method=getTelToAcc001',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

