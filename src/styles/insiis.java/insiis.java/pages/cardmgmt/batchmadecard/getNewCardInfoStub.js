//ODA Generated JavaScript Stub for BatchMadeCardVS.java.getNewCardInfo
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="getNewCardInfoStub.js"></script>
function getNewCardInfo(succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/cardmgmt/batchmadecard/GetNewCardInfoAction.do?method=getNewCardInfo',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

