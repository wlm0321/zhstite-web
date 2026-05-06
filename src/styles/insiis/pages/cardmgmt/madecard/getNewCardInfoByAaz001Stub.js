//ODA Generated JavaScript Stub for MadeCardVS.java.getNewCardInfoByAaz001
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="getNewCardInfoByAaz001Stub.js"></script>
function getNewCardInfoByAaz001(aaz001,succfun,failfun){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.aaz001 = aaz001;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/cardmgmt/madecard/GetNewCardInfoByAaz001Action.do?method=getNewCardInfoByAaz001',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun);
}

