//ODA Generated JavaScript Stub for PoliceDataMaintainVS.java.checkIdCardRepeated
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="checkIdCardRepeatedStub.js"></script>
function checkIdCardRepeated(aae135,aae001succfun,failfun){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.aae135 = aae135;
  ODA_TRANSMIT_OBJECT.aae001 = aae001;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/ruralmedmgmt/policedatamaintain/CheckIdCardRepeatedAction.do?method=checkIdCardRepeated',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun);
}

