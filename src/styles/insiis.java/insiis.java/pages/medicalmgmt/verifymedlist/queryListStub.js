//ODA Generated JavaScript Stub for VerifyMedListVS.java.queryList
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="queryListStub.js"></script>
function queryList(cdto,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.cdto = cdto;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/medicalmgmt/verifymedlist/QueryListAction.do?method=queryList',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

