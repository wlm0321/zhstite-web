//ODA Generated JavaScript Stub for OrgDeferredContrApplyVS.java.getPersonnelInsuranceInfo
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="getPersonnelInsuranceInfoStub.js"></script>
function getPersonnelInsuranceInfo(aaz001,aae140,succfun,failfun){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.aaz001 = aaz001;
  ODA_TRANSMIT_OBJECT.aae140 = aae140;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/fundcollection/orgdeferredcontrapply/GetPersonnelInsuranceInfoAction.do?method=getPersonnelInsuranceInfo',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun);
}

