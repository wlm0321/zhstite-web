//ODA Generated JavaScript Stub for InformationTableDown.java.sele
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="seleStub.js"></script>
function sele(str,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.str = str;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/transfer/Information/SeleAction.do?method=sele',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

