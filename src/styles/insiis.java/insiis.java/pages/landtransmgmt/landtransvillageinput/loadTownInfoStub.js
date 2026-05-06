//ODA Generated JavaScript Stub for LandtransvillageinputVS.java.loadTownInfo
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="loadTownInfoStub.js"></script>
function loadTownInfo(succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/landtransmgmt/landtransvillageinput/LoadTownInfoAction.do?method=loadTownInfo',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

