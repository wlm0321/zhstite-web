//ODA Generated JavaScript Stub for MaternityBenefitConfirmVS.java.checkOneYear
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="checkOneYearStub.js"></script>
function checkOneYear(aac001,amc020,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.aac001 = aac001;
  ODA_TRANSMIT_OBJECT.amc020 = amc020;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/maternitymgmt/benefitconfirm/CheckOneYearAction.do?method=checkOneYear',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

