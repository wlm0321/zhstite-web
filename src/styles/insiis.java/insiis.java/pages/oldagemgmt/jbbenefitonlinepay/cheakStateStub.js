//ODA Generated JavaScript Stub for JBbeneFitOnlinePayVS.java.cheakState
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="cheakStateStub.js"></script>
function cheakState(aac001,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.aac001 = aac001;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/oldagemgmt/jbbenefitonlinepay/CheakStateAction.do?method=cheakState',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

