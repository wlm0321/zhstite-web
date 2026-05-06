//ODA Generated JavaScript Stub for DeferredParaMaintainVS.java.getDeferredPara
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="getDeferredParaStub.js"></script>
function getDeferredPara(aaa121,succfun,failfun){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.aaa121 = aaa121;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/fundcollection/deferredparamaintain/GetDeferredParaAction.do?method=getDeferredPara',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun);
}

