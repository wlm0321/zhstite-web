//ODA Generated JavaScript Stub for TreatAlgorithmMatchVS.java.query
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="queryStub.js"></script>
function query(tamdto,succfun,failfun){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.tamdto = tamdto;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/medicalmgmt/treatalgorithmmatch/QueryAction.do?method=query',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun);
}

