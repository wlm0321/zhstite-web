//ODA Generated JavaScript Stub for RuralMedInsureAddVS.java.getRuralMedInsureInfo
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="getRuralMedInsureInfoStub.js"></script>
function getRuralMedInsureInfo(aae001,eaz088,succfun,failfun){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.aae001 = aae001;
  ODA_TRANSMIT_OBJECT.eaz088 = eaz088;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/ruralmedmgmt/ruralmedinsureadd/GetRuralMedInsureInfoAction.do?method=getRuralMedInsureInfo',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun);
}

