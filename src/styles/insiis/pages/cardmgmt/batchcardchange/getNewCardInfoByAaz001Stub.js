//ODA Generated JavaScript Stub for BatchCardChangeVS.java.getNewCardInfoByAaz001
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="getNewCardInfoByAaz001Stub.js"></script>
function getNewCardInfoByAaz001(aaz001,start,limit,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.aaz001 = aaz001;
  ODA_TRANSMIT_OBJECT.start = start;
  ODA_TRANSMIT_OBJECT.limit = limit;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/cardmgmt/batchcardchange/GetNewCardInfoByAaz001Action.do?method=getNewCardInfoByAaz001',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

