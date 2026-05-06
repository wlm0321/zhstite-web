//ODA Generated JavaScript Stub for IncumbencyToRetireVS.java.getPersonnelInsuranceInfoByAaz001
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="getPersonnelInsuranceInfoByAaz001Stub.js"></script>
function getPersonnelInsuranceInfoByAaz001(aac001,eab001,succfun,failfun){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.aac001 = aac001;
  ODA_TRANSMIT_OBJECT.eab001 = eab001;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/insuredmgmt/incumbencytoretire/GetPersonnelInsuranceInfoByAaz001Action.do?method=getPersonnelInsuranceInfoByAaz001',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun);
}

