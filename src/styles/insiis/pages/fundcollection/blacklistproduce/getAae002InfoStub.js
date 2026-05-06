//ODA Generated JavaScript Stub for BlacklistProduceVS.java.getAae002Info
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="getAae002InfoStub.js"></script>
function getAae002Info(succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/fundcollection/blacklistproduce/GetAae002InfoAction.do?method=getAae002Info',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

