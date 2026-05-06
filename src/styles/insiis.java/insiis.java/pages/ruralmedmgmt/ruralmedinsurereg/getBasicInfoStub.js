//ODA Generated JavaScript Stub for RuralMedInsureRegVS.java.getBasicInfo
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="getBasicInfoStub.js"></script>
function getBasicInfo(eaz076,eaz077,aae001,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.eaz076 = eaz076;
  ODA_TRANSMIT_OBJECT.eaz077 = eaz077;
  ODA_TRANSMIT_OBJECT.aae001 = aae001;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/ruralmedmgmt/ruralmedinsurereg/GetBasicInfoAction.do?method=getBasicInfo',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

