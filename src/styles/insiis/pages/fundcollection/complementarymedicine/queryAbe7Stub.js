//ODA Generated JavaScript Stub for ComplementaryMedicineVS.java.queryAbe7
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="queryAbe7Stub.js"></script>
function queryAbe7(aae002,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.aae002 = aae002;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/fundcollection/complementarymedicine/QueryAbe7Action.do?method=queryAbe7',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

