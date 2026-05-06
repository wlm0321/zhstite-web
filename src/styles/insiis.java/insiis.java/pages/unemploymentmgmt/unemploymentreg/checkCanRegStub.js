//ODA Generated JavaScript Stub for UnemploymentRegVS.java.checkCanReg
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="checkCanRegStub.js"></script>
function checkCanReg(aac001,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.aac001 = aac001;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/unemploymentmgmt/unemploymentreg/CheckCanRegAction.do?method=checkCanReg',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

