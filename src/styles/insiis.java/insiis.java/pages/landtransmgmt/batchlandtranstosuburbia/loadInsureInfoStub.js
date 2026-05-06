//ODA Generated JavaScript Stub for BatchLandtransToSuburbiaVS.java.loadInsureInfo
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="loadInsureInfoStub.js"></script>
function loadInsureInfo(aaz001,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.aaz001 = aaz001;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/landtransmgmt/batchlandtranstosuburbia/LoadInsureInfoAction.do?method=loadInsureInfo',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

