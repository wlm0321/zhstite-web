//ODA Generated JavaScript Stub for jbbenefitonline221VS.java.checkPersonInsure
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="checkPersonInsureStub.js"></script>
function checkPersonInsure(aac001,aae140,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.aac001 = aac001;
  ODA_TRANSMIT_OBJECT.aae140 = aae140;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/oldagemgmt/jbbenefitonline221/CheckPersonInsureAction.do?method=checkPersonInsure',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

