//ODA Generated JavaScript Stub for DiseaseMgmtVS.java.save
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="saveStub.js"></script>
function save(dDTO,succfun,failfun){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.dDTO = dDTO;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/medicalmgmt/diseasemgmt/SaveAction.do?method=save',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun);
}

