//ODA Generated JavaScript Stub for FillmedYearApply2020VS.java.getPaymentageLimit
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="getPaymentageLimitStub.js"></script>
function getPaymentageLimit(aaz159,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.aaz159 = aaz159;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/fundcollection/FillMedYear2020/GetPaymentageLimitAction.do?method=getPaymentageLimit',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

