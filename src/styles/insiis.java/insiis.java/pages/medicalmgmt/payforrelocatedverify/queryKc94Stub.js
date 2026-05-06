//ODA Generated JavaScript Stub for PayForRelocatedVerifyVS.java.queryKc94
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="queryKc94Stub.js"></script>
function queryKc94(pfesdto,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.pfesdto = pfesdto;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/medicalmgmt/payforrelocatedverify/QueryKc94Action.do?method=queryKc94',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

