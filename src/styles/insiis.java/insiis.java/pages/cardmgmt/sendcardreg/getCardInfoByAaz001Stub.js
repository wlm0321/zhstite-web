//ODA Generated JavaScript Stub for SendCardRegVS.java.getCardInfoByAaz001
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="getCardInfoByAaz001Stub.js"></script>
function getCardInfoByAaz001(eab001,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.eab001 = eab001;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/cardmgmt/sendcardreg/GetCardInfoByAaz001Action.do?method=getCardInfoByAaz001',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

