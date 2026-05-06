//ODA Generated JavaScript Stub for AllAroundQueryVS.java.loadMedFeeMessage
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="loadMedFeeMessageStub.js"></script>
function loadMedFeeMessage(aac001,succfun,failfun){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.aac001 = aac001;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/injurymgmt/allaroundquery/LoadMedFeeMessageAction.do?method=loadMedFeeMessage',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun);
}

