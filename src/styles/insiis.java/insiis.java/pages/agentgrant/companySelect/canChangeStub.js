//ODA Generated JavaScript Stub for CompangSelectVS.java.canChange
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="canChangeStub.js"></script>
function canChange(aab001,aae002,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.aab001 = aab001;
  ODA_TRANSMIT_OBJECT.aae002 = aae002;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/civilmgmt/compangselect/CanChangeAction.do?method=canChange',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

