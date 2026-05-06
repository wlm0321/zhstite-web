//ODA Generated JavaScript Stub for RuralMedPerFundVS.java.getRuralMedPerFund
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="getRuralMedPerFundStub.js"></script>
function getRuralMedPerFund(aac001,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.aac001 = aac001;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/ruralmedmgmt/ruralmedperfund/GetRuralMedPerFundAction.do?method=getRuralMedPerFund',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

