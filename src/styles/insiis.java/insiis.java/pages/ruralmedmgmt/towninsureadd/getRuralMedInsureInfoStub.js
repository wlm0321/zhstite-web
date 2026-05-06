//ODA Generated JavaScript Stub for TownInsureAddVS.java.getRuralMedInsureInfo
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="getRuralMedInsureInfoStub.js"></script>
function getRuralMedInsureInfo(aae001,eaz088,eaz076,eaz077,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.aae001 = aae001;
  ODA_TRANSMIT_OBJECT.eaz088 = eaz088;
  ODA_TRANSMIT_OBJECT.eaz076 = eaz076;
  ODA_TRANSMIT_OBJECT.eaz077 = eaz077;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/ruralmedmgmt/towninsureadd/GetRuralMedInsureInfoAction.do?method=getRuralMedInsureInfo',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

