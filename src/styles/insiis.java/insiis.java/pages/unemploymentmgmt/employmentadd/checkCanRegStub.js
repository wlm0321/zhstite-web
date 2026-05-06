//ODA Generated JavaScript Stub for EmploymentAddVS.java.checkCanReg
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="checkCanRegStub.js"></script>
function checkCanReg(aac001,aae002,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.aac001 = aac001;
  ODA_TRANSMIT_OBJECT.aae002 = aae002;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/unemploymentmgmt/employmentadd/CheckCanRegAction.do?method=checkCanReg',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

