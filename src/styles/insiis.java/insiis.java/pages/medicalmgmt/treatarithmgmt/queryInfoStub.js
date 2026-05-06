//ODA Generated JavaScript Stub for TreatArithMgmtVS.java.queryInfo
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="queryInfoStub.js"></script>
function queryInfo(eke029,succfun,failfun){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.eke029 = eke029;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/medicalmgmt/treatarithmgmt/QueryInfoAction.do?method=queryInfo',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun);
}

