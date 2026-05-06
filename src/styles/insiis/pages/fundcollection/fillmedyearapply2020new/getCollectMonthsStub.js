//ODA Generated JavaScript Stub for FillmedYearApply2020VS.java.getCollectMonths
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="getCollectMonthsStub.js"></script>
function getCollectMonths(aac001,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.aac001 = aac001;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/fundcollection/FillMedYear2020/GetCollectMonthsAction.do?method=getCollectMonths',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

