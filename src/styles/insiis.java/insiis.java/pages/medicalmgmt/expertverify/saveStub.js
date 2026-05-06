//ODA Generated JavaScript Stub for ExpertVerifyVS.java.save
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="saveStub.js"></script>
function save(aevDTO,succfun,failfun){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.aevDTO = aevDTO;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/medicalmgmt/expertverify/SaveAction.do?method=save',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun);
}

