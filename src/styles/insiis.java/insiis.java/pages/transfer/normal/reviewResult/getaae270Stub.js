//ODA Generated JavaScript Stub for reviewResultVS.java.getaae270
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="getaae270Stub.js"></script>
function getaae270(succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/transfer/reviewResult/Getaae270Action.do?method=getaae270',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

