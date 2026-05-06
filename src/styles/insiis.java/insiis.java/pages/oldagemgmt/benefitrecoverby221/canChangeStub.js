//ODA Generated JavaScript Stub for BenefitRecoverBy221VS.java.canChange
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="canChangeStub.js"></script>
function canChange(aac001,param1,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.aac001 = aac001;
  ODA_TRANSMIT_OBJECT.param1 = param1;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/oldagemgmt/benefitrecoverby221/CanChangeAction.do?method=canChange',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

