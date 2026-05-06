//ODA Generated JavaScript Stub for InsureRegVS.java.setAic020Valuetwo
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="setAic020ValuetwoStub.js"></script>
function setAic020Valuetwo(succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/insuredmgmt/insurereg/SetAic020ValuetwoAction.do?method=setAic020Valuetwo',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

