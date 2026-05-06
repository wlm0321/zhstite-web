//ODA Generated JavaScript Stub for BenefitTerminateVS.java.isInHospital
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="isInHospitalStub.js"></script>
function isInHospital(aac001,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.aac001 = aac001;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/oldagemgmt/benefitterminate/IsInHospitalAction.do?method=isInHospital',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

