//ODA Generated JavaScript Stub for EnterbenefitPrint.java.selePrint
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="selePrintStub.js"></script>
function selePrint(aac001,eie001,aaz002,aic162,eic071,eic020,eic072,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.aac001 = aac001;
  ODA_TRANSMIT_OBJECT.eie001 = eie001;
  ODA_TRANSMIT_OBJECT.aaz002 = aaz002;
  ODA_TRANSMIT_OBJECT.aic162 = aic162;
  ODA_TRANSMIT_OBJECT.eic071 = eic071;
  ODA_TRANSMIT_OBJECT.eic020 = eic020;
  ODA_TRANSMIT_OBJECT.eic072 = eic072;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/oldagemgmt/EnterbenefitPrint/SelePrintAction.do?method=selePrint',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

