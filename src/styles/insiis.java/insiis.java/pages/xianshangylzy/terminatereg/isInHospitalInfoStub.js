//ODA Generated JavaScript Stub for TerminateRegVS.java.isInHospitalInfo
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="isInHospitalInfoStub.js"></script>
function isInHospitalInfo(aac001,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.aac001 = aac001;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/insuredmgmt/terminatereg/IsInHospitalInfoAction.do?method=isInHospitalInfo',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

