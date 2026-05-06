//ODA Generated JavaScript Stub for Veteransyear2020VS.java.cheakty
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="cheaktyStub.js"></script>
function cheakty(aac001,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.aac001 = aac001;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/fundcollection/Veteransyear2020/CheaktyAction.do?method=cheakty',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

