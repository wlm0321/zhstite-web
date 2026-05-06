//ODA Generated JavaScript Stub for RuralMedBackVS.java.getVillageInfo
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="getVillageInfoStub.js"></script>
function getVillageInfo(aac001,aae001,succfun,failfun){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.aac001 = aac001;
  ODA_TRANSMIT_OBJECT.aae001 = aae001;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/ruralmedmgmt/ruralmedback/GetVillageInfoAction.do?method=getVillageInfo',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun);
}

