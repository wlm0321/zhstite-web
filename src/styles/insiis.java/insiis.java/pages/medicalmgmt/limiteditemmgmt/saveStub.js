//ODA Generated JavaScript Stub for LimitedItemMgmtVS.java.save
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="saveStub.js"></script>
function save(hliDTO,succfun,failfun){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.hliDTO = hliDTO;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/medicalmgmt/limiteditemmgmt/SaveAction.do?method=save',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun);
}

