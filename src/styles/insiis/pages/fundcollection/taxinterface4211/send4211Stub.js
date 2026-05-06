//ODA Generated JavaScript Stub for TaxInterface4211VS.java.send4211
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="send4211Stub.js"></script>
function send4211(dsqybm,aae030,aae031,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.dsqybm = dsqybm;
  ODA_TRANSMIT_OBJECT.aae030 = aae030;
  ODA_TRANSMIT_OBJECT.aae031 = aae031;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/fundcollection/taxinterface4211/Send4211Action.do?method=send4211',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

