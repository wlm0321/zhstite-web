//ODA Generated JavaScript Stub for YbzlslPrintVS.java.queryZyD02ByAga001
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="queryZyD02ByAga001Stub.js"></script>
function queryZyD02ByAga001(aga001,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.aga001 = aga001;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/xianshangylzy/ybzlslprint/QueryZyD02ByAga001Action.do?method=queryZyD02ByAga001',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

