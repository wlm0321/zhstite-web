//ODA Generated JavaScript Stub for OldAgInsToEmpPensionVS.java.acn1info
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="acn1infoStub.js"></script>
function acn1info(aac001,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.aac001 = aac001;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/ruralmgmt/oldaginstoemppension/Acn1infoAction.do?method=acn1info',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

