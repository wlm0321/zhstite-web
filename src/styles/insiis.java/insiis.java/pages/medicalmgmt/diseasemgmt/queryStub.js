//ODA Generated JavaScript Stub for DiseaseMgmtVS.java.query
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="queryStub.js"></script>
function query(qdDTO,succfun,failfun){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.qdDTO = qdDTO;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/medicalmgmt/diseasemgmt/QueryAction.do?method=query',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun);
}

