//ODA Generated JavaScript Stub for BaseParaMaintainVS.java.getBasePara
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="getBaseParaStub.js"></script>
function getBasePara(aae140,succfun,failfun){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.aae140 = aae140;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/fundcollection/baseparamaintain/GetBaseParaAction.do?method=getBasePara',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun);
}

