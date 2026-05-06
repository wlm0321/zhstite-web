//ODA Generated JavaScript Stub for IncumbencyToRetireVS.java.getPersonnelTerminateInsuranceInfoByAaz001
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="getPersonnelTerminateInsuranceInfoByAaz001Stub.js"></script>
function getPersonnelTerminateInsuranceInfoByAaz001(aac001,eab001,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.aac001 = aac001;
  ODA_TRANSMIT_OBJECT.eab001 = eab001;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/insuredmgmt/incumbencytoretire/GetPersonnelTerminateInsuranceInfoByAaz001Action.do?method=getPersonnelTerminateInsuranceInfoByAaz001',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

