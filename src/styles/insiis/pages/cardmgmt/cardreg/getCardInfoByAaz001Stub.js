//ODA Generated JavaScript Stub for CardRegVS.java.getCardInfoByAaz001
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="getCardInfoByAaz001Stub.js"></script>
function getCardInfoByAaz001(aaz001,succfun,failfun){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.aaz001 = aaz001;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/cardmgmt/cardreg/GetCardInfoByAaz001Action.do?method=getCardInfoByAaz001',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun);
}

