//ODA Generated JavaScript Stub for ComInsAcceptVS.java.repeat
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="repeatStub.js"></script>
function repeat(ComInsAcceptDTO,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.ComInsAcceptDTO = ComInsAcceptDTO;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/medicalmgmt/commercialinsuranceaccept/RepeatAction.do?method=repeat',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

