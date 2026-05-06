//ODA Generated JavaScript Stub for SendFinanceVS.java.toxml
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="toxmlStub.js"></script>
function toxml(procdate,aab301,log,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.procdate = procdate;
  ODA_TRANSMIT_OBJECT.aab301 = aab301;
  //alert(log);
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/civilmgmt/sendfinance/ToxmlAction.do?method=toxml',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT),userlog:log},succfun,failfun,asynchronous,isMask);
}

