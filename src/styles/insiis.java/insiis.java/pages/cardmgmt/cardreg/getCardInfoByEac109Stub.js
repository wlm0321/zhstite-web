//ODA Generated JavaScript Stub for CardRegVS.java.getCardInfoByEac109
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="getCardInfoByEac109Stub.js"></script>
function getCardInfoByEac109(eac109,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.eac109 = eac109;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/cardmgmt/cardreg/GetCardInfoByEac109Action.do?method=getCardInfoByEac109',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

