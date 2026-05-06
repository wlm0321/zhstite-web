//ODA Generated JavaScript Stub for ApplyEspeciallyReverifyEventVS.java.applyQuery
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="applyQueryStub.js"></script>
function applyQuery(aevDTO,succfun,failfun){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.aevDTO = aevDTO;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/medicalmgmt/applyespeciallyreverify/ApplyQueryAction.do?method=applyQuery',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun);
}

