//ODA Generated JavaScript Stub for BenefitTerminateVS.java.canChange
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="canChangeStub.js"></script>
function canChange(aac001,succfun,failfun){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.aac001 = aac001;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/unemploymentmgmt/benefitterminate/CanChangeAction.do?method=canChange',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun);
}

