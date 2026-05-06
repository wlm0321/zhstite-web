//ODA Generated JavaScript Stub for ApplyEspeciallyVerifyVS.java.queryItem
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="queryItemStub.js"></script>
function queryItem(aaz216,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.aaz216 = aaz216;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/medicalmgmt/applyespeciallyverify/QueryItemAction.do?method=queryItem',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

