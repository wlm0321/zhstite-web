//ODA Generated JavaScript Stub for SendCardRegVS.java.getCardInfoByaac001
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="getCardInfoByaac001Stub.js"></script>
function getCardInfoByaac001(aac001,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.aac001 = aac001;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/cardmgmt/sendcardreg/GetCardInfoByaac001Action.do?method=getCardInfoByaac001',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

