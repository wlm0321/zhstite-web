//ODA Generated JavaScript Stub for UnempolymentinsVS.java.calcTotalMonthsIns
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="calcTotalMonthsInsStub.js"></script>
function calcTotalMonthsIns(aac001,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.aac001 = aac001;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/unemploymentmgmt/unempolymentins/CalcTotalMonthsInsAction.do?method=calcTotalMonthsIns',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

