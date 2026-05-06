//ODA Generated JavaScript Stub for AllcoateMonthlyDrgsPrintVS.java.divideIntoGroupsByAaz107
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="divideIntoGroupsByAaz107Stub.js"></script>
function divideIntoGroupsByAaz107(aaz272,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.aaz272 = aaz272;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/medicalmgmt/allocateMonthlyDrgsPrint/DivideIntoGroupsByAaz107Action.do?method=divideIntoGroupsByAaz107',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

