//ODA Generated JavaScript Stub for InsureAlterVS.java.getPersonnelInsuranceInfoExceptAaz001
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="getPersonnelInsuranceInfoExceptAaz001Stub.js"></script>
function getPersonnelInsuranceInfoExceptAaz001(aac001,eab001,succfun,failfun){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.aac001 = aac001;
  ODA_TRANSMIT_OBJECT.eab001 = eab001;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/insuredmgmt/insurealter/GetPersonnelInsuranceInfoExceptAaz001Action.do?method=getPersonnelInsuranceInfoExceptAaz001',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun);
}

