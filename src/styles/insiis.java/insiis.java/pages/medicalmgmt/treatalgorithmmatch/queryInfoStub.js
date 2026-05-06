//ODA Generated JavaScript Stub for TreatAlgorithmMatchVS.java.queryInfo
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="queryInfoStub.js"></script>
function queryInfo(tamdto,succfun,failfun){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.tamdto = tamdto;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/medicalmgmt/treatalgorithmmatch/QueryInfoAction.do?method=queryInfo',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun);
}

