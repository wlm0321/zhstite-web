//ODA Generated JavaScript Stub for LemmamgmtVS.java.eab032Change
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="eab032ChangeStub.js"></script>
function eab032Change(eab032,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.eab032 = eab032;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/injurymgmt/lemmamgmt/Eab032ChangeAction.do?method=eab032Change',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

