//ODA Generated JavaScript Stub for PersonAccountVS.java.getOldAgeAccountInfo
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="getOldAgeAccountInfoStub.js"></script>
function getOldAgeAccountInfo(aab023,eab009,aab001,aab002,eac001,eac002,aac031,aae140,aae001,aab301,eac040,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.aab023 = aab023;
  ODA_TRANSMIT_OBJECT.eab009 = eab009;
  ODA_TRANSMIT_OBJECT.aab001 = aab001;
  ODA_TRANSMIT_OBJECT.aab002 = aab002;
  ODA_TRANSMIT_OBJECT.eac001 = eac001;
  ODA_TRANSMIT_OBJECT.eac002 = eac002;
  ODA_TRANSMIT_OBJECT.aac031 = aac031;
  ODA_TRANSMIT_OBJECT.aae140 = aae140;
  ODA_TRANSMIT_OBJECT.aae001 = aae001;
  ODA_TRANSMIT_OBJECT.aab301 = aab301;
  ODA_TRANSMIT_OBJECT.eac040 = eac040;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/accoutmgmt/personaccount/GetOldAgeAccountInfoAction.do?method=getOldAgeAccountInfo',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

