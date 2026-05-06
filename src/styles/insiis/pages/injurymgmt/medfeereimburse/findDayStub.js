//ODA Generated JavaScript Stub for MedFeeReimburseVS.java.findDay
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="findDayStub.js"></script>
function findDay(date_str,date_end,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.date_str = date_str;
  ODA_TRANSMIT_OBJECT.date_end = date_end;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/injurymgmt/medfeereimburse/FindDayAction.do?method=findDay',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

