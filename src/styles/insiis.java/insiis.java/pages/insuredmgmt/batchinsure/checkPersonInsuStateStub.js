//ODA Generated JavaScript Stub for BatchInsureVS.java.checkPersonInsuState
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="checkPersonInsuStateStub.js"></script>
function checkPersonInsuState(aac001,succfun,failfun){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.aac001 = aac001;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/insuredmgmt/batchinsure/CheckPersonInsuStateAction.do?method=checkPersonInsuState',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun);
}

