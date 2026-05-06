//ODA Generated JavaScript Stub for EgressregVS.java.checkBody
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="checkBodyStub.js"></script>
function checkBody(aac001,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.aac001 = aac001;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/medicalmgmt/egressreg/CheckBodyAction.do?method=checkBody',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

