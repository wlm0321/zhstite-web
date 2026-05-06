//ODA Generated JavaScript Stub for JBresidentsTurnEndowmentVS.java.getReciAcc
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="getReciAccStub.js"></script>
function getReciAcc(aae136,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.aae136 = aae136;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/oldagemgmt/jbresidentsturnendowment/GetReciAccAction.do?method=getReciAcc',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

