//ODA Generated JavaScript Stub for CardReadAcceptVS.java.queryCardInfo
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="queryCardInfoStub.js"></script>
function queryCardInfo(craDTO,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.craDTO = craDTO;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/medicalmgmt/reimburseexpense/QueryCardInfoAction.do?method=queryCardInfo',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

