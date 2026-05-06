//ODA Generated JavaScript Stub for AllAroundQueryVS.java.loadConfirmMessage
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="loadConfirmMessageStub.js"></script>
function loadConfirmMessage(aac001,succfun,failfun){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.aac001 = aac001;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/injurymgmt/allaroundquery/LoadConfirmMessageAction.do?method=loadConfirmMessage',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun);
}

