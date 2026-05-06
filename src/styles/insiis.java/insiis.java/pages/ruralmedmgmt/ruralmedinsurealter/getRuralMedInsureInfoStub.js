//ODA Generated JavaScript Stub for RuralMedInsureAlterVS.java.getRuralMedInsureInfo
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="getRuralMedInsureInfoStub.js"></script>
function getRuralMedInsureInfo(eaz088,aae001,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.aae001 = aae001;
  ODA_TRANSMIT_OBJECT.eaz088 = eaz088;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/ruralmedmgmt/ruralmedinsurealter/GetRuralMedInsureInfoAction.do?method=getRuralMedInsureInfo',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

