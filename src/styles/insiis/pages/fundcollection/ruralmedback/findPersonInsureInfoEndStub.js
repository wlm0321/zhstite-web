//ODA Generated JavaScript Stub for PersonUnitsVS.java.findPersonInsureInfoEnd
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="findPersonInsureInfoEndStub.js"></script>
function findPersonInsureInfoEnd(aac001,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.aac001 = aac001;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/fundcollection/ruralmedback/FindPersonInsureInfoEndAction.do?method=findPersonInsureInfoEnd',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

