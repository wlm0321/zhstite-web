//ODA Generated JavaScript Stub for ZhuanylLianxihuanVS.java.queryInfoByAGA001
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="queryInfoByAGA001Stub.js"></script>
function queryInfoByAGA001(aga001,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.aga001 = aga001;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/xianshangylzy/ybzlsl/QueryInfoByAGA001Action.do?method=queryInfoByAGA001',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

