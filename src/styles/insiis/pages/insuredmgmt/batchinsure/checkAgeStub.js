//ODA Generated JavaScript Stub for BatchInsureVS.java.checkAge
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="checkAgeStub.js"></script>
function checkAge(aac001,succfun,failfun){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.aac001 = aac001;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/insuredmgmt/batchinsure/CheckAgeAction.do?method=checkAge',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun);
}

