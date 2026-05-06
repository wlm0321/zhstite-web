//ODA Generated JavaScript Stub for FeiShuiResultVS.java.gettest1
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="gettest1Stub.js"></script>
function gettest1(succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/feishuijk/Gettest1Action.do?method=gettest1',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

