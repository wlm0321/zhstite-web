//ODA Generated JavaScript Stub for FundBackVS.java.getAab033
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="getAab033Stub.js"></script>
function getAab033(aaz001,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.aaz001 = aaz001;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/fundcollection/fundback/GetAab033Action.do?method=getAab033',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

