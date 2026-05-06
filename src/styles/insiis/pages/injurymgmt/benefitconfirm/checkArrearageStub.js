//ODA Generated JavaScript Stub for BenefitConfirmVS.java.checkArrearage
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="checkArrearageStub.js"></script>
function checkArrearage(aac001,aaz001,succfun,failfun){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.aac001 = aac001;
  ODA_TRANSMIT_OBJECT.aaz001 = aaz001;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/injurymgmt/benefitconfirm/CheckArrearageAction.do?method=checkArrearage',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun);
}

