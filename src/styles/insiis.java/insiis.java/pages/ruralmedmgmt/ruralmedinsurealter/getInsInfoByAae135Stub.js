//ODA Generated JavaScript Stub for RuralMedInsureAlterVS.java.getInsInfoByAae135
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="getInsInfoByAae135Stub.js"></script>
function getInsInfoByAae135(aae001,aae135,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.aae001 = aae001;
  ODA_TRANSMIT_OBJECT.aae135 = aae135;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/ruralmedmgmt/ruralmedinsurealter/GetInsInfoByAae135Action.do?method=getInsInfoByAae135',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

