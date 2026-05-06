//ODA Generated JavaScript Stub for UnemploymentReg1VS.java.calcTotalMonths
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="calcTotalMonthsStub.js"></script>
function calcTotalMonths(aac001,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.aac001 = aac001;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/unemploymentmgmt/unemploymentreg1/CalcTotalMonthsAction.do?method=calcTotalMonths',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

