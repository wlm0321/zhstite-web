//ODA Generated JavaScript Stub for PersonTypeAlertApplyVS.java.getPoliceData
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="getPoliceDataStub.js"></script>
function getPoliceData(aae135,aae001,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.aae135 = aae135;
  ODA_TRANSMIT_OBJECT.aae001 = aae001;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/ruralmedmgmt/persontypealertapply/GetPoliceDataAction.do?method=getPoliceData',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

