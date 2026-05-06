//ODA Generated JavaScript Stub for PoliceDataMaintainVS.java.getEaz077
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="getEaz077Stub.js"></script>
function getEaz077(eaz076,aae001,succfun,failfun){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.eaz076 = eaz076;
  ODA_TRANSMIT_OBJECT.aae001 = aae001;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/ruralmedmgmt/policedatamaintain/GetEaz077Action.do?method=getEaz077',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun);
}

