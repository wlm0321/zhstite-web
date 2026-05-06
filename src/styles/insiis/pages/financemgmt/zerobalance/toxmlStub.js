//ODA Generated JavaScript Stub for socializationVS.java.toxml
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="toxmlStub.js"></script>
function toxml(procdate,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.procdate = procdate;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/financemgmt/zerobalance/ToxmlAction.do?method=toxml',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

