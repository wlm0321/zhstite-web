//ODA Generated JavaScript Stub for PoliceDataMaintainVS.java.getPoliceData
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="getPoliceDataStub.js"></script>
function getPoliceData(aae001,eaz088,aae135,aac003,succfun,failfun){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.aae001 = aae001;
  ODA_TRANSMIT_OBJECT.eaz088 = eaz088;
  ODA_TRANSMIT_OBJECT.aae135 = aae135;
  ODA_TRANSMIT_OBJECT.aac003 = aac003;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/ruralmedmgmt/policedatamaintain/GetPoliceDataAction.do?method=getPoliceData',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun);
}

