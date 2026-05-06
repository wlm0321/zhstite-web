//ODA Generated JavaScript Stub for InsureRegVS.java.handMadeAddBlacklist
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="handMadeAddBlacklistStub.js"></script>
function handMadeAddBlacklist(aac001,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.aac001 = aac001;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/insuredmgmt/insurereg/HandMadeAddBlacklistAction.do?method=handMadeAddBlacklist',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

