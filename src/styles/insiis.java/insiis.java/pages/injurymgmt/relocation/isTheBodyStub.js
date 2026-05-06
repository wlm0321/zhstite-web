//ODA Generated JavaScript Stub for RelocationVS.java.isTheBody
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="isTheBodyStub.js"></script>
function isTheBody(prrdto,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.prrdto = prrdto;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/injurymgmt/relocation/IsTheBodyAction.do?method=isTheBody',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

