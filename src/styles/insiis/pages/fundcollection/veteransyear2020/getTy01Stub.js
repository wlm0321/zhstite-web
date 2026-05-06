//ODA Generated JavaScript Stub for Veteransyear2020VS.java.getTy01
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="getTy01Stub.js"></script>
function getTy01(aac001,aaz159,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.aac001 = aac001;
  ODA_TRANSMIT_OBJECT.aaz159 = aaz159;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/fundcollection/Veteransyear2020/GetTy01Action.do?method=getTy01',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

