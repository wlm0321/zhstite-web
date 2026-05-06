//ODA Generated JavaScript Stub for EspecialBlackListMgmtVS.java.espQuery
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="espQueryStub.js"></script>
function espQuery(eblmqDTO,succfun,failfun){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.eblmqDTO = eblmqDTO;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/medicalmgmt/especialblacklistmgmt/EspQueryAction.do?method=espQuery',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun);
}

