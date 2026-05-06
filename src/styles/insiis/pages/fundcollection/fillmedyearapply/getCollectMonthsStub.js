//ODA Generated JavaScript Stub for FillmedYearApplyVS.java.getCollectMonths
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="getCollectMonthsStub.js"></script>
function getCollectMonths(aac001,succfun,failfun){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.aac001 = aac001;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/fundcollection/FillMedYear/GetCollectMonthsAction.do?method=getCollectMonths',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun);
}

