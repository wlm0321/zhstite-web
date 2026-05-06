//ODA Generated JavaScript Stub for JBresidentsTurnEndowmentVS.java.calculateyear
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="calculateyearStub.js"></script>
function calculateyear(aac001,qtzf4,biaoji,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.aac001 = aac001;
  ODA_TRANSMIT_OBJECT.qtzf4 = qtzf4;
  ODA_TRANSMIT_OBJECT.biaoji = biaoji;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/oldagemgmt/jbresidentsturnendowment/CalculateyearAction.do?method=calculateyear',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

