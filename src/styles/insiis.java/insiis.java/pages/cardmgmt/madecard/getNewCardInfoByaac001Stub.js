//ODA Generated JavaScript Stub for MadeCardVS.java.getNewCardInfoByaac001
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="getNewCardInfoByaac001Stub.js"></script>
function getNewCardInfoByaac001(aac001,succfun,failfun){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.aac001 = aac001;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/cardmgmt/madecard/GetNewCardInfoByaac001Action.do?method=getNewCardInfoByaac001',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun);
}

