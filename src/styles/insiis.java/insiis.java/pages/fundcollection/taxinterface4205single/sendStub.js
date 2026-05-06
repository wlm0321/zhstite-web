//ODA Generated JavaScript Stub for TaxInterface4205SingleVS.java.send
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="sendStub.js"></script>
function send(linkid,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.linkid = linkid;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/fundcollection/taxinterface4205single/SendAction.do?method=send',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

