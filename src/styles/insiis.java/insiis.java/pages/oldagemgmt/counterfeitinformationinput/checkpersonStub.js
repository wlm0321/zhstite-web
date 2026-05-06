//ODA Generated JavaScript Stub for CounterfeitInformationInputVS.java.checkperson
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="checkpersonStub.js"></script>
function checkperson(aac001,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.aac001 = aac001;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/oldagemgmt/counterfeitinformationinput/CheckpersonAction.do?method=checkperson',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

