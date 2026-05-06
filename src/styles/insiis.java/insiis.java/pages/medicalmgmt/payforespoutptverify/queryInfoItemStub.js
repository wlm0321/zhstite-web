//ODA Generated JavaScript Stub for PayForEspOutptVerifyVS.java.queryInfoItem
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="queryInfoItemStub.js"></script>
function queryInfoItem(ekz006,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.ekz006 = ekz006;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/medicalmgmt/payforespoutptverify/QueryInfoItemAction.do?method=queryInfoItem',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

