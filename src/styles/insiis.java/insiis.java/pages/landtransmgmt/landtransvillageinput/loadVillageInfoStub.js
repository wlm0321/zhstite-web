//ODA Generated JavaScript Stub for LandtransvillageinputVS.java.loadVillageInfo
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="loadVillageInfoStub.js"></script>
function loadVillageInfo(eab009,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.eab009 = eab009;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/landtransmgmt/landtransvillageinput/LoadVillageInfoAction.do?method=loadVillageInfo',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

