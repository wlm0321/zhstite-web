//ODA Generated JavaScript Stub for AllAroundQueryVS.java.loadInjuryMessage
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="loadInjuryMessageStub.js"></script>
function loadInjuryMessage(aaz127,succfun,failfun){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.aaz127 = aaz127;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/injurymgmt/allaroundquery/LoadInjuryMessageAction.do?method=loadInjuryMessage',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun);
}

