//ODA Generated JavaScript Stub for MaternityBenefitConfirmVS.java.get12AveragePay
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="get12AveragePayStub.js"></script>
function get12AveragePay(aac001,amc020,aaz001,succfun,failfun){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.aac001 = aac001;
  ODA_TRANSMIT_OBJECT.amc020 = amc020;
  ODA_TRANSMIT_OBJECT.aaz001 = aaz001;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/maternitymgmt/benefitconfirm/Get12AveragePayAction.do?method=get12AveragePay',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun);
}

