//ODA Generated JavaScript Stub for ExpertVerifyVS.java.queryItemInfo
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="queryItemInfoStub.js"></script>
function queryItemInfo(aaz216,succfun,failfun){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.aaz216 = aaz216;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/medicalmgmt/expertverify/QueryItemInfoAction.do?method=queryItemInfo',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun);
}

